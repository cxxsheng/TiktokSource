package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.02UB, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02UB {
    public static final boolean LIZ() {
        boolean zEquals = false;
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.huawei.system.BuildEx");
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("getOsBrand", new Class[0]), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[0]);
            if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke == null) {
                return false;
            }
            ALogger.i("support_checker", "getOsBrand = " + objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
            zEquals = StringsKt__StringsJVMKt.equals("harmony", objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke.toString(), true);
            return zEquals;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro.bg.gam.aud44.aud75", "ishar1os", "java/lang/Throwable", ProfileManager.VERSION);
            return zEquals;
        }
    }
}
