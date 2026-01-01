import java.util.Scanner;
public class CurrencyConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double usdRate = 0.012;  
        double eurRate = 0.011;   
        System.out.println("Currency Converter");
        System.out.println("1. INR to USD");
        System.out.println("2. INR to EUR");
        System.out.print("Choose an option: ");
        int choice = sc.nextInt();
        System.out.print("Enter amount in INR: ");
        double inr = sc.nextDouble();
        switch (choice) {
            case 1:
                System.out.println("USD: " + (inr * usdRate));
                break;

            case 2:
                System.out.println("EUR: " + (inr * eurRate));
                break;

            default:
                System.out.println("Invalid choice");
        }
        sc.close();
    }
}
