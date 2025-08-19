package X;

import android.app.Application;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.tecommonenvinitializer.MultiMediaEnv;
import java.lang.reflect.Field;

/* renamed from: X.0vxc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1766490vxc {
    public static C1766480vxb LIZIZ() {
        return MultiMediaEnv.LIZLLL.getValue();
    }

    public static Context LIZ() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread");
            Field declaredField = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("mInitialApplication");
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("currentActivityThread", new Class[0]), null, new Object[0]);
            declaredField.setAccessible(true);
            Object obj = declaredField.get(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
            if (obj != null) {
                return ((Application) obj).getApplicationContext();
            }
            throw new NullPointerException("null cannot be cast to non-null type android.app.Application");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.tecommonenvinitializer.MultiMediaEnv$Companion", "getApplicationContext", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }
}
