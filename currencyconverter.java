import java.util.*;

public class currencyconverter {
    
    public static final double USD_TO_INR = 83.0;
    public static final double EUR_TO_INR = 90.0;
    public static final double GBP_TO_INR = 105.0;
    public static final double JPY_TO_INR = 0.55;
    public static final double AUD_TO_INR = 54.0;
    
    private static int totalConversions = 0;
    
    public static double convert(double amount, String currencyType) {
        
        if (amount < 0) {
            System.out.println("Error: Amount cannot be negative!");
            return 0;
        }
        
        currencyType = currencyType.toUpperCase().trim();
        double convertedAmount = 0;
        
        switch(currencyType) {
            case "USD":
                convertedAmount = amount * USD_TO_INR;
                break;
            case "EUR":
                convertedAmount = amount * EUR_TO_INR;
                break;
            case "GBP":
                convertedAmount = amount * GBP_TO_INR;
                break;
            case "JPY":
                convertedAmount = amount * JPY_TO_INR;
                break;
            case "AUD":
                convertedAmount = amount * AUD_TO_INR;
                break;
            default:
                System.out.println("Error: Invalid currency type!");
                System.out.println("Supported currencies: USD, EUR, GBP, JPY, AUD");
                return 0;
        }
        
        totalConversions++;
        return convertedAmount;
    }
    
    public static void displaySupportedCurrencies() {
        System.out.println("\n========== Supported Currencies ==========");
        System.out.println("Currency | Exchange Rate (to INR)");
        System.out.println("-----------------------------------------");
        System.out.println("USD      | Rs." + USD_TO_INR + " per unit");
        System.out.println("EUR      | Rs." + EUR_TO_INR + " per unit");
        System.out.println("GBP      | Rs." + GBP_TO_INR + " per unit");
        System.out.println("JPY      | Rs." + JPY_TO_INR + " per unit");
        System.out.println("AUD      | Rs." + AUD_TO_INR + " per unit");
        System.out.println("=========================================\n");
    }
    
    public static int getTotalConversions() {
        return totalConversions;
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean continueConverting = true;
        
        System.out.println("+========================================+");
        System.out.println("|  Global Currency Converter System      |");
        System.out.println("|  Student: Shaurya Khandelwal           |");
        System.out.println("|  ERP: 11344                            |");
        System.out.println("+========================================+\n");
        
        displaySupportedCurrencies();
        
        while (continueConverting) {
            try {
                System.out.print("Enter Amount: ");
                double amount = scanner.nextDouble();
                
                scanner.nextLine();
                System.out.print("Enter Currency (USD/EUR/GBP/JPY/AUD): ");
                String currencyType = scanner.nextLine();
                
                double convertedAmount = convert(amount, currencyType);
                
                if (convertedAmount > 0 || amount == 0) {
                    System.out.println("----------------------------------------");
                    System.out.println(amount + " " + currencyType.toUpperCase() + 
                                     " = Rs." + String.format("%.2f", convertedAmount) + " INR");
                    System.out.println("----------------------------------------\n");
                }
                
                System.out.print("Do you want to convert another amount? (yes/no): ");
                String response = scanner.nextLine().trim().toLowerCase();
                
                if (!response.equals("yes") && !response.equals("y")) {
                    continueConverting = false;
                }
                
            } catch (java.util.InputMismatchException e) {
                System.out.println("Error: Please enter a valid number for amount!");
                scanner.nextLine();
            }
        }
        
        System.out.println("\n+========================================+");
        System.out.println("|  Conversion Summary                    |");
        System.out.println("|  Total Conversions: " + getTotalConversions());
        System.out.println("|  Thank you for using Currency Converter|");
        System.out.println("+========================================+");
        
    }
}