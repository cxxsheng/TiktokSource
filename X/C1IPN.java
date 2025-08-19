package X;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IPN, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IPN {
    public int[] LIZ = new int[10];
    public int LIZIZ;

    public final int LIZ() {
        int[] iArr = this.LIZ;
        int i = this.LIZIZ - 1;
        this.LIZIZ = i;
        return iArr[i];
    }

    public final void LIZIZ(int i) {
        int i2 = this.LIZIZ;
        int[] iArr = this.LIZ;
        if (i2 >= iArr.length) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length * 2);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.LIZ = iArrCopyOf;
        }
        int[] iArr2 = this.LIZ;
        int i3 = this.LIZIZ;
        this.LIZIZ = i3 + 1;
        iArr2[i3] = i;
    }
}
