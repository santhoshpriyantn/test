import java.util.*;
class Main
  {
    public static void main(String[] args)
    {
      Scanner sc=new Scanner(System.in());
      String crtid="San1234";
      String crtame="Santhosh";
      String id=sc.nextLine();
      String name=sc.nextLine();

    if(id.equals(crtid) && name.equals(crtame))
    {
      System.out.println("Login successful");
    }
      else
    {
      System.out.println("Login failed");
    }
    }
  }
