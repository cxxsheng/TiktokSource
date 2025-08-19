package X;

import com.bytedance.android.chunkstreamprediction.network.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: X.1Hsd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2375801Hsd {
    public final InputStream LIZ;
    public Logger LIZIZ = new C1291440jbP();
    public final StringBuilder LIZJ = new StringBuilder(10);
    public int LIZLLL;

    public final C2369901Hj7 LIZ() throws IOException, NumberFormatException {
        if (this.LIZLLL <= 0 || (this.LIZ.read() == 13 && this.LIZ.read() == 10)) {
            this.LIZLLL++;
            this.LIZJ.setLength(0);
            while (true) {
                int i = this.LIZ.read();
                if (i != -1) {
                    if (i == 13) {
                        if (this.LIZ.read() == 10) {
                            int i2 = Integer.parseInt(this.LIZJ.toString(), 16);
                            Logger logger = this.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("nextChunkSize: ");
                            sb.append(i2);
                            logger.i("ZeroCopyChunkedStream", StringBuilderCache.release(sb));
                            if (i2 == 0) {
                                return null;
                            }
                            return new C2369901Hj7(i2, this.LIZ);
                        }
                        throw new IOException("Chunk header not end with CRLF");
                    }
                    if (Character.digit(i, 16) != -1) {
                        this.LIZJ.append((char) i);
                    } else {
                        throw new IOException("Chunk header is not hex string");
                    }
                } else {
                    throw new IOException("Unexpected EOF");
                }
            }
        } else {
            throw new IOException("Chunk data not end with CRLF");
        }
    }

    public C2375801Hsd(InputStream inputStream) {
        this.LIZ = new BufferedInputStream(inputStream);
    }
}
