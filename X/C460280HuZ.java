package X;

import java.io.PrintWriter;
import java.io.StringWriter;

/* renamed from: X.0HuZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C460280HuZ {
    public static final char[] LIZ = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static String LIZ(Throwable th) {
        if (th == null) {
            return "";
        }
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    public static String LIZIZ(byte[] bArr) {
        int length = bArr.length;
        if (length <= bArr.length) {
            int i = length * 2;
            char[] cArr = new char[i];
            int i2 = 0;
            for (byte b : bArr) {
                int i3 = b & 255;
                int i4 = i2 + 1;
                char[] cArr2 = LIZ;
                cArr[i2] = cArr2[i3 >> 4];
                i2 = i4 + 1;
                cArr[i4] = cArr2[i3 & 15];
            }
            return String.valueOf(cArr, 0, i);
        }
        throw new IndexOutOfBoundsException();
    }
}
