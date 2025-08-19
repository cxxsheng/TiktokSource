package X;

import java.nio.ByteBuffer;
import kotlin.text.Charsets;

/* renamed from: X.0iVl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1249500iVl {
    public ByteBuffer LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJI;
    public int LJII;
    public C1249260iVN LJIIIIZZ;
    public final byte LIZ = (byte) 161;
    public final byte LIZIZ = (byte) 8;
    public byte[] LJFF = new byte[0];

    /* JADX WARN: Multi-variable type inference failed */
    public final C1249260iVN LIZJ() {
        ByteBuffer byteBuffer = this.LIZJ;
        if (byteBuffer == null) {
            return null;
        }
        byteBuffer.rewind();
        byte b = byteBuffer.get();
        byte b2 = byteBuffer.get();
        if (b != this.LIZ || b2 != this.LIZIZ) {
            return null;
        }
        byte b3 = byteBuffer.get();
        int i = byteBuffer.getInt();
        int i2 = byteBuffer.get();
        C1249260iVN c1249260iVN = new C1249260iVN(b, b2, b3, i, i2, byteBuffer.getInt());
        byte[] bArr = new byte[i2];
        byteBuffer.get(bArr);
        c1249260iVN.LIZ = new String(bArr, Charsets.UTF_8);
        return c1249260iVN;
    }

    public final void LIZIZ(byte b) {
        ByteBuffer byteBuffer = this.LIZJ;
        if (byteBuffer != null) {
            this.LIZLLL = 0;
            if (b == 3) {
                byteBuffer.clear();
            } else {
                byteBuffer.rewind();
            }
            LIZLLL(b, byteBuffer);
        }
    }

    public static void LIZ(C1249500iVl c1249500iVl, byte[] bArr) {
        int length = bArr.length;
        ByteBuffer byteBuffer = c1249500iVl.LIZJ;
        if (byteBuffer != null) {
            byteBuffer.position(c1249500iVl.LJII + c1249500iVl.LIZLLL);
            byteBuffer.put(bArr, 0, length);
            int i = c1249500iVl.LIZLLL + length;
            c1249500iVl.LIZLLL = i;
            byteBuffer.putInt(8, i);
        }
    }

    public final void LIZLLL(byte b, ByteBuffer byteBuffer) {
        byteBuffer.rewind();
        byteBuffer.put(this.LIZ);
        byteBuffer.put(this.LIZIZ);
        byteBuffer.put(b);
        byteBuffer.putInt(this.LJ);
        byteBuffer.put((byte) this.LJFF.length);
        byteBuffer.putInt(0);
        byteBuffer.put(this.LJFF);
    }
}
