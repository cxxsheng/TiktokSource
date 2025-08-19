package com.byted.cast.linkcommon.cybergarage.xml.parser;

import com.byted.cast.common.ContextManager;
import com.byted.cast.linkcommon.cybergarage.xml.Node;
import com.byted.cast.linkcommon.cybergarage.xml.Parser;
import com.byted.cast.linkcommon.cybergarage.xml.ParserException;
import java.io.InputStream;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import org.w3c.dom.DOMException;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.xml.sax.InputSource;

/* loaded from: classes43.dex */
public class JaxpParser extends Parser {
    public JaxpParser(ContextManager.CastContext castContext) {
        super(castContext);
    }

    @Override // com.byted.cast.linkcommon.cybergarage.xml.Parser
    public Node parse(InputStream inputStream) throws ParserConfigurationException, ParserException {
        try {
            DocumentBuilderFactory documentBuilderFactoryNewInstance = DocumentBuilderFactory.newInstance();
            documentBuilderFactoryNewInstance.setFeature("http://javax.xml.XMLConstants/feature/secure-processing", true);
            Element documentElement = documentBuilderFactoryNewInstance.newDocumentBuilder().parse(new InputSource(inputStream)).getDocumentElement();
            if (documentElement == null) {
                return null;
            }
            return parse(null, documentElement);
        } catch (Exception e) {
            throw new ParserException(e);
        }
    }

    public Node parse(Node node, org.w3c.dom.Node node2) {
        return parse(node, node2, 0);
    }

    public Node parse(Node node, org.w3c.dom.Node node2, int i) throws DOMException {
        short nodeType = node2.getNodeType();
        String nodeName = node2.getNodeName();
        String nodeValue = node2.getNodeValue();
        NamedNodeMap attributes = node2.getAttributes();
        if (attributes != null) {
            attributes.getLength();
        }
        if (nodeType == 3) {
            node.addValue(nodeValue);
            return node;
        }
        if (nodeType != 1) {
            return node;
        }
        Node node3 = new Node();
        node3.setName(nodeName);
        node3.setValue(nodeValue);
        if (node != null) {
            node.addNode(node3);
        }
        NamedNodeMap attributes2 = node2.getAttributes();
        if (attributes2 != null) {
            int length = attributes2.getLength();
            for (int i2 = 0; i2 < length; i2++) {
                org.w3c.dom.Node nodeItem = attributes2.item(i2);
                node3.setAttribute(nodeItem.getNodeName(), nodeItem.getNodeValue());
            }
        }
        org.w3c.dom.Node firstChild = node2.getFirstChild();
        if (firstChild == null) {
            node3.setValue("");
            return node3;
        }
        do {
            parse(node3, firstChild, i + 1);
            firstChild = firstChild.getNextSibling();
        } while (firstChild != null);
        return node3;
    }
}
