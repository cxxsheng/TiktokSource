package com.byted.cast.linkcommon.cybergarage.upnp;

import com.byted.cast.linkcommon.cybergarage.xml.Node;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes43.dex */
public class Icon {
    public byte[] bytes;
    public Node iconNode;
    public Object userData;

    public Node getIconNode() {
        return this.iconNode;
    }

    public Object getUserData() {
        return this.userData;
    }

    public Icon() {
        this(new Node("icon"));
    }

    public String getMimeType() {
        return getIconNode().getNodeValue("mimetype");
    }

    public String getURL() {
        return getIconNode().getNodeValue("url");
    }

    public boolean hasMimeType() {
        String mimeType = getMimeType();
        if (mimeType == null || mimeType.length() <= 0) {
            return false;
        }
        return true;
    }

    public boolean hasURL() {
        String url = getURL();
        if (url == null || url.length() <= 0) {
            return false;
        }
        return true;
    }

    public int getDepth() {
        try {
            return Integer.parseInt(getIconNode().getNodeValue("depth"));
        } catch (Exception unused) {
            return 0;
        }
    }

    public int getHeight() {
        try {
            return Integer.parseInt(getIconNode().getNodeValue("height"));
        } catch (Exception unused) {
            return 0;
        }
    }

    public int getWidth() {
        try {
            return Integer.parseInt(getIconNode().getNodeValue("width"));
        } catch (Exception unused) {
            return 0;
        }
    }

    public byte[] getBytes() throws IOException {
        if (this.bytes == null && hasURL()) {
            try {
                InputStream resourceAsStream = Icon.class.getResourceAsStream(getURL());
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                while (true) {
                    int i = resourceAsStream.read();
                    if (i == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(i);
                }
                resourceAsStream.close();
                this.bytes = byteArrayOutputStream.toByteArray();
            } catch (Exception unused) {
            }
        }
        return this.bytes;
    }

    public boolean hasBytes() throws IOException {
        InputStream resourceAsStream;
        if (this.bytes != null) {
            return true;
        }
        if (hasURL() && (resourceAsStream = Icon.class.getResourceAsStream(getURL())) != null) {
            try {
                resourceAsStream.close();
                return true;
            } catch (IOException e) {
                e.printStackTrace();
                return true;
            }
        }
        return false;
    }

    public void setBytes(byte[] bArr) {
        this.bytes = bArr;
    }

    public void setUserData(Object obj) {
        this.userData = obj;
    }

    public Icon(Node node) {
        this.iconNode = node;
    }

    public void setDepth(int i) {
        try {
            setDepth(Integer.toString(i));
        } catch (Exception unused) {
        }
    }

    public void setHeight(int i) {
        try {
            setHeight(Integer.toString(i));
        } catch (Exception unused) {
        }
    }

    public void setWidth(int i) {
        try {
            setWidth(Integer.toString(i));
        } catch (Exception unused) {
        }
    }

    public static boolean isIconNode(Node node) {
        return "icon".equals(node.getName());
    }

    public boolean isURL(String str) {
        String url;
        if (str == null || (url = getURL()) == null) {
            return false;
        }
        return url.equals(str);
    }

    public void setDepth(String str) {
        getIconNode().setNode("depth", str);
    }

    public void setHeight(String str) {
        getIconNode().setNode("height", str);
    }

    public void setMimeType(String str) {
        getIconNode().setNode("mimetype", str);
    }

    public void setURL(String str) {
        getIconNode().setNode("url", str);
    }

    public void setWidth(String str) {
        getIconNode().setNode("width", str);
    }
}
