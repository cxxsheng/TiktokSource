package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@ABKey("retrofit_frequently_method_opt_ab")
/* renamed from: X.01ER, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01ER {
    public static final boolean LIZ;

    @JvmStatic
    public static final void LIZ() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("retrofit_frequently_method_opt_repo", 1).storeBoolean("config", ABManager.getInstance().getBooleanValue(true, "retrofit_frequently_method_opt_ab", 31744, false));
    }

    static {
        boolean z = false;
        try {
            z = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("retrofit_frequently_method_opt_repo", 1).getBoolean("config", false);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.RetrofitFrequentlyMethodOptAB", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
        }
        LIZ = z;
    }
}
