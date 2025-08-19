package com.byted.cast.linkcommon.cybergarage.soap;

import com.byted.cast.linkcommon.cybergarage.xml.Node;
import com.byted.cast.linkcommon.cybergarage.xml.Parser;

/* loaded from: classes43.dex */
public class SOAP {
    public static Parser xmlParser;

    public static final Parser getXMLParser() {
        return xmlParser;
    }

    public static final Node createEnvelopeBodyNode() {
        Node node = new Node("s:Envelope");
        node.setAttribute("xmlns:s", "http://schemas.xmlsoap.org/soap/envelope/");
        node.setAttribute("s:encodingStyle", "http://schemas.xmlsoap.org/soap/encoding/");
        node.addNode(new Node("s:Body"));
        return node;
    }

    public static final void setXMLParser(Parser parser) {
        xmlParser = parser;
    }
}
