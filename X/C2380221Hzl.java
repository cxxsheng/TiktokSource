package X;

import java.io.IOException;
import java.util.Arrays;

/* renamed from: X.1Hzl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2380221Hzl {
    public C2380241Hzn[] LIZ = new C2380241Hzn[8192];
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;

    public final C2380231Hzm LIZJ(int i) throws IOException {
        C2380241Hzn c2380241Hzn = this.LIZ[this.LIZIZ];
        if (c2380241Hzn != null ? i >= c2380241Hzn.LIZIZ : i >= this.LIZLLL) {
            return new C2380231Hzm(this, i);
        }
        throw new IOException("Attempt to read the cache which has been cleared; Only clear the cache when it will not be read anymore!");
    }

    public final void LIZ(int i) {
        int iLIZIZ;
        if (i >= this.LIZLLL) {
            iLIZIZ = this.LIZJ;
        } else {
            iLIZIZ = LIZIZ(i);
        }
        if (iLIZIZ < 0) {
            return;
        }
        int i2 = this.LIZIZ;
        int i3 = i2 + iLIZIZ;
        C2380241Hzn[] c2380241HznArr = this.LIZ;
        if (i3 < c2380241HznArr.length) {
            Arrays.fill(c2380241HznArr, i2, i3, (Object) null);
            this.LIZIZ += iLIZIZ;
        } else {
            int length = iLIZIZ - (c2380241HznArr.length - i2);
            Arrays.fill(c2380241HznArr, i2, c2380241HznArr.length, (Object) null);
            Arrays.fill(this.LIZ, 0, length, (Object) null);
            this.LIZIZ = length;
        }
        this.LIZJ -= iLIZIZ;
    }

    public final int LIZIZ(int i) {
        int i2 = this.LIZJ - 1;
        int i3 = 0;
        while (i3 <= i2) {
            int i4 = ((i2 - i3) / 2) + i3;
            int i5 = this.LIZIZ + i4;
            C2380241Hzn[] c2380241HznArr = this.LIZ;
            C2380241Hzn c2380241Hzn = c2380241HznArr[i5 % c2380241HznArr.length];
            int i6 = c2380241Hzn.LIZIZ;
            if (i < i6) {
                i2 = i4 - 1;
            } else if (i >= i6 + c2380241Hzn.LIZJ) {
                i3 = i4 + 1;
            } else {
                return i4;
            }
        }
        return -1;
    }

    public final void LIZLLL(int i, byte[] bArr) {
        int i2 = this.LIZJ;
        C2380241Hzn[] c2380241HznArr = this.LIZ;
        if (i2 >= c2380241HznArr.length) {
            C2380241Hzn[] c2380241HznArr2 = new C2380241Hzn[c2380241HznArr.length * 2];
            int i3 = this.LIZIZ;
            System.arraycopy(c2380241HznArr, i3, c2380241HznArr2, 0, c2380241HznArr.length - i3);
            C2380241Hzn[] c2380241HznArr3 = this.LIZ;
            int length = c2380241HznArr3.length;
            int i4 = this.LIZIZ;
            System.arraycopy(c2380241HznArr3, 0, c2380241HznArr2, length - i4, i4);
            this.LIZ = c2380241HznArr2;
            this.LIZIZ = 0;
        }
        int i5 = this.LIZIZ;
        int i6 = this.LIZJ;
        C2380241Hzn[] c2380241HznArr4 = this.LIZ;
        int length2 = (i5 + i6) % c2380241HznArr4.length;
        int i7 = this.LIZLLL;
        c2380241HznArr4[length2] = new C2380241Hzn(bArr, i7, i);
        this.LIZLLL = i7 + i;
        this.LIZJ = i6 + 1;
    }
}
