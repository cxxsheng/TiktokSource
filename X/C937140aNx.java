package X;

import android.app.Application;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0aNx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C937140aNx {
    public static Context LIZ() {
        if (C937090aNs.LIZIZ() == null) {
            try {
                return (Application) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]), null, null);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.co.set.v2.t.ContextHelper", "getApplicationUsingReflection", "java/lang/Exception", ProfileManager.VERSION);
                C937090aNs.LIZ("SettingReportMonitor_MAIN", e);
                return null;
            }
        }
        return C937090aNs.LIZIZ();
    }
}
