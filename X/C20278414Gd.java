package X;

import com.ss.android.ugc.aweme.pile.OcrInfoCheckFix;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Gd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20278414Gd {
    public static boolean LIZ(C20278514Ge c20278514Ge) {
        int i;
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(c20278514Ge, "<this>");
        int i4 = c20278514Ge.LIZJ;
        if (i4 != 0 && (i = c20278514Ge.LIZLLL) != 0 && (i2 = c20278514Ge.LJ) != 0 && (i3 = c20278514Ge.LJFF) != 0) {
            if (c20278514Ge.LIZ > 0 && c20278514Ge.LIZIZ > 0 && i4 >= 0 && i >= 0 && i2 >= 0 && i3 >= 0) {
                return true;
            }
            return false;
        }
        if (((Boolean) OcrInfoCheckFix.LIZ.getValue()).booleanValue()) {
            if (c20278514Ge.LIZ > 0 && c20278514Ge.LIZIZ > 0 && c20278514Ge.LIZJ >= 0 && c20278514Ge.LIZLLL >= 0 && c20278514Ge.LJ >= 0 && c20278514Ge.LJFF >= 0) {
                return true;
            }
            return false;
        }
        if (c20278514Ge.LIZ > 0 && c20278514Ge.LIZIZ > 0 && c20278514Ge.LIZJ > 0 && c20278514Ge.LIZLLL > 0 && c20278514Ge.LJ > 0 && c20278514Ge.LJFF > 0) {
            return true;
        }
        return false;
    }
}
