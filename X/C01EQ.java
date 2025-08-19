package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@ABKey("ttnet_json_opt_ab")
/* renamed from: X.01EQ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01EQ {
    public static final int LIZ;

    static {
        int i = 0;
        try {
            i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ttnet_json_opt", 1).getInt("config", 0);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.ttn13", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
        }
        LIZ = i;
    }

    @JvmStatic
    public static final void LIZ() {
        int intValue = 0;
        try {
            intValue = ABManager.getInstance().getIntValue(true, "ttnet_json_opt_ab", 31744, 0);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.ttn13", "u", "java/lang/Throwable", ProfileManager.VERSION);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ttnet_json_opt", 1).storeInt("config", intValue);
    }
}
