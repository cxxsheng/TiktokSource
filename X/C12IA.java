package X;

import java.io.DataInput;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: X.12IA, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12IA {
    public static final byte[] LIZ = {108, 116, 108, 111, 118, 101, 122, 104};

    public static boolean LIZ(byte[] bArr) {
        if (bArr.length != 8) {
            return false;
        }
        int i = 0;
        while (bArr[i] == LIZ[i]) {
            i++;
            if (i >= 8) {
                return true;
            }
        }
        return false;
    }

    public static short LIZIZ(DataInput dataInput) throws IOException {
        byte[] bArr = new byte[2];
        ((RandomAccessFile) dataInput).readFully(bArr);
        return ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN).getShort(0);
    }
}
