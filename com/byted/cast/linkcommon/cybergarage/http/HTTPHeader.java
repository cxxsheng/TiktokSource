package com.byted.cast.linkcommon.cybergarage.http;

import android.text.TextUtils;
import com.byted.cast.common.Logger;
import com.byted.cast.common.Utils;
import java.io.IOException;
import java.io.LineNumberReader;
import java.io.StringReader;

/* loaded from: classes43.dex */
public class HTTPHeader {
    public static int MAX_LENGTH = 1024;
    public String name;
    public String value;

    public String getName() {
        return this.name;
    }

    public String getValue() {
        return this.value;
    }

    public boolean hasName() {
        String str = this.name;
        if (str != null && str.length() > 0) {
            return true;
        }
        return false;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setValue(String str) {
        this.value = str;
    }

    public HTTPHeader(String str) {
        int iIndexOf;
        setName("");
        setValue("");
        if (TextUtils.isEmpty(str) || (iIndexOf = str.indexOf(58)) < 0) {
            return;
        }
        String strNewString = Utils.newString(str.getBytes(), 0, iIndexOf);
        String strNewString2 = Utils.newString(str.getBytes(), iIndexOf + 1, (str.length() - iIndexOf) - 1);
        setName(strNewString.trim());
        setValue(strNewString2.trim());
    }

    public HTTPHeader(String str, String str2) {
        setName(str);
        setValue(str2);
    }

    public static final int getIntegerValue(byte[] bArr, String str) {
        try {
            return Integer.parseInt(getValue(bArr, str));
        } catch (Exception unused) {
            return 0;
        }
    }

    public static final String getValue(byte[] bArr, String str) {
        return getValue(new String(bArr), str);
    }

    public static final int getIntegerValue(String str, String str2) {
        try {
            return Integer.parseInt(getValue(str, str2));
        } catch (Exception unused) {
            return 0;
        }
    }

    public static final String getValue(String str, String str2) {
        StringReader stringReader = new StringReader(str);
        int iMin = Math.min(str.length(), MAX_LENGTH);
        if (iMin <= 0) {
            iMin = MAX_LENGTH;
        }
        return getValue(new LineNumberReader(stringReader, iMin), str2);
    }

    public static final String getValue(LineNumberReader lineNumberReader, String str) throws IOException {
        String upperCase = str.toUpperCase();
        try {
            String line = lineNumberReader.readLine();
            while (line != null && line.length() > 0) {
                HTTPHeader hTTPHeader = new HTTPHeader(line);
                if (!hTTPHeader.hasName()) {
                    line = lineNumberReader.readLine();
                } else if (!hTTPHeader.getName().toUpperCase().equals(upperCase)) {
                    line = lineNumberReader.readLine();
                } else {
                    return hTTPHeader.getValue();
                }
            }
            return "";
        } catch (IOException e) {
            Logger.d("HTTPHeader", e.getMessage());
            return "";
        }
    }
}
