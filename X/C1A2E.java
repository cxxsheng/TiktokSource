package X;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: X.1A2E, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A2E {
    /* JADX WARN: Type inference failed for: r2v1, types: [X.1A2G, X.1EpI] */
    public static C1A2G LIZ(ByteBuffer byteBuffer) throws IOException {
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        C1A2F c1a2f = new C1A2F(byteBufferDuplicate);
        c1a2f.LIZIZ(4);
        int i = byteBufferDuplicate.getShort() & 65535;
        if (i <= 100) {
            c1a2f.LIZIZ(6);
            int i2 = 0;
            while (true) {
                if (i2 >= i) {
                    break;
                }
                int i3 = c1a2f.LIZ.getInt();
                c1a2f.LIZIZ(4);
                long jLIZ = c1a2f.LIZ();
                c1a2f.LIZIZ(4);
                if (1835365473 == i3) {
                    if (jLIZ != -1) {
                        c1a2f.LIZIZ((int) (jLIZ - c1a2f.LIZ.position()));
                        c1a2f.LIZIZ(12);
                        long jLIZ2 = c1a2f.LIZ();
                        for (int i4 = 0; i4 < jLIZ2; i4++) {
                            int i5 = c1a2f.LIZ.getInt();
                            long jLIZ3 = c1a2f.LIZ();
                            c1a2f.LIZ();
                            if (1164798569 == i5 || 1701669481 == i5) {
                                byteBufferDuplicate.position((int) (jLIZ3 + jLIZ));
                                ?? r2 = new C2297291EpI() { // from class: X.1A2G
                                };
                                byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
                                r2.LIZIZ(byteBufferDuplicate.getInt(byteBufferDuplicate.position()) + byteBufferDuplicate.position(), byteBufferDuplicate);
                                return r2;
                            }
                        }
                    }
                } else {
                    i2++;
                }
            }
            throw new IOException("Cannot read metadata.");
        }
        throw new IOException("Cannot read metadata.");
    }
}
