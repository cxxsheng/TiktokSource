package X;

import java.nio.ByteBuffer;

/* renamed from: X.0vrR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1762660vrR extends C1763790vtG {
    public final ByteBuffer LIZJ;

    public C1762660vrR(int i) {
        super(new byte[1]);
        this.LIZJ = ByteBuffer.allocateDirect(i);
    }

    public final void LJII(int i) {
        byte[] bArr = new byte[4];
        int i2 = 0;
        do {
            bArr[i2] = (byte) ((i >> (i2 * 8)) & 255);
            i2++;
        } while (i2 < 4);
        this.LIZJ.put(bArr);
    }
}
