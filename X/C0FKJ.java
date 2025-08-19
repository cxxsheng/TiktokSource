package X;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FKJ, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FKJ {
    public int[] LIZ;
    public int LIZIZ;

    public C0FKJ(int i) {
        this.LIZ = new int[i];
    }

    public final void LIZJ(int i, int i2) {
        if (i < i2) {
            int i3 = i - 3;
            for (int i4 = i; i4 < i2; i4 += 3) {
                int[] iArr = this.LIZ;
                int i5 = iArr[i4];
                int i6 = iArr[i2];
                if (i5 < i6 || (i5 == i6 && iArr[i4 + 1] <= iArr[i2 + 1])) {
                    i3 += 3;
                    LIZLLL(i3, i4);
                }
            }
            int i7 = i3 + 3;
            LIZLLL(i7, i2);
            LIZJ(i, i7 - 3);
            LIZJ(i7 + 3, i2);
        }
    }

    public final void LIZLLL(int i, int i2) {
        int[] iArr = this.LIZ;
        int i3 = iArr[i];
        iArr[i] = iArr[i2];
        iArr[i2] = i3;
        int i4 = i + 1;
        int i5 = i2 + 1;
        int i6 = iArr[i4];
        iArr[i4] = iArr[i5];
        iArr[i5] = i6;
        int i7 = i + 2;
        int i8 = i2 + 2;
        int i9 = iArr[i7];
        iArr[i7] = iArr[i8];
        iArr[i8] = i9;
    }

    public final void LIZ(int i, int i2, int i3) {
        int i4 = this.LIZIZ;
        int i5 = i4 + 3;
        int[] iArr = this.LIZ;
        if (i5 >= iArr.length) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length * 2);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.LIZ = iArrCopyOf;
        }
        int[] iArr2 = this.LIZ;
        iArr2[i4] = i + i3;
        iArr2[i4 + 1] = i2 + i3;
        iArr2[i4 + 2] = i3;
        this.LIZIZ = i5;
    }

    public final void LIZIZ(int i, int i2, int i3, int i4) {
        int i5 = this.LIZIZ;
        int i6 = i5 + 4;
        int[] iArr = this.LIZ;
        if (i6 >= iArr.length) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length * 2);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.LIZ = iArrCopyOf;
        }
        int[] iArr2 = this.LIZ;
        iArr2[i5] = i;
        iArr2[i5 + 1] = i2;
        iArr2[i5 + 2] = i3;
        iArr2[i5 + 3] = i4;
        this.LIZIZ = i6;
    }
}
