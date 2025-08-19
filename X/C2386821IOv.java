package X;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IOv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2386821IOv {
    public static final int LIZIZ(int i) {
        switch (i) {
            case 0:
                return 0;
            case 1:
            case 2:
            case 4:
                return 1;
            case 3:
            case 5:
            case 6:
                return 2;
            default:
                return 3;
        }
    }

    public static final int LIZJ(int i, int[] iArr) {
        return iArr[(i * 5) + 3];
    }

    public static final boolean LIZ(int i, int[] iArr) {
        if ((iArr[(i * 5) + 1] & 67108864) != 0) {
            return true;
        }
        return false;
    }

    public static final boolean LIZLLL(int i, int[] iArr) {
        if ((iArr[(i * 5) + 1] & 1073741824) != 0) {
            return true;
        }
        return false;
    }

    public static final int LJFF(int i, int[] iArr) {
        return iArr[(i * 5) + 1] & 67108863;
    }

    public static final int LJII(int i, int[] iArr) {
        int i2 = i * 5;
        return iArr[i2 + 4] + LIZIZ(iArr[i2 + 1] >> 28);
    }

    public static final int LJ(ArrayList<C1GOJ> arrayList, int i, int i2) {
        int iLJI = LJI(arrayList, i, i2);
        if (iLJI < 0) {
            return -(iLJI + 1);
        }
        return iLJI;
    }

    public static final void LJIIIIZZ(int i, int i2, int[] iArr) {
        boolean z;
        if (i2 >= 0) {
            z = true;
        } else {
            z = false;
        }
        C2386691IOi.LJII(z);
        iArr[(i * 5) + 3] = i2;
    }

    public static final void LJIIIZ(int i, int i2, int[] iArr) {
        boolean z;
        if (i2 >= 0 && i2 < 67108863) {
            z = true;
        } else {
            z = false;
        }
        C2386691IOi.LJII(z);
        int i3 = (i * 5) + 1;
        iArr[i3] = i2 | (iArr[i3] & (-67108864));
    }

    public static final int LJI(ArrayList<C1GOJ> arrayList, int i, int i2) {
        int size = arrayList.size() - 1;
        int i3 = 0;
        while (i3 <= size) {
            int i4 = (i3 + size) >>> 1;
            int i5 = arrayList.get(i4).LIZ;
            if (i5 < 0) {
                i5 += i2;
            }
            int iCompare = Intrinsics.compare(i5, i);
            if (iCompare < 0) {
                i3 = i4 + 1;
            } else if (iCompare > 0) {
                size = i4 - 1;
            } else {
                return i4;
            }
        }
        return -(i3 + 1);
    }
}
