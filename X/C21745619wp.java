package X;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: X.19wp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21745619wp {
    public static void LIZ(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[32768];
        while (true) {
            int i = inputStream.read(bArr);
            if (i >= 0) {
                outputStream.write(bArr, 0, i);
            } else {
                return;
            }
        }
    }

    public static void LIZIZ(InputStream inputStream, byte[] bArr, int i) throws IOException {
        int i2 = 0;
        while (i2 < i) {
            int i3 = inputStream.read(bArr, i2, i - i2);
            if (i3 != -1) {
                i2 += i3;
            } else {
                throw new IOException("truncated input stream");
            }
        }
    }
}
