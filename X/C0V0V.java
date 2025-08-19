package X;

import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;

/* renamed from: X.0V0V, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V0V {
    public static boolean LIZ;
    public static long LIZIZ;
    public static boolean LIZJ;
    public static long LIZLLL;
    public static String LJ;
    public static long LJFF;
    public static long LJI;
    public static boolean LJII;
    public static String LJIIIIZZ;
    public static String LJIIIZ;
    public static long LJIIJ;
    public static long LJIIJJI;
    public static String LJIIL;
    public static String LJIILIIL;
    public static long LJIILJJIL;

    public static void LIZIZ() {
        LIZ = false;
        LIZIZ = 0L;
        LIZJ = false;
        LIZLLL = 0L;
        LJ = null;
        LJFF = 0L;
        LJI = 0L;
        LJII = false;
        LJIIIIZZ = null;
        LJIIIZ = null;
        LJIIJ = 0L;
        LJIIJJI = 0L;
        LJIIL = null;
        LJIILIIL = null;
        LJIILJJIL = 0L;
    }

    public static void LIZ() {
        if (LIZ) {
            C793650Uy0 c793650Uy0 = new C793650Uy0();
            c793650Uy0.LIZIZ(System.currentTimeMillis() - LIZIZ, "duration");
            long j = LIZLLL;
            if (j > 0) {
                c793650Uy0.LIZIZ(j - LIZIZ, "get_phone_time");
                c793650Uy0.LIZJ(Boolean.valueOf(LIZJ), "is_phone_cache");
                String str = LJ;
                if (str != null && str.length() != 0) {
                    c793650Uy0.LIZLLL("get_phone_error_code", LJ);
                }
            }
            long j2 = LJFF;
            if (j2 > 0) {
                long j3 = LJI;
                if (j3 > 0) {
                    c793650Uy0.LIZIZ(j3 - j2, "validate_get_token_time");
                    String str2 = LJIIL;
                    if (str2 != null && str2.length() != 0) {
                        c793650Uy0.LIZLLL("validate_token_error_code", LJIIIIZZ);
                        c793650Uy0.LIZLLL("validate_token_error_msg", LJIIIZ);
                    }
                    c793650Uy0.LIZJ(Boolean.valueOf(LJII), "is_validate_token_cache");
                }
            }
            long j4 = LJIIJ;
            if (j4 > 0) {
                long j5 = LJIIJJI;
                if (j5 > 0) {
                    c793650Uy0.LIZIZ(j5 - j4, "validate_login_time");
                    String str3 = LJIIL;
                    if (str3 != null && str3.length() != 0) {
                        c793650Uy0.LIZLLL("validate_error_code", LJIIL);
                        c793650Uy0.LIZLLL("validate_error_msg", LJIILIIL);
                    }
                }
            }
            c793650Uy0.LIZIZ(System.currentTimeMillis() - LJIILJJIL, "send_code_time");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("login_send_code_monitor", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.phone.smslogin.smsmonitor.AccountLoginSmsSendCodeMonitor", "com.ss.android.ugc.aweme.account.business.phone.smslogin.smsmonitor.AccountLoginSmsSendCodeMonitor", "report", "()V", "0");
            AccountLog.LIZJ("login_send_code_monitor", c793650Uy0.LIZ.toString());
        }
        LIZIZ();
    }
}
