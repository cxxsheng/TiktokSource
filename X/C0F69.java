package X;

import androidx.compose.foundation.layout.LayoutOrientation;

/* renamed from: X.0F69, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F69 {
    public static long LIZ(long j, LayoutOrientation layoutOrientation) {
        int iLJIIIIZZ;
        int iLJI;
        int iLJIIIZ;
        int iLJII;
        LayoutOrientation layoutOrientation2 = LayoutOrientation.Horizontal;
        if (layoutOrientation == layoutOrientation2) {
            iLJIIIIZZ = C0F43.LJIIIZ(j);
        } else {
            iLJIIIIZZ = C0F43.LJIIIIZZ(j);
        }
        if (layoutOrientation == layoutOrientation2) {
            iLJI = C0F43.LJII(j);
        } else {
            iLJI = C0F43.LJI(j);
        }
        if (layoutOrientation == layoutOrientation2) {
            iLJIIIZ = C0F43.LJIIIIZZ(j);
        } else {
            iLJIIIZ = C0F43.LJIIIZ(j);
        }
        if (layoutOrientation == layoutOrientation2) {
            iLJII = C0F43.LJI(j);
        } else {
            iLJII = C0F43.LJII(j);
        }
        return C0F42.LIZ(iLJIIIIZZ, iLJI, iLJIIIZ, iLJII);
    }

    public static final long LIZJ(long j, LayoutOrientation layoutOrientation) {
        if (layoutOrientation == LayoutOrientation.Horizontal) {
            return C0F42.LIZ(C0F43.LJIIIZ(j), C0F43.LJII(j), C0F43.LJIIIIZZ(j), C0F43.LJI(j));
        }
        return C0F42.LIZ(C0F43.LJIIIIZZ(j), C0F43.LJI(j), C0F43.LJIIIZ(j), C0F43.LJII(j));
    }

    public static long LIZIZ(long j, int i, int i2, int i3) {
        int iLJIIIIZZ;
        if ((i3 & 1) != 0) {
            i = C0F43.LJIIIZ(j);
        }
        if ((i3 & 2) != 0) {
            i2 = C0F43.LJII(j);
        }
        int iLJI = 0;
        if ((i3 & 4) != 0) {
            iLJIIIIZZ = C0F43.LJIIIIZZ(j);
        } else {
            iLJIIIIZZ = 0;
        }
        if ((i3 & 8) != 0) {
            iLJI = C0F43.LJI(j);
        }
        return C0F42.LIZ(i, i2, iLJIIIIZZ, iLJI);
    }
}
