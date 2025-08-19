package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fdg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public abstract class AbstractC2315571Fdg {
    public final int LIZ = 64;
    public final int LIZIZ = 16;
    public final byte[] LIZJ = new byte[64];
    public int LIZLLL;
    public long LJ;

    public abstract void LIZ(byte[] bArr);

    public abstract byte[] LIZIZ(long j);

    public abstract void LIZJ();

    public abstract void LIZLLL(byte[] bArr);

    public final byte[] LJ() {
        byte[] bArr = new byte[this.LIZIZ];
        byte[] bArrLIZIZ = LIZIZ(this.LJ);
        int i = 0;
        while (i < bArrLIZIZ.length) {
            int i2 = this.LIZ;
            int i3 = this.LIZLLL;
            int i4 = i2 - i3;
            C2318351FiA.LIZ(i, bArrLIZIZ, i3, this.LIZJ, i4);
            LIZLLL(this.LIZJ);
            this.LIZLLL = 0;
            i += i4;
        }
        LIZ(bArr);
        LIZJ();
        return bArr;
    }

    public final void LJFF(int i, byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        int i2 = 0;
        int i3 = i;
        while (i3 > 0) {
            int iMin = Math.min(this.LIZ - this.LIZLLL, i3);
            C2318351FiA.LIZ(i2, data, this.LIZLLL, this.LIZJ, iMin);
            i3 -= iMin;
            i2 += iMin;
            int i4 = this.LIZLLL + iMin;
            this.LIZLLL = i4;
            int i5 = this.LIZ;
            if (i4 >= i5) {
                this.LIZLLL = i4 - i5;
                LIZLLL(this.LIZJ);
            }
        }
        this.LJ += i;
    }
}
