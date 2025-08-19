package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;

/* renamed from: X.0VDw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C798490VDw {
    public static boolean LIZIZ;
    public static long LIZJ;
    public static long LIZLLL;
    public static boolean LJ;
    public static boolean LJFF;
    public static Integer LJII;
    public static Integer LJIIIIZZ;
    public static Integer LJIIIZ;
    public static final C798490VDw LIZ = new C798490VDw();
    public static String LJI = "";

    public static void LIZ(boolean z) {
        String str;
        if (LIZIZ) {
            C793650Uy0 c793650Uy0 = new C793650Uy0();
            c793650Uy0.LIZ(LJFF ? 1 : 0, "trust_status");
            c793650Uy0.LJFF("carrier_status", LJI);
            c793650Uy0.LIZ(LJ ? 1 : 0, "use_cache");
            c793650Uy0.LIZJ(LJII, "integrated_login_error_code");
            c793650Uy0.LIZJ(LJIIIIZZ, "share_login_error_code");
            if (z) {
                str = "success";
            } else {
                str = "failure";
            }
            c793650Uy0.LJFF("result", str);
            c793650Uy0.LIZIZ(LIZLLL - LIZJ, "wait_data_time");
            c793650Uy0.LIZJ(LJIIIZ, "account_type");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("group_login_monitor", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.monitor.AccountGroupLoginMonitor", "com.ss.android.ugc.aweme.account.monitor.AccountGroupLoginMonitor", "report", "(Z)V", "0");
        }
        LIZIZ = false;
        LIZJ = 0L;
        LIZLLL = 0L;
        LJ = false;
        LJFF = false;
        LJI = "";
        LJII = null;
        LJIIIIZZ = null;
        LJIIIZ = null;
    }
}
