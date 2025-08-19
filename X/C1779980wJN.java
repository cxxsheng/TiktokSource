package X;

import java.lang.reflect.Array;

/* renamed from: X.0wJN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1779980wJN {
    public final C1780000wJP[] LIZ;
    public int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;

    public final C1780000wJP LIZ() {
        return this.LIZ[this.LIZIZ];
    }

    public C1779980wJN(int i, int i2) {
        C1780000wJP[] c1780000wJPArr = new C1780000wJP[i];
        this.LIZ = c1780000wJPArr;
        int length = c1780000wJPArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            this.LIZ[i3] = new C1780000wJP(((i2 + 4) * 17) + 1);
        }
        this.LIZLLL = i2 * 17;
        this.LIZJ = i;
        this.LIZIZ = -1;
    }

    public final byte[][] LIZIZ(int i, int i2) {
        byte[][] bArr = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, this.LIZJ * i2, this.LIZLLL * i);
        int i3 = this.LIZJ * i2;
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = (i3 - i4) - 1;
            C1780000wJP c1780000wJP = this.LIZ[i4 / i2];
            int length = c1780000wJP.LIZ.length * i;
            byte[] bArr2 = new byte[length];
            for (int i6 = 0; i6 < length; i6++) {
                bArr2[i6] = c1780000wJP.LIZ[i6 / i];
            }
            bArr[i5] = bArr2;
        }
        return bArr;
    }
}
