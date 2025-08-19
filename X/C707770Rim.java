package X;

import android.app.Activity;
import android.app.ActivityOptions;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;

/* renamed from: X.0Rim, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C707770Rim {
    public static void LIZ(Activity activity) {
        try {
            Method declaredMethod = Activity.class.getDeclaredMethod("convertFromTranslucent", new Class[0]);
            declaredMethod.setAccessible(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, activity, new Object[0]);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.de.ut.act20", "con1acftra10", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void LIZIZ(Activity activity) {
        try {
            Method declaredMethod = Activity.class.getDeclaredMethod("getActivityOptions", new Class[0]);
            declaredMethod.setAccessible(true);
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, activity, new Object[0]);
            Class<?> cls = null;
            for (Class<?> cls2 : Activity.class.getDeclaredClasses()) {
                if (cls2.getSimpleName().contains("TranslucentConversionListener")) {
                    cls = cls2;
                }
            }
            Method declaredMethod2 = Activity.class.getDeclaredMethod("convertToTranslucent", cls, ActivityOptions.class);
            declaredMethod2.setAccessible(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod2, activity, new Object[]{null, objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke});
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.de.ut.act20", "con1acttra10afl", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
