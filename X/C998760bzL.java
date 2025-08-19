package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.basic.monitor.NearbyBaseMonitorType;
import com.ss.android.ugc.aweme.basic.monitor.NearbyMonitorParameterType;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bzL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C998760bzL {
    public static C998770bzM LIZ;
    public static C998770bzM LIZIZ;
    public static long LIZJ;
    public static final Keva LIZLLL;
    public static int LJ;
    public static boolean LJFF;

    public static int LIZ() {
        C998770bzM c998770bzMLIZJ = LIZJ();
        if (c998770bzMLIZJ != null) {
            return c998770bzMLIZJ.LJ();
        }
        return 0;
    }

    public static long LIZIZ() {
        C998770bzM c998770bzMLIZJ = LIZJ();
        if (c998770bzMLIZJ != null) {
            return c998770bzMLIZJ.LIZIZ() - System.currentTimeMillis();
        }
        return 0L;
    }

    public static C998770bzM LIZJ() {
        C998770bzM c998770bzM = LIZIZ;
        if (c998770bzM != null && c998770bzM.LIZ() == 1 && c998770bzM.LIZIZ() >= System.currentTimeMillis()) {
            return c998770bzM;
        }
        C998770bzM c998770bzM2 = LIZ;
        if (c998770bzM2 != null && c998770bzM2.LIZ() == 1 && c998770bzM2.LIZIZ() >= System.currentTimeMillis()) {
            return c998770bzM2;
        }
        return null;
    }

    static {
        LIZJ = 1800000L;
        Keva repo = Keva.getRepo("keva_life_service_offline_state_cache_repo");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        LIZLLL = repo;
        String string = repo.getString("life_service_offline_mall_msg_cache", "");
        if (StringUtilsKt.isNonNullOrEmpty(string)) {
            try {
                C998770bzM c998770bzM = (C998770bzM) GsonUtil.fromJson(string, C998770bzM.class);
                LIZ = c998770bzM;
                if (c998770bzM != null) {
                    c998770bzM.LJI(false);
                }
                C998770bzM c998770bzM2 = LIZ;
                if (c998770bzM2 != null) {
                    c998770bzM2.LJFF();
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.not1.off.lif17", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        String string2 = LIZLLL.getString("life_service_offline_shop_msg_cache", "");
        if (StringUtilsKt.isNonNullOrEmpty(string2)) {
            try {
                C998770bzM c998770bzM3 = (C998770bzM) GsonUtil.fromJson(string2, C998770bzM.class);
                LIZIZ = c998770bzM3;
                if (c998770bzM3 != null) {
                    c998770bzM3.LJI(false);
                }
                C998770bzM c998770bzM4 = LIZIZ;
                if (c998770bzM4 != null) {
                    c998770bzM4.LJFF();
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.not1.off.lif17", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
            }
        }
        LIZJ = LIZLLL.getLong("life_service_offline_shop_msg_valid_expire_time", 1800000L);
    }

    public static void LJFF(String str) {
        C998770bzM c998770bzM = LIZ;
        if (c998770bzM != null) {
            c998770bzM.LJII(str);
        }
    }

    public static void LIZLLL(C998770bzM state) {
        Intrinsics.checkNotNullParameter(state, "state");
        LIZIZ = state;
        try {
            LIZLLL.storeString("life_service_offline_shop_msg_cache", GsonUtil.toJson(state));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.not1.off.lif17", "hsho1ms", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LJ(int i, String str) {
        C998770bzM c998770bzMLIZJ = LIZJ();
        if (c998770bzMLIZJ == null || c998770bzMLIZJ.LJ() == 0 || LJFF) {
            return;
        }
        C978470bSc c978470bSc = new C978470bSc("poi_offline_client_not_refresh_diamond_monitor", NearbyBaseMonitorType.REPORT_TEA);
        c978470bSc.LIZIZ("offline_state", String.valueOf(c998770bzMLIZJ.LJ()), NearbyMonitorParameterType.METRIC);
        c978470bSc.LIZIZ("offline_scene", String.valueOf(i), NearbyMonitorParameterType.METRIC);
        if (str != null) {
            c978470bSc.LIZIZ("error_msg", str, NearbyMonitorParameterType.METRIC);
        }
        c978470bSc.LJ();
    }
}
