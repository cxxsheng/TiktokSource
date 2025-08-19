package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.134e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C199925134e {
    public static double LIZ;
    public static double LIZIZ;
    public static long LIZJ;
    public static C199976136d LIZLLL;

    public static double LIZ() {
        LIZJ();
        return LIZIZ;
    }

    public static double LIZIZ() {
        LIZJ();
        return LIZ;
    }

    public static void LIZJ() {
        double dLJI;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - LIZJ > ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            if (LIZLLL == null) {
                LIZLLL = C199978136f.LIZJ(AppContextManager.INSTANCE.getApplicationContext()).LIZ(new InterfaceC199983136k() { // from class: X.136Z
                    @Override // X.InterfaceC199983136k
                    public final void LIZ(C199979136g c199979136g) {
                    }

                    @Override // X.InterfaceC199983136k
                    public final C199975136c getConfig() {
                        C136X c136x = new C136X(10000, false);
                        c136x.LIZJ = true;
                        c136x.LIZLLL = true;
                        C199975136c c199975136cLIZ = c136x.LIZ();
                        Intrinsics.checkNotNullExpressionValue(c199975136cLIZ, "build(...)");
                        return c199975136cLIZ;
                    }
                });
            }
            C199976136d c199976136d = LIZLLL;
            double dLJII = 0.0d;
            if (c199976136d != null) {
                dLJI = c199976136d.LJI();
            } else {
                dLJI = 0.0d;
            }
            LIZ = dLJI;
            C199976136d c199976136d2 = LIZLLL;
            if (c199976136d2 != null) {
                dLJII = c199976136d2.LJII();
            }
            LIZIZ = dLJII;
            LIZJ = jCurrentTimeMillis;
        }
    }
}
