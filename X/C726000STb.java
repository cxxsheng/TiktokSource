package X;

import com.ss.ugc.android.editor.base.theme.ThemeStore;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0STb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C726000STb {
    public static int LIZ;
    public static final int LIZIZ;
    public static final int LIZJ;
    public static final int LIZLLL;
    public static final int LJ;
    public static final int LJFF;
    public static final int LJI;
    public static final int LJII;

    public static float LIZIZ() {
        return LIZIZ / LIZ;
    }

    static {
        int iIntValue;
        int iLIZ;
        int iLIZ2;
        int iLIZ3 = C0SW1.LIZ(48.0f);
        LIZ = 1000;
        if (ThemeStore.LIZIZ() != null) {
            Integer numLIZIZ = ThemeStore.LIZIZ();
            Intrinsics.checkNotNull(numLIZIZ);
            iLIZ3 = numLIZIZ.intValue();
        }
        LIZIZ = iLIZ3;
        if (ThemeStore.LIZ() != null) {
            Integer numLIZ = ThemeStore.LIZ();
            Intrinsics.checkNotNull(numLIZ);
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = iLIZ3;
        }
        LIZJ = iIntValue;
        C0SW1.LIZ(20.0f);
        C0SW1.LIZ(1.0f);
        C0SW1.LIZ(26.0f);
        C0SW1.LIZ(50.0f);
        if (ThemeStore.LJ() != null) {
            Integer numLJ = ThemeStore.LJ();
            Intrinsics.checkNotNull(numLJ);
            iLIZ = numLJ.intValue();
        } else {
            iLIZ = C0SW1.LIZ(32.0f);
        }
        LIZLLL = iLIZ;
        if (ThemeStore.LIZLLL() != null) {
            Integer numLIZLLL = ThemeStore.LIZLLL();
            Intrinsics.checkNotNull(numLIZLLL);
            iLIZ2 = numLIZLLL.intValue();
        } else {
            iLIZ2 = C0SW1.LIZ(12.0f);
        }
        LJ = iLIZ2;
        C0SW1.LIZ(4.0f);
        C0SW1.LIZ(1.0f);
        LJFF = C0SW1.LIZ(5.0f);
        LJI = (int) (iLIZ3 * 1.5d);
        LJII = C0SW1.LIZJ(C0SYK.LIZ());
    }

    public static float LIZ(float f, int i) {
        if (f >= i / 2) {
            f = i - f;
        }
        float f2 = LJI;
        if (f >= f2) {
            return 1.0f;
        }
        return 1.0f + (((f2 - f) / f2) * 4);
    }
}
