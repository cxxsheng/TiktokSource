package X;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;

/* renamed from: X.0FI6, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FI6 {
    public static final C0FI8 LIZ(C0FI8 c0fi8, LayoutDirection layoutDirection) {
        long j;
        int i;
        int i2;
        long j2;
        float f;
        boolean z;
        boolean z2;
        long j3;
        C0FI9 c0fi9 = c0fi8.LIZ;
        int i3 = C0FI7.LJ;
        C0FID c0fidLIZJ = c0fi9.LIZ.LIZJ(AFLambdaS304S0000000_8.get$arr$(58));
        if (C0FIE.LIZLLL(c0fi9.LIZIZ)) {
            j = C0FI7.LIZ;
        } else {
            j = c0fi9.LIZIZ;
        }
        C387540F1h c387540F1h = c0fi9.LIZJ;
        if (c387540F1h == null) {
            c387540F1h = C387540F1h.h;
        }
        C0FD4 c0fd4 = c0fi9.LIZLLL;
        if (c0fd4 != null) {
            i = c0fd4.LIZ;
        } else {
            i = 0;
        }
        C0FD4 c0fd42 = new C0FD4(i);
        C0FIK c0fik = c0fi9.LJ;
        if (c0fik != null) {
            i2 = c0fik.LIZ;
        } else {
            i2 = 1;
        }
        C0FIK c0fik2 = new C0FIK(i2);
        C0FOV c0fov = c0fi9.LJFF;
        if (c0fov == null) {
            c0fov = C0FOV.a;
        }
        String str = c0fi9.LJI;
        if (str == null) {
            str = "";
        }
        if (C0FIE.LIZLLL(c0fi9.LJII)) {
            j2 = C0FI7.LIZIZ;
        } else {
            j2 = c0fi9.LJII;
        }
        C369730EUu c369730EUu = c0fi9.LJIIIIZZ;
        if (c369730EUu != null) {
            f = c369730EUu.LIZ;
        } else {
            f = 0.0f;
        }
        C369730EUu c369730EUu2 = new C369730EUu(f);
        C0FIZ c0fiz = c0fi9.LJIIIZ;
        if (c0fiz == null) {
            c0fiz = C0FIZ.LIZJ;
        }
        C0FIV current = c0fi9.LJIIJ;
        if (current == null) {
            current = C0FJ0.LIZ.getCurrent();
        }
        long j4 = c0fi9.LJIIJJI;
        if (j4 == C0FBA.LJII) {
            j4 = C0FI7.LIZJ;
        }
        C0FIX c0fix = c0fi9.LJIIL;
        if (c0fix == null) {
            c0fix = C0FIX.LIZIZ;
        }
        C0FD6 c0fd6 = c0fi9.LJIILIIL;
        if (c0fd6 == null) {
            c0fd6 = C0FD6.LIZLLL;
        }
        AbstractC390430FCk abstractC390430FCk = c0fi9.LJIILJJIL;
        if (abstractC390430FCk == null) {
            abstractC390430FCk = C390410FCi.LIZ;
        }
        int i4 = 1;
        long j5 = j;
        C0FI9 c0fi92 = new C0FI9(c0fidLIZJ, j5, c387540F1h, c0fd42, c0fik2, c0fov, str, j2, c369730EUu2, c0fiz, current, j4, c0fix, c0fd6, abstractC390430FCk);
        C0FIA c0fia = c0fi8.LIZIZ;
        int i5 = C0FIB.LIZIZ;
        int i6 = c0fia.LIZ;
        if (i6 == Integer.MIN_VALUE) {
            z = true;
        } else {
            z = false;
        }
        int i7 = 5;
        if (z) {
            i6 = 5;
        }
        int i8 = c0fia.LIZIZ;
        if (i8 == 3) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            int i9 = C390090FBc.LIZ[layoutDirection.ordinal()];
            if (i9 != 1) {
                if (i9 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                i8 = 4;
                i7 = i8;
            }
        } else if (i8 == Integer.MIN_VALUE) {
            int i10 = C390090FBc.LIZ[layoutDirection.ordinal()];
            if (i10 != 1) {
                if (i10 == 2) {
                    i7 = 2;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                i7 = 1;
            }
        } else {
            i7 = i8;
        }
        if (C0FIE.LIZLLL(c0fia.LIZJ)) {
            j3 = C0FIB.LIZ;
        } else {
            j3 = c0fia.LIZJ;
        }
        C0FIC c0fic = c0fia.LIZLLL;
        if (c0fic == null) {
            c0fic = C0FIC.LIZJ;
        }
        C391920FId c391920FId = c0fia.LJ;
        C0FD0 c0fd0 = c0fia.LJFF;
        int i11 = c0fia.LJI;
        if (i11 == 0) {
            i11 = C0FJZ.LIZ;
        }
        int i12 = c0fia.LJII;
        if (i12 != Integer.MIN_VALUE) {
            i4 = i12;
        }
        C392020FIn c392020FIn = c0fia.LJIIIIZZ;
        if (c392020FIn == null) {
            c392020FIn = C392020FIn.LIZJ;
        }
        return new C0FI8(c0fi92, new C0FIA(i6, i7, j3, c0fic, c391920FId, c0fd0, i11, i4, c392020FIn), c0fi8.LIZJ);
    }
}
