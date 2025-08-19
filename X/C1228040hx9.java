package X;

import android.app.Activity;
import android.app.ActivityOptions;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* renamed from: X.0hx9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1228040hx9 {
    public static Method LIZ;
    public static boolean LIZIZ;
    public static Class<?> LIZJ;
    public static Method LIZLLL;

    public static void LIZ(Activity activity, final C1228020hx7 c1228020hx7) {
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
        try {
            if (!LIZIZ && LIZ == null) {
                try {
                    Method declaredMethod = Activity.class.getDeclaredMethod("getActivityOptions", new Class[0]);
                    LIZ = declaredMethod;
                    declaredMethod.setAccessible(true);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.swi.HpTranslucentUtils", "con1acttra10afl", "java/lang/Throwable", ProfileManager.VERSION);
                    LIZIZ = true;
                }
            }
            Method method = LIZ;
            if (method != null) {
                objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, activity, new Object[0]);
            } else {
                objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = null;
            }
            if (LIZJ == null) {
                for (Class<?> cls : Activity.class.getDeclaredClasses()) {
                    if (cls.getSimpleName().contains("TranslucentConversionListener") && !cls.getSimpleName().contains("SemTranslucentConversionListener")) {
                        LIZJ = cls;
                    }
                }
            }
            Object objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(Activity.class.getClassLoader(), new Class[]{LIZJ}, new InvocationHandler(c1228020hx7) { // from class: X.0hx8
                public final InterfaceC1228050hxA a;

                {
                    this.a = c1228020hx7;
                }

                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj, Method method2, Object[] objArr) {
                    try {
                        if (((Boolean) objArr[0]).booleanValue()) {
                            C1AS4.LIZIZ.LIZLLL("HpTranslucentUtils", "onPageTranslucent");
                            this.a.LIZ();
                        } else {
                            C1AS4.LIZIZ.LIZLLL("HpTranslucentUtils", "onPageTranslucentError");
                            this.a.LIZIZ("system callback failed", true);
                        }
                        return null;
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.swi.HpTranslucentUtils$TranslucentConversionHandler", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        C1AS4.LIZIZ.LIZIZ("HpTranslucentUtils", "TranslucentConversionHandler error ", th2);
                        return null;
                    }
                }
            });
            if (LIZLLL == null) {
                Method declaredMethod2 = Activity.class.getDeclaredMethod("convertToTranslucent", LIZJ, ActivityOptions.class);
                LIZLLL = declaredMethod2;
                declaredMethod2.setAccessible(true);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LIZLLL, activity, new Object[]{objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance, objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke});
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.swi.HpTranslucentUtils", "con1acttra10afl", "java/lang/Throwable", ProfileManager.VERSION);
            C1AS4.LIZIZ.LIZIZ("HpTranslucentUtils", "convertActivityToTranslucentAfterL error ", th2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("convertActivityToTranslucentAfterL error: ");
            sb.append(th2.getMessage());
            c1228020hx7.LIZIZ(StringBuilderCache.release(sb), false);
        }
    }
}
