package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;

/* renamed from: X.0jtg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1302770jtg {
    public static synchronized C1301700jrx LIZ() {
        C1301700jrx c1301700jrx;
        try {
            c1301700jrx = (C1301700jrx) new Gson().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("safe_mode_v2_status", 1).getString("protected_activity_result", ""), C1301700jrx.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.sa.saf24", "fj", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            c1301700jrx = null;
        }
        return c1301700jrx;
    }

    public static synchronized void LIZIZ(long j) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("safe_mode_v2_status", 1).storeLong("boot_protected_time_stamp", j);
    }

    public static synchronized void LIZJ(C1301700jrx c1301700jrx) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("safe_mode_v2_status", 1).storeString("protected_activity_result", GsonProtectorUtils.toJson(new Gson(), c1301700jrx, C1301700jrx.class));
    }
}
