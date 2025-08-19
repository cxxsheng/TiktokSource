package X;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS421S0000000_8;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0F3B, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F3B {
    public static final C0F3J LIZ = new InterfaceC387450F0y() { // from class: X.0F3J
        @Override // X.InterfaceC387450F0y, X.InterfaceC387460F0z
        public final float LIZ() {
            return 0;
        }

        public final String toString() {
            return "Arrangement#Start";
        }

        @Override // X.InterfaceC387450F0y
        public final void LIZJ(InterfaceC371120Ea3 interfaceC371120Ea3, int i, int[] iArr, LayoutDirection layoutDirection, int[] iArr2) {
            if (layoutDirection == LayoutDirection.Ltr) {
                C0F3B.LIZIZ(false, iArr, iArr2);
            } else {
                C0F3B.LIZJ(i, iArr, iArr2, true);
            }
        }
    };
    public static final C0F3F LIZIZ = new InterfaceC387450F0y() { // from class: X.0F3F
        @Override // X.InterfaceC387450F0y, X.InterfaceC387460F0z
        public final float LIZ() {
            return 0;
        }

        public final String toString() {
            return "Arrangement#End";
        }

        @Override // X.InterfaceC387450F0y
        public final void LIZJ(InterfaceC371120Ea3 interfaceC371120Ea3, int i, int[] iArr, LayoutDirection layoutDirection, int[] iArr2) {
            if (layoutDirection == LayoutDirection.Ltr) {
                C0F3B.LIZJ(i, iArr, iArr2, false);
            } else {
                C0F3B.LIZIZ(true, iArr, iArr2);
            }
        }
    };
    public static final C0F3L LIZJ = new InterfaceC387460F0z() { // from class: X.0F3L
        @Override // X.InterfaceC387460F0z
        public final float LIZ() {
            return 0;
        }

        public final String toString() {
            return "Arrangement#Top";
        }

        @Override // X.InterfaceC387460F0z
        public final void LIZIZ(InterfaceC371120Ea3 interfaceC371120Ea3, int i, int[] iArr, int[] iArr2) {
            C0F3B.LIZIZ(false, iArr, iArr2);
        }
    };
    public static final C0F3K LIZLLL = new InterfaceC387460F0z() { // from class: X.0F3K
        @Override // X.InterfaceC387460F0z
        public final float LIZ() {
            return 0;
        }

        public final String toString() {
            return "Arrangement#Bottom";
        }

        @Override // X.InterfaceC387460F0z
        public final void LIZIZ(InterfaceC371120Ea3 interfaceC371120Ea3, int i, int[] iArr, int[] iArr2) {
            C0F3B.LIZJ(i, iArr, iArr2, false);
        }
    };
    public static final C0F3E LJ = new C0F3E();
    public static final C0F3H LJFF;

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0F3J] */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0F3F] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0F3L] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0F3K] */
    static {
        new C0F3I();
        LJFF = new C0F3H();
        new C0F3G();
    }

    public static C0F0H LJI(float f) {
        return new C0F0H(f, AFLambdaS421S0000000_8.get$arr$(2));
    }

    public static void LIZIZ(boolean z, int[] iArr, int[] iArr2) {
        int i = 0;
        if (!z) {
            int length = iArr.length;
            int i2 = 0;
            int i3 = 0;
            while (i < length) {
                int i4 = iArr[i];
                iArr2[i2] = i3;
                i3 += i4;
                i++;
                i2++;
            }
            return;
        }
        for (int length2 = iArr.length - 1; -1 < length2; length2--) {
            int i5 = iArr[length2];
            iArr2[length2] = i;
            i += i5;
        }
    }

    public static void LIZ(int i, int[] iArr, int[] iArr2, boolean z) {
        int i2 = 0;
        int i3 = 0;
        for (int i4 : iArr) {
            i3 += i4;
        }
        float f = (i - i3) / 2;
        if (!z) {
            int length = iArr.length;
            int i5 = 0;
            while (i2 < length) {
                int i6 = iArr[i2];
                iArr2[i5] = MathKt__MathJVMKt.roundToInt(f);
                f += i6;
                i2++;
                i5++;
            }
            return;
        }
        for (int length2 = iArr.length - 1; -1 < length2; length2--) {
            int i7 = iArr[length2];
            iArr2[length2] = MathKt__MathJVMKt.roundToInt(f);
            f += i7;
        }
    }

    public static void LIZJ(int i, int[] iArr, int[] iArr2, boolean z) {
        int i2 = 0;
        int i3 = 0;
        for (int i4 : iArr) {
            i3 += i4;
        }
        int i5 = i - i3;
        if (!z) {
            int length = iArr.length;
            int i6 = 0;
            while (i2 < length) {
                int i7 = iArr[i2];
                iArr2[i6] = i5;
                i5 += i7;
                i2++;
                i6++;
            }
            return;
        }
        for (int length2 = iArr.length - 1; -1 < length2; length2--) {
            int i8 = iArr[length2];
            iArr2[length2] = i5;
            i5 += i8;
        }
    }

    public static void LIZLLL(int i, int[] iArr, int[] iArr2, boolean z) {
        float length;
        int i2 = 0;
        int i3 = 0;
        for (int i4 : iArr) {
            i3 += i4;
        }
        if (iArr.length == 0) {
            length = 0.0f;
        } else {
            length = (i - i3) / iArr.length;
        }
        float f = length / 2;
        if (!z) {
            int length2 = iArr.length;
            int i5 = 0;
            while (i2 < length2) {
                int i6 = iArr[i2];
                iArr2[i5] = MathKt__MathJVMKt.roundToInt(f);
                f += i6 + length;
                i2++;
                i5++;
            }
            return;
        }
        for (int length3 = iArr.length - 1; -1 < length3; length3--) {
            int i7 = iArr[length3];
            iArr2[length3] = MathKt__MathJVMKt.roundToInt(f);
            f += i7 + length;
        }
    }

    public static void LJ(int i, int[] iArr, int[] iArr2, boolean z) {
        float f;
        int i2 = 0;
        if (iArr.length == 0) {
            return;
        }
        int i3 = 0;
        for (int i4 : iArr) {
            i3 += i4;
        }
        float fMax = (i - i3) / Math.max(ArraysKt___ArraysKt.getLastIndex(iArr), 1);
        if (z && iArr.length == 1) {
            f = fMax;
        } else {
            f = 0.0f;
            if (!z) {
                int length = iArr.length;
                int i5 = 0;
                while (i2 < length) {
                    int i6 = iArr[i2];
                    iArr2[i5] = MathKt__MathJVMKt.roundToInt(f);
                    f += i6 + fMax;
                    i2++;
                    i5++;
                }
                return;
            }
        }
        for (int length2 = iArr.length - 1; -1 < length2; length2--) {
            int i7 = iArr[length2];
            iArr2[length2] = MathKt__MathJVMKt.roundToInt(f);
            f += i7 + fMax;
        }
    }

    public static void LJFF(int i, int[] iArr, int[] iArr2, boolean z) {
        int i2 = 0;
        int i3 = 0;
        for (int i4 : iArr) {
            i3 += i4;
        }
        float length = (i - i3) / (iArr.length + 1);
        if (!z) {
            int length2 = iArr.length;
            float f = length;
            int i5 = 0;
            while (i2 < length2) {
                int i6 = iArr[i2];
                iArr2[i5] = MathKt__MathJVMKt.roundToInt(f);
                f += i6 + length;
                i2++;
                i5++;
            }
            return;
        }
        float f2 = length;
        for (int length3 = iArr.length - 1; -1 < length3; length3--) {
            int i7 = iArr[length3];
            iArr2[length3] = MathKt__MathJVMKt.roundToInt(f2);
            f2 += i7 + length;
        }
    }
}
