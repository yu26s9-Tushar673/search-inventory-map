package com.pluralsight;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Scanner;

public class StoreApp
{

    // the key is the product id, the value is a product object
    public static HashMap<Integer, Product> inventory = new HashMap<Integer, Product>();

    static void main() throws IOException {

        // This method loads product objects into inventory
        loadInventory();
        prompt();


    }

    private static void prompt()
    {
        boolean again = false;
        Scanner scanner = new Scanner(System.in);

        // Do-While loop to prompt another search
        do
        {

            System.out.print("What is the ID# of the product are you interested in? ");
            while (!scanner.hasNextInt())
            {
                System.out.print("Invalid Product ID. Please enter a number: ");
                scanner.next(); // Discard invalid input
            }

            int id = scanner.nextInt();
            scanner.nextLine(); // Buffer Handling
            Product matchedProduct = inventory.get(id);

            if (matchedProduct == null) {
                System.out.println("We don't carry that product");
            }
            else
            {
                System.out.printf("We carry %s and the price is $%.2f",
                        matchedProduct.getName(), matchedProduct.getPrice());
            }

            // While loop to handle invalid input
            while (true)
            {
                System.out.print("\nDo you want to search for another product? Enter (Yes/No):");
                String input = scanner.nextLine().trim();

                if (input.equalsIgnoreCase("Yes")) {
                    again = true;
                    break;
                } else if (input.equalsIgnoreCase("No")) {
                    again = false;
                    break;
                } else {
                    System.out.println("Invalid input. Please enter Yes or No.");
                }
            }

        } while(again);
    }

    private static void loadInventory() throws IOException
    {
        BufferedReader bufReader = new BufferedReader(new FileReader("inventory.csv"));
        String input;
        while((input = bufReader.readLine()) != null)
        {
            String[] info = input.split("\\|");
            Product item = new Product(Integer.parseInt(info[0]), info[1], Float.parseFloat(info[2]));
            inventory.put(item.getId(), item);
        }
    }
}
