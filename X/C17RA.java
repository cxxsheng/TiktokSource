package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Pair;

/* renamed from: X.17RA, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17RA implements InterfaceC1147710fra, InterfaceC1131380fRF {
    public static Float LIZIZ;
    public static Float LIZJ;
    public static final C17RA LIZ = new C17RA();
    public static final int LIZLLL = C1621630sBy.LIZJ(298.0f);
    public static boolean LJ = true;
    public static boolean LJFF = true;

    @Override // X.InterfaceC1131380fRF
    public final void LIZ() {
        C1148660ft7.LIZ();
    }

    public static C0IRC LIZJ() {
        try {
            Pair<Integer, Float> pairLIZIZ = C17N0.LIZIZ();
            return new C0IRC(pairLIZIZ.getFirst().intValue(), pairLIZIZ.getSecond().floatValue());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.gol16.con.ut.GoldBoxPositionCtlNew", "glaspos", "java/lang/Throwable", ProfileManager.VERSION);
            return new C0IRC(0, -1.0f);
        }
    }

    @Override // X.InterfaceC1147710fra
    public final void LIZIZ(float f, float f2, int i, int i2) {
        int i3;
        float fLIZIZ;
        Object objValueOf;
        float fLIZIZ2;
        if (f > i / 2) {
            i3 = 2;
        } else {
            i3 = 1;
        }
        Float f3 = LIZJ;
        if (f3 != null) {
            fLIZIZ = f3.floatValue() - (C1621630sBy.LIZIZ(90.0f) + f2);
        } else {
            fLIZIZ = C1621630sBy.LIZIZ(90.0f);
        }
        C17N0.LJ(new Pair(Integer.valueOf(i3), Float.valueOf(fLIZIZ)));
        if (LJFF) {
            objValueOf = Float.valueOf((i - f) - i2);
        } else {
            objValueOf = Integer.valueOf(C1621630sBy.LIZJ(5.0f));
        }
        Float f4 = LIZJ;
        if (f4 != null) {
            fLIZIZ2 = f4.floatValue() - (C1621630sBy.LIZIZ(90.0f) + f2);
        } else {
            fLIZIZ2 = C1621630sBy.LIZIZ(90.0f);
        }
        C17N0.LJ(new Pair(Integer.valueOf(i3), Float.valueOf(fLIZIZ2)));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updatePos cur point x: ");
        sb.append(f);
        sb.append(",cur point y: ");
        sb.append(f2);
        sb.append(", marginR : ");
        sb.append(objValueOf);
        sb.append(", marginB: ");
        sb.append(fLIZIZ2);
        ALogger.d("GoldBoxPositionCtlNew", StringBuilderCache.release(sb));
    }
}
