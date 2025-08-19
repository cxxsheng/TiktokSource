package X;

import com.ss.android.ugc.aweme.lego.experiment.EnvExperiment;
import java.util.Arrays;

/* renamed from: X.0wI0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1779130wI0 implements Cloneable {
    public int[] a;
    public int b;

    public final Object clone() {
        return new C1779130wI0((int[]) this.a.clone(), this.b);
    }

    public final int hashCode() {
        return (this.b * 31) + Arrays.hashCode(this.a);
    }

    public C1779130wI0() {
        this.a = new int[1];
    }

    public final String toString() {
        char c;
        int i = this.b;
        StringBuilder sb = new StringBuilder(i + (i / 8) + 1);
        for (int i2 = 0; i2 < this.b; i2++) {
            if ((i2 & 7) == 0) {
                sb.append(' ');
            }
            if (LJFF(i2)) {
                c = 'X';
            } else {
                c = '.';
            }
            sb.append(c);
        }
        return sb.toString();
    }

    public final void LJIIJJI() {
        int[] iArr = new int[this.a.length];
        int i = (this.b - 1) / 32;
        int i2 = i + 1;
        for (int i3 = 0; i3 < i2; i3++) {
            long j = this.a[i3];
            long j2 = ((j & 1431655765) << 1) | ((j >> 1) & 1431655765);
            long j3 = ((j2 & 858993459) << 2) | ((j2 >> 2) & 858993459);
            long j4 = ((j3 & 252645135) << 4) | ((j3 >> 4) & 252645135);
            long j5 = ((j4 & 16711935) << 8) | ((j4 >> 8) & 16711935);
            iArr[i - i3] = (int) (((j5 & EnvExperiment.INTERVAL_MASK) << 16) | ((j5 >> 16) & EnvExperiment.INTERVAL_MASK));
        }
        int i4 = this.b;
        int i5 = i2 << 5;
        if (i4 != i5) {
            int i6 = i5 - i4;
            int i7 = iArr[0] >>> i6;
            for (int i8 = 1; i8 < i2; i8++) {
                int i9 = iArr[i8];
                iArr[i8 - 1] = i7 | (i9 << (32 - i6));
                i7 = i9 >>> i6;
            }
            iArr[i2 - 1] = i7;
        }
        this.a = iArr;
    }

    public C1779130wI0(int i) {
        this.b = i;
        this.a = new int[(i + 31) / 32];
    }

    public final void LJIILIIL(int i) {
        int[] iArr = this.a;
        int i2 = i / 32;
        iArr[i2] = (1 << (i & 31)) | iArr[i2];
    }

    public final void LIZ(boolean z) {
        LIZJ(this.b + 1);
        if (z) {
            int[] iArr = this.a;
            int i = this.b;
            int i2 = i / 32;
            iArr[i2] = (1 << (i & 31)) | iArr[i2];
        }
        this.b++;
    }

    public final void LIZJ(int i) {
        int[] iArr = this.a;
        if (i > (iArr.length << 5)) {
            int[] iArr2 = new int[(i + 31) / 32];
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            this.a = iArr2;
        }
    }

    public final boolean LJFF(int i) {
        if (((1 << (i & 31)) & this.a[i / 32]) != 0) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1779130wI0)) {
            return false;
        }
        C1779130wI0 c1779130wI0 = (C1779130wI0) obj;
        if (this.b != c1779130wI0.b || !Arrays.equals(this.a, c1779130wI0.a)) {
            return false;
        }
        return true;
    }

    public final int LJII(int i) {
        int i2 = this.b;
        if (i >= i2) {
            return i2;
        }
        int i3 = i / 32;
        int i4 = (-(1 << (i & 31))) & this.a[i3];
        while (i4 == 0) {
            i3++;
            int[] iArr = this.a;
            if (i3 == iArr.length) {
                return this.b;
            }
            i4 = iArr[i3];
        }
        return Math.min((i3 << 5) + Integer.numberOfTrailingZeros(i4), this.b);
    }

    public final int LJIIIIZZ(int i) {
        int i2 = this.b;
        if (i >= i2) {
            return i2;
        }
        int i3 = i / 32;
        int i4 = (-(1 << (i & 31))) & (~this.a[i3]);
        while (i4 == 0) {
            i3++;
            int[] iArr = this.a;
            if (i3 == iArr.length) {
                return this.b;
            }
            i4 = ~iArr[i3];
        }
        return Math.min((i3 << 5) + Integer.numberOfTrailingZeros(i4), this.b);
    }

    public C1779130wI0(int[] iArr, int i) {
        this.a = iArr;
        this.b = i;
    }

    public final void LIZIZ(int i, int i2) {
        if (i2 >= 0 && i2 <= 32) {
            LIZJ(this.b + i2);
            while (i2 > 0) {
                boolean z = true;
                if (((i >> (i2 - 1)) & 1) != 1) {
                    z = false;
                }
                LIZ(z);
                i2--;
            }
            return;
        }
        throw new IllegalArgumentException("Num bits must be between 0 and 32");
    }

    public final boolean LJIIIZ(int i, int i2) {
        int i3;
        if (i2 >= i && i >= 0 && i2 <= this.b) {
            if (i2 == i) {
                return true;
            }
            int i4 = i2 - 1;
            int i5 = i / 32;
            int i6 = i4 / 32;
            for (int i7 = i5; i7 <= i6; i7++) {
                int i8 = 31;
                if (i7 > i5) {
                    i3 = 0;
                } else {
                    i3 = i & 31;
                }
                if (i7 >= i6) {
                    i8 = 31 & i4;
                }
                if ((((2 << i8) - (1 << i3)) & this.a[i7]) != 0) {
                    return false;
                }
            }
            return true;
        }
        throw new IllegalArgumentException();
    }
}
