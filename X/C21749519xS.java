package X;

import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;

/* renamed from: X.19xS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21749519xS extends DataInputStream {
    public final int LIZIZ() {
        return readByte() & 255;
    }

    public final String LIZ() throws IOException {
        int iLIZJ = LIZJ();
        if (iLIZJ == 0) {
            return "";
        }
        byte[] bArr = new byte[iLIZJ];
        if (read(bArr, 0, iLIZJ) == -1) {
            return "";
        }
        return new String(bArr, Charset.defaultCharset());
    }

    public final int LIZJ() throws IOException {
        int unsignedByte = readUnsignedByte();
        int i = unsignedByte & NitaOptAB.OPEN_ALL;
        int i2 = 7;
        while (unsignedByte > 127) {
            unsignedByte = readUnsignedByte();
            i |= (unsignedByte & NitaOptAB.OPEN_ALL) << i2;
            i2 += 7;
        }
        return i;
    }

    public C21749519xS(InputStream inputStream) {
        super(inputStream);
    }
}
