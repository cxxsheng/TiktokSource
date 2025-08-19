package X;

import com.ss.android.ugc.aweme.lego.experiment.EnvExperiment;
import java.io.InvalidObjectException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.zip.CRC32;

/* renamed from: X.19qt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21708819qt {
    public final int LIZ;
    public final int LIZIZ;
    public final byte[] LIZJ;

    public static C21708819qt LIZ(byte[] bArr) throws InvalidObjectException {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.BIG_ENDIAN);
        short s = byteBufferWrap.getShort();
        short s2 = byteBufferWrap.getShort();
        int i = byteBufferWrap.getInt();
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, byteBufferWrap.position(), bArr.length);
        CRC32 crc32 = new CRC32();
        crc32.update(bArrCopyOfRange);
        long value = crc32.getValue();
        if (((short) ((value >> 16) ^ (EnvExperiment.INTERVAL_MASK & value))) == s) {
            return new C21708819qt(bArrCopyOfRange, i, 1.0d / s2);
        }
        throw new InvalidObjectException("Bad checksum");
    }

    public C21708819qt(byte[] bArr, int i, double d) {
        int i2;
        if (i >= 1 && 1.0d > d && d > 1.0E-9d) {
            double d2 = -(Math.log(d) / 0.480453013918201d);
            int i3 = (int) (i * d2);
            this.LIZ = i3;
            int i4 = i3 / 8;
            if (i3 % 8 != 0) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            int i5 = i4 + i2;
            if (bArr != null) {
                if (i5 == bArr.length) {
                    this.LIZJ = bArr;
                } else {
                    throw new RuntimeException(String.format("Expected %d bytes, got %d", Integer.valueOf(i5), Integer.valueOf(bArr.length)));
                }
            } else {
                this.LIZJ = new byte[i5];
            }
            this.LIZIZ = (int) Math.ceil(d2 * 0.693147180559945d);
            return;
        }
        throw new RuntimeException("Invalid params for bloom filter");
    }
}
