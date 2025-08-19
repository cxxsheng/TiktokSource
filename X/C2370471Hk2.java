package X;

import com.bytedance.android.livesdk.performance.degrade.LiveDegradeConfigHelper;
import com.bytedance.android.livesdkapi.model.PlayerOptimizeConfig;

/* renamed from: X.1Hk2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2370471Hk2 {
    public static boolean LIZ;
    public static int LIZIZ;
    public static PlayerOptimizeConfig LIZJ;
    public static Boolean LIZLLL;
    public static final boolean LJ;
    public static final boolean LJFF;
    public static final boolean LJI;
    public static final boolean LJII;

    static {
        boolean z;
        boolean z2;
        boolean z3 = LiveDegradeConfigHelper.LIZIZ;
        boolean z4 = true;
        if (z3 && LiveDegradeConfigHelper.LIZ().LJII && LiveDegradeConfigHelper.LIZ().LJIIZILJ) {
            z = true;
        } else {
            z = false;
        }
        LJ = z;
        if (z3 && LiveDegradeConfigHelper.LIZ().LJII && LiveDegradeConfigHelper.LIZ().LJIJ) {
            z2 = true;
        } else {
            z2 = false;
        }
        LJFF = z2;
        if (!z3 || !LiveDegradeConfigHelper.LIZ().LJII || !LiveDegradeConfigHelper.LIZ().LJIJI) {
            z4 = false;
        }
        LJI = z4;
        LJII = LiveDegradeConfigHelper.LIZ().LJIJJ;
    }
}
