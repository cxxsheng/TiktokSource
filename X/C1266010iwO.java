package X;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: X.0iwO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1266010iwO {
    public final OutputStream LIZ;
    public final C1266450ix6 LIZIZ;
    public final boolean LIZJ;

    public static byte[] LIZ(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int i = inputStream.read(bArr);
            if (-1 != i) {
                byteArrayOutputStream.write(bArr, 0, i);
            } else {
                inputStream.close();
                try {
                    return byteArrayOutputStream.toByteArray();
                } finally {
                    C1265480ivX.LIZ(byteArrayOutputStream);
                }
            }
        }
    }

    public C1266010iwO(OutputStream outputStream, boolean z) {
        C1266450ix6 c1266450ix6 = new C1266450ix6(outputStream);
        this.LIZIZ = c1266450ix6;
        if (z) {
            this.LIZ = new C1266020iwP(c1266450ix6);
        } else {
            this.LIZ = new C1266320iwt(c1266450ix6);
        }
        this.LIZJ = z;
    }
}
