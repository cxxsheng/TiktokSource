package X;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: X.0izb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1268000izb {
    public static String LIZ(InputStream inputStream) throws IOException {
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = inputStream.read(bArr, 0, 1024);
                    if (i != -1) {
                        byteArrayOutputStream.write(bArr, 0, i);
                    } else {
                        String str = new String(byteArrayOutputStream.toByteArray(), "UTF-8");
                        try {
                            inputStream.close();
                            return str;
                        } catch (Exception unused) {
                            int i2 = C1278940jHF.LIZ;
                            return str;
                        }
                    }
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                    throw th;
                } catch (Exception unused2) {
                    int i3 = C1278940jHF.LIZ;
                    throw th;
                }
            }
            throw th;
        }
    }
}
