package com.byted.cast.linkcommon.cybergarage.xml.parser;

import com.byted.cast.common.ContextManager;
import com.byted.cast.linkcommon.cybergarage.xml.Node;
import com.byted.cast.linkcommon.cybergarage.xml.Parser;
import com.byted.cast.linkcommon.cybergarage.xml.ParserException;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.io.InputStream;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* loaded from: classes43.dex */
public class XmlPullParser extends Parser {
    public XmlPullParser(ContextManager.CastContext castContext) {
        super(castContext);
    }

    @Override // com.byted.cast.linkcommon.cybergarage.xml.Parser
    public Node parse(InputStream inputStream) throws XmlPullParserException, ParserException {
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
            return parse(xmlPullParserFactoryNewInstance.newPullParser(), inputStream);
        } catch (Exception e) {
            throw new ParserException(e);
        }
    }

    public Node parse(org.xmlpull.v1.XmlPullParser xmlPullParser, InputStream inputStream) throws XmlPullParserException, ParserException, IOException {
        Node node;
        Node node2 = null;
        try {
            xmlPullParser.setInput(inputStream, null);
            int eventType = xmlPullParser.getEventType();
            Node node3 = null;
            while (eventType != 1) {
                if (eventType != 2) {
                    if (eventType != 3) {
                        if (eventType == 4) {
                            String text = xmlPullParser.getText();
                            if (text != null && node3 != null) {
                                node3.setValue(text);
                            }
                        } else {
                            continue;
                        }
                        eventType = xmlPullParser.next();
                    } else {
                        node = node3.getParentNode();
                    }
                } else {
                    node = new Node();
                    String prefix = xmlPullParser.getPrefix();
                    String name = xmlPullParser.getName();
                    StringBuffer stringBuffer = new StringBuffer();
                    if (prefix != null && prefix.length() > 0) {
                        stringBuffer.append(prefix);
                        stringBuffer.append(Constants.COLON_SEPARATOR);
                    }
                    if (name != null && name.length() > 0) {
                        stringBuffer.append(name);
                    }
                    node.setName(stringBuffer.toString());
                    int attributeCount = xmlPullParser.getAttributeCount();
                    for (int i = 0; i < attributeCount; i++) {
                        node.setAttribute(xmlPullParser.getAttributeName(i), xmlPullParser.getAttributeValue(i));
                    }
                    if (node3 != null) {
                        node3.addNode(node);
                    }
                    if (node2 == null) {
                        node2 = node;
                    }
                }
                node3 = node;
                eventType = xmlPullParser.next();
            }
            return node2;
        } catch (Exception e) {
            throw new ParserException(e);
        }
    }
}
