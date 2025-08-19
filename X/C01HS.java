package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

/* renamed from: X.01HS, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01HS {
    public static final C01HT LIZ = new C01HT(0, 0);
    public static final C01HT LIZIZ;

    static {
        C01HT c01ht;
        try {
            Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("sec_sdk_opt_keva", 1);
            c01ht = new C01HT(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getLong("config", 0L), kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getLong("delay", 0L));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.SecSdkOpt", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            c01ht = LIZ;
        }
        LIZIZ = c01ht;
    }

    @JvmStatic
    public static final void LIZ() {
        long longValue = ABManager.getInstance().getLongValue(true, "sec_sdk_opt_ab", 31744, 0L);
        long longValue2 = ABManager.getInstance().getLongValue(true, "sec_sdk_opt_delay_ab", 31744, 0L);
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("sec_sdk_opt_keva", 1);
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeLong("config", longValue);
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeLong("delay", longValue2);
    }
}
