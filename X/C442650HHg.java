package X;

import android.app.Application;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0HHg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C442650HHg {
    public static Application LIZ;

    public static boolean LIZIZ() {
        Application application = LIZ;
        if (application == null) {
            return false;
        }
        String packageName = application.getPackageName();
        if (TextUtils.isEmpty(packageName) || !packageName.startsWith("com.bytedance.android.ttlivesdk_")) {
            return false;
        }
        return true;
    }

    public static Application LIZ() {
        if (LIZ == null) {
            Application application = null;
            try {
                application = (Application) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]), null, null);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.uti1.GlobalContext", "getApplicationUsingReflection", "java/lang/Throwable", ProfileManager.VERSION);
            }
            LIZ = application;
        }
        return LIZ;
    }
}
