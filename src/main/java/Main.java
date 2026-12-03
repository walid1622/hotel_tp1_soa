
import javax.xml.XMLConstants;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import javax.xml.validation.Validator;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathFactory;
import org.w3c.dom.Document;
import org.w3c.dom.NodeList;
import java.io.File;

public class Main {

    public static void validerXML() {
        try {
            File xmlFile = new File("src/main/resources/hotel.xml");
            File xsdFile = new File("src/main/resources/hotel.xsd");

            SchemaFactory factory = SchemaFactory.newInstance(
                    XMLConstants.W3C_XML_SCHEMA_NS_URI);

            Schema schema = factory.newSchema(xsdFile);
            Validator validator = schema.newValidator();

            validator.validate(new StreamSource(xmlFile));

            System.out.println("Le fichier XML est valide.");

        } catch (Exception e) {
            System.out.println("Le fichier XML n'est pas valide : " + e.getMessage());
        }
    }

    public static void interrogerXPath() {
        try {
            File xmlFile = new File("src/main/resources/hotel.xml");

            DocumentBuilderFactory factory =
                    DocumentBuilderFactory.newInstance();

            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(xmlFile);

            XPathFactory xpathFactory = XPathFactory.newInstance();
            XPath xpath = xpathFactory.newXPath();

            System.out.println("\nListe des clients :");

            NodeList clients = (NodeList) xpath.evaluate(
                    "/hotel/clients/client/nom",
                    document,
                    XPathConstants.NODESET);

            for (int i = 0; i < clients.getLength(); i++) {
                System.out.println("- " + clients.item(i).getTextContent());
            }

            System.out.println("\nChambres disponibles :");

            NodeList chambres = (NodeList) xpath.evaluate(
                    "/hotel/chambres/chambre[statut='Disponible']/numero",
                    document,
                    XPathConstants.NODESET);

            for (int i = 0; i < chambres.getLength(); i++) {
                System.out.println("- Chambre " + chambres.item(i).getTextContent());
            }

            System.out.println("\nRéservations confirmées :");

            NodeList reservations = (NodeList) xpath.evaluate(
                    "/hotel/reservations/reservation[statut='Confirmee']/@id",
                    document,
                    XPathConstants.NODESET);

            for (int i = 0; i < reservations.getLength(); i++) {
                System.out.println("- " + reservations.item(i).getNodeValue());
            }

        } catch (Exception e) {
            System.out.println("Une erreur est survenue : " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        System.out.println("Vérification du fichier XML...");
        validerXML();

        System.out.println("\nInformations de l'hôtel :");
        interrogerXPath();
    }
}
