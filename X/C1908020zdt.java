package X;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/* renamed from: X.0zdt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1908020zdt {
    public static boolean LIZJ(String str) {
        return str.matches("\\d+");
    }

    public static boolean LIZIZ(String str) {
        if (str != null && str.length() != 0) {
            return false;
        }
        return true;
    }

    public static String LIZ(String str) throws IOException {
        StringBuffer stringBuffer = new StringBuffer();
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(str));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line != null) {
                        stringBuffer.append(line);
                    } else {
                        bufferedReader.close();
                        return stringBuffer.toString();
                    }
                } finally {
                }
            }
        } catch (Exception unused) {
            return "";
        }
    }
}
