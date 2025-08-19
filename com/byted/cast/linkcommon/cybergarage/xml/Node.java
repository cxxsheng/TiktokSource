package com.byted.cast.linkcommon.cybergarage.xml;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.io.ByteArrayOutputStream;
import java.io.PrintWriter;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;

/* loaded from: classes43.dex */
public class Node {
    public String applicationUrl;
    public AttributeList attrList;
    public String name;
    public NodeList nodeList;
    public Node parentNode;
    public Object userData;
    public String value;

    public String getApplicationUrl() {
        return this.applicationUrl;
    }

    public String getName() {
        return this.name;
    }

    public Node getParentNode() {
        return this.parentNode;
    }

    public Object getUserData() {
        return this.userData;
    }

    public String getValue() {
        return this.value;
    }

    public int getNAttributes() {
        return this.attrList.size();
    }

    public int getNNodes() {
        return this.nodeList.size();
    }

    public void print() {
        print(true);
    }

    public void removeAllAttributes() {
        this.attrList.clear();
    }

    public void removeAllNodes() {
        this.nodeList.clear();
    }

    public String toString() {
        return toString("utf-8", true);
    }

    public String toXMLString() {
        return toXMLString(true);
    }

    public Node getRootNode() {
        Node node = null;
        for (Node parentNode = getParentNode(); parentNode != null; parentNode = parentNode.getParentNode()) {
            node = parentNode;
        }
        return node;
    }

    public boolean hasAttributes() {
        if (getNAttributes() > 0) {
            return true;
        }
        return false;
    }

    public boolean hasNodes() {
        if (getNNodes() > 0) {
            return true;
        }
        return false;
    }

    public Node() {
        this.name = "";
        this.value = "";
        this.attrList = new AttributeList();
        this.nodeList = new NodeList();
        this.userData = null;
        setUserData(null);
        setParentNode(null);
    }

    public void setApplicationUrl(String str) {
        this.applicationUrl = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setParentNode(Node node) {
        this.parentNode = node;
    }

    public void setUserData(Object obj) {
        this.userData = obj;
    }

    public void setValue(String str) {
        this.value = str;
    }

    public Node(String str) {
        this();
        setName(str);
    }

    public void addAttribute(Attribute attribute) {
        this.attrList.add(attribute);
    }

    public Attribute getAttribute(String str) {
        return this.attrList.getAttribute(str);
    }

    public String getIndentLevelString(int i) {
        return getIndentLevelString(i, "    ");
    }

    public Node getNode(String str) {
        return this.nodeList.getNode(str);
    }

    public Node getNodeEndsWith(String str) {
        return this.nodeList.getEndsWith(str);
    }

    public boolean isName(String str) {
        return this.name.equals(str);
    }

    public boolean removeAttribute(Attribute attribute) {
        return this.attrList.remove(attribute);
    }

    public void setValue(int i) {
        setValue(Integer.toString(i));
    }

    public void addNode(Node node) {
        node.setParentNode(this);
        this.nodeList.add(node);
    }

    public Attribute getAttribute(int i) {
        return this.attrList.getAttribute(i);
    }

    public int getAttributeIntegerValue(String str) {
        try {
            return Integer.parseInt(getAttributeValue(str));
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    public String getAttributeValue(String str) {
        Attribute attribute = getAttribute(str);
        if (attribute != null) {
            return attribute.getValue();
        }
        return "";
    }

    public Node getNode(int i) {
        return this.nodeList.getNode(i);
    }

    public String getNodeValue(String str) {
        Node node = getNode(str);
        if (node != null) {
            return node.getValue();
        }
        return "";
    }

    public void print(boolean z) {
        PrintWriter printWriter = new PrintWriter(System.out);
        output(printWriter, 0, z);
        printWriter.flush();
    }

    public boolean removeAttribute(String str) {
        return removeAttribute(getAttribute(str));
    }

    public boolean removeNode(Node node) {
        node.setParentNode(null);
        return this.nodeList.remove(node);
    }

    public void addValue(String str) {
        if (this.value == null) {
            this.value = str;
        } else if (str != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.value);
            sb.append(str);
            this.value = StringBuilderCache.release(sb);
        }
    }

    public int getIndex(String str) {
        Iterator it = this.nodeList.iterator();
        int i = -1;
        while (it.hasNext()) {
            i++;
            if (((Node) it.next()).getName().equals(str)) {
                break;
            }
        }
        return i;
    }

    public boolean removeNode(String str) {
        return this.nodeList.remove(getNode(str));
    }

    public String toXMLString(boolean z) {
        return toString().replaceAll("<", "&lt;").replaceAll(">", "&gt;").replaceAll("&", "&amp;").replaceAll("\"", "&quot;").replaceAll("'", "&apos;");
    }

    public void outputAttributes(PrintWriter printWriter) {
        int nAttributes = getNAttributes();
        for (int i = 0; i < nAttributes; i++) {
            Attribute attribute = getAttribute(i);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" ");
            sb.append(attribute.getName());
            sb.append("=\"");
            sb.append(XML.escapeXMLChars(attribute.getValue()));
            sb.append("\"");
            printWriter.print(StringBuilderCache.release(sb));
        }
        if (getName().startsWith("dlna:")) {
            printWriter.print(" xmlns:dlna=\"urn:schemas-dlna-org:device-1-0\"");
        } else if (getName().equals("root")) {
            printWriter.print(" xmlns=\"urn:schemas-upnp-org:device-1-0\"");
        } else {
            if (!getName().equals("scpd")) {
                return;
            }
            printWriter.print(" xmlns=\"urn:schemas-upnp-org:service-1-0\"");
        }
    }

    public boolean set(Node node) {
        if (node == null) {
            return false;
        }
        setName(node.getName());
        setValue(node.getValue());
        removeAllAttributes();
        int nAttributes = node.getNAttributes();
        for (int i = 0; i < nAttributes; i++) {
            addAttribute(new Attribute(node.getAttribute(i)));
        }
        removeAllNodes();
        int nNodes = node.getNNodes();
        for (int i2 = 0; i2 < nNodes; i2++) {
            Node node2 = node.getNode(i2);
            Node node3 = new Node();
            node3.set(node2);
            addNode(node3);
        }
        return true;
    }

    public void insertAttributeAt(Attribute attribute, int i) {
        this.attrList.insertElementAt(attribute, i);
    }

    public void setAttribute(String str, int i) {
        setAttribute(str, Integer.toString(i));
    }

    public Node(String str, String str2) {
        this();
        setName(str, str2);
    }

    public void addAttribute(String str, String str2) {
        addAttribute(new Attribute(str, str2));
    }

    public void insertNode(Node node, int i) {
        node.setParentNode(this);
        this.nodeList.insertElementAt(node, i);
    }

    public String getIndentLevelString(int i, String str) {
        StringBuffer stringBuffer = new StringBuffer(str.length() * i);
        for (int i2 = 0; i2 < i; i2++) {
            stringBuffer.append(str);
        }
        return stringBuffer.toString();
    }

    public void setAttribute(String str, String str2) {
        Attribute attribute = getAttribute(str);
        if (attribute != null) {
            attribute.setValue(str2);
        } else {
            addAttribute(new Attribute(str, str2));
        }
    }

    public void setName(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(str2);
        this.name = StringBuilderCache.release(sb);
    }

    public void setNameSpace(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("xmlns:");
        sb.append(str);
        setAttribute(StringBuilderCache.release(sb), str2);
    }

    public void setNode(String str, String str2) {
        Node node = getNode(str);
        if (node != null) {
            node.setValue(str2);
            return;
        }
        Node node2 = new Node(str);
        node2.setValue(str2);
        addNode(node2);
    }

    public String toString(String str, boolean z) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        PrintWriter printWriter = new PrintWriter(byteArrayOutputStream);
        output(printWriter, 0, z);
        printWriter.flush();
        if (str != null) {
            try {
                if (str.length() > 0) {
                    return byteArrayOutputStream.toString(str);
                }
            } catch (UnsupportedEncodingException unused) {
            }
        }
        return byteArrayOutputStream.toString();
    }

    public void output(PrintWriter printWriter, int i, boolean z) {
        String indentLevelString = getIndentLevelString(i);
        String name = getName();
        String value = getValue();
        if (hasNodes() && z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(indentLevelString);
            sb.append("<");
            sb.append(name);
            printWriter.print(StringBuilderCache.release(sb));
            outputAttributes(printWriter);
            printWriter.println(">");
            int nNodes = getNNodes();
            for (int i2 = 0; i2 < nNodes; i2++) {
                getNode(i2).output(printWriter, i + 1, true);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(indentLevelString);
            sb2.append("</");
            sb2.append(name);
            sb2.append(">");
            printWriter.println(StringBuilderCache.release(sb2));
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(indentLevelString);
        sb3.append("<");
        sb3.append(name);
        printWriter.print(StringBuilderCache.release(sb3));
        outputAttributes(printWriter);
        if (value != null && value.length() != 0) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(">");
            sb4.append(XML.escapeXMLChars(value));
            sb4.append("</");
            sb4.append(name);
            sb4.append(">");
            printWriter.println(StringBuilderCache.release(sb4));
            return;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("></");
        sb5.append(name);
        sb5.append(">");
        printWriter.println(StringBuilderCache.release(sb5));
    }
}
