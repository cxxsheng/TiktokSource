package com.byted.cast.linkcommon.cybergarage.xml;

/* loaded from: classes3.dex */
public class XML {
    public static final String escapeXMLChars(String str) {
        return escapeXMLChars(str, true);
    }

    public static final String unescapeXMLChars(String str) {
        if (str == null) {
            return "";
        }
        return str.replace("&amp;", "&").replace("&lt;", "<").replace("&gt;", ">").replace("&apos;", "'").replace("&quot;", "\"");
    }

    public static final String escapeXMLChars(String str, boolean z) {
        String str2;
        if (str == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        int length = str.length();
        char[] cArr = new char[length];
        str.getChars(0, length, cArr, 0);
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char c = cArr[i2];
            if (c != '\"') {
                if (c != '<') {
                    if (c != '>') {
                        if (c != '&') {
                            if (c == '\'' && z) {
                                str2 = "&apos;";
                            }
                        } else {
                            str2 = "&amp;";
                        }
                    } else {
                        str2 = "&gt;";
                    }
                } else {
                    str2 = "&lt;";
                }
                stringBuffer.append(cArr, i, i2 - i);
                stringBuffer.append(str2);
                i = i2 + 1;
            } else if (z) {
                str2 = "&quot;";
                stringBuffer.append(cArr, i, i2 - i);
                stringBuffer.append(str2);
                i = i2 + 1;
            }
        }
        if (i == 0) {
            return str;
        }
        stringBuffer.append(cArr, i, length - i);
        return stringBuffer.toString();
    }
}
