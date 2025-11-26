import java.util.Scanner;


public class facturacion {
    public static void main(String[] args){
    String name="yogourt";
    double precio=3000;
    int cantidad=3;
    double impuesto=0.2;
    double total=5000;
    Scanner entradavalores=new Scanner(System.in);
    System.out.println("ingresa tu nombre");
    String name2=entradavalores.nextLine();
        System.out.println("ingresa el precio");
    double producto2=entradavalores.nextDouble();
        System.out.println("ingresa tu cantidad");
    int cantidad2=entradavalores.nextInt();
        System.out.println("cuanto dinero traes");
    double total2=entradavalores.nextDouble();

        System.out.println("Bienvenido:  "+name2);
        System.out.println("el prodcuto fue: "+producto2);
        System.out.println("la cntidad es de:  "+cantidad2);
        System.out.println("la cantidad de dinero que traes es de: "+total2);
        entradavalores.close();

    double subTotal=producto2*cantidad2;
    double resultado=(subTotal)+((double)impuesto*subTotal);
        System.out.println("EL SUBTOTAL ES: "+subTotal);
        System.out.println("EL TOTAL A PAGAR ES: "+resultado);
    int totalRedondeado= (int)resultado;
        System.out.println("EL RESULTADO CON PROMOCION LE QUEDA EN : "+totalRedondeado);

    //VALIDACION
    boolean variable=total2>=resultado;
        System.out.println("Compra aprobada "+variable);
}
}