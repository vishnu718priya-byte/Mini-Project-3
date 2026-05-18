import java.util.Scanner;
public class CurrencySelection {
    public static void main(String[] args) {
       Scanner in= new Scanner(System.in);
       System.out.println("Choose your baseCurrency(INR/USD/EURO/GBP)");
       System.out.println("Choose your targetCurrency(INR/USD/EURO/GBP)");
       System.out.println("Enter your BaseCurrency");
       String baseamount= in.next();
       System.out.println("Enter the  Target Currency");   
       String targetamount= in.next();
       System.out.println("Enter the Amount");
       double amount=in.nextDouble();
       double rate;
       String base=baseamount.toUpperCase();
       String target=targetamount.toUpperCase();
       if(base.equals("USD") && target.equals("INR")){
           rate=94.651;
        }
       else if(base.equals("INR") && target.equals("USD")){
         rate=0.010569;
         }
       else if(base.equals("USD") && target.equals("EUR")){
         rate=0.8515;
         }
       else if(base.equals("EUR")&& target.equals("USD")){
        rate=1.1745;
        }
       else if(base.equals("USD") && target.equals("GBP")){
        rate=0.74;
        }
       else if(base.equals("GBP")&& target.equals("USD")){
        rate=1.34;
       }
       else if(base.equals("INR") && target.equals("EUR")){
        rate=0.009;
        }
       else if(base.equals("EUR")&& target.equals("INR")){
        rate=108;
        }
       else if(base.equals("INR") && target.equals("GBP")){
        rate=0.008;
        }
       else if(base.equals("GBP") && target.equals("INR")){
         rate=124;
       }
       else{
        System.out.println("Invalid Conversion");
        return;
       }
       String result=String.format("%.2f",amount*rate);
       System.out.println("The amount is successfully converted");
       System.out.println("The converted amount is "+result);
       

    }
    
}