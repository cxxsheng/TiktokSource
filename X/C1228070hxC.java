package X;

import android.app.Activity;
import android.app.ActivityOptions;
import com.GlobalProxyLancet;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* renamed from: X.0hxC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1228070hxC {
    public static void LIZ(Activity activity) {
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
            final WeakReference weakReference = new WeakReference(null);
            Object objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(Activity.class.getClassLoader(), new Class[]{cls}, new InvocationHandler(weakReference) { // from class: X.0hxD
                public final WeakReference<InterfaceC1228090hxE> a;

                {
                    this.a = weakReference;
                }

                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj, Method method, Object[] objArr) {
                    try {
                        if (((Boolean) objArr[0]).booleanValue() && this.a.get() != null) {
                            this.a.get().LIZ();
                        } else if (this.a.get() != null) {
                            this.a.get().LIZIZ();
                        }
                        return null;
                    } catch (Exception e) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        if (this.a.get() != null) {
                            this.a.get().LIZIZ();
                            return null;
                        }
                        return null;
                    }
                }
            });
            Method declaredMethod2 = Activity.class.getDeclaredMethod("convertToTranslucent", cls, ActivityOptions.class);
            declaredMethod2.setAccessible(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod2, activity, new Object[]{objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance, objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke});
        } catch (Throwable unused) {
        }
    }
}
