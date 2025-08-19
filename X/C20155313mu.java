package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.watson.assist.utils.DebugLog;

/* renamed from: X.13mu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20155313mu {
    public static int LIZ = -2;
    public static int LIZIZ = -1;
    public static int LIZJ = -1;
    public static long LIZLLL = -1;
    public static long LJ = -1;
    public static long LJFF = -1;
    public static long LJI = -1;
    public static int LJII = -1;
    public static int LJIIIIZZ = -1;
    public static int LJIIIZ = -1;

    public static int LIZ() {
        if (LJIIIZ == -1) {
            LJIIIZ = ABManager.getInstance().getIntValue(true, "dyframe_close_player_rate", 31744, 0);
        }
        return LJIIIZ;
    }

    public static int LIZIZ() {
        if (LIZ == -2) {
            LIZ = -1;
        }
        if (LIZ != -1) {
            DebugLog.LIZLLL("POWER_DynamicFrameRate", "DyframeRateAB use debug config:" + LIZ);
            return LIZ;
        }
        if (LIZIZ == -1) {
            LIZIZ = ABManager.getInstance().getIntValue(true, "dyframe_config_hit", 31744, 0);
        }
        int i = LIZIZ;
        if (i == 1) {
            return 1;
        }
        if (i == 2) {
            return 5;
        }
        if (i != 0) {
            return 0;
        }
        if (LIZJ == -1) {
            LIZJ = ABManager.getInstance().getIntValue(true, "dyframe_config", 31744, 0);
        }
        return LIZJ;
    }
}
