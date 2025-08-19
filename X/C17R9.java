package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.text.SimpleDateFormat;
import java.util.Date;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17R9, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17R9 implements InterfaceC1131360fRD, InterfaceC1131380fRF {
    public static Float LIZIZ;
    public static Float LIZJ;
    public static final C17R9 LIZ = new C17R9();
    public static final int LIZLLL = C1621630sBy.LIZJ(298.0f);
    public static boolean LJ = true;
    public static boolean LJFF = true;

    @Override // X.InterfaceC1131380fRF
    public final void LIZ() {
        C1148660ft7.LIZ();
    }

    public static int LIZLLL() {
        String str = new SimpleDateFormat("yyyy-MM-dd").format(new Date(System.currentTimeMillis()));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str.hashCode();
    }

    public static C960020ayr LIZJ() {
        try {
            Pair<Float, Float> pairLIZ = C17N0.LIZ();
            return new C960020ayr(pairLIZ.getFirst().floatValue(), pairLIZ.getSecond().floatValue());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.gol16.con.ut.gol17", "glaspos", "java/lang/Throwable", ProfileManager.VERSION);
            return new C960020ayr(-1.0f, -1.0f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJ(float f, float f2) {
        C17N0.LIZLLL(new Pair(Float.valueOf(f), Float.valueOf(f2)));
        C17N0.LIZJ(new Pair(Integer.valueOf(LIZLLL()), Boolean.valueOf(((Boolean) ((Pair) C17N0.LIZLLL.getValue(null, C17N0.LIZ[2])).getSecond()).booleanValue())));
    }

    @Override // X.InterfaceC1131360fRD
    public final void LIZIZ(float f, float f2) {
        float fLIZIZ;
        float fLIZIZ2;
        float f3;
        float fLIZIZ3;
        Float f4 = LIZIZ;
        if (f4 != null) {
            fLIZIZ = f4.floatValue() - (C1621630sBy.LIZIZ(80.0f) + f);
        } else {
            fLIZIZ = C1621630sBy.LIZIZ(80.0f);
        }
        Float f5 = LIZJ;
        if (f5 != null) {
            fLIZIZ2 = f5.floatValue() - (C1621630sBy.LIZIZ(90.0f) + f2);
        } else {
            fLIZIZ2 = C1621630sBy.LIZIZ(90.0f);
        }
        C17N0.LIZLLL(new Pair(Float.valueOf(fLIZIZ), Float.valueOf(fLIZIZ2)));
        if (LJFF) {
            f3 = 4.0f;
        } else {
            f3 = 5.0f;
        }
        int iLIZJ = C1621630sBy.LIZJ(f3);
        Float f6 = LIZJ;
        if (f6 != null) {
            fLIZIZ3 = f6.floatValue() - (C1621630sBy.LIZIZ(90.0f) + f2);
        } else {
            fLIZIZ3 = C1621630sBy.LIZIZ(90.0f);
        }
        LJ(iLIZJ, fLIZIZ3);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updatePos cur point x: ");
        sb.append(f);
        sb.append(",cur point y: ");
        sb.append(f2);
        sb.append(", marginR : ");
        sb.append(iLIZJ);
        sb.append(", marginB: ");
        sb.append(fLIZIZ3);
        ALogger.d("GoldBoxPositionCtl", StringBuilderCache.release(sb));
    }
}
