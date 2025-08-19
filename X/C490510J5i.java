package X;

import android.app.Activity;
import android.app.ActivityOptions;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* renamed from: X.0J5i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C490510J5i {
    public static void LIZ(FragmentActivity fragmentActivity) {
        try {
            Method declaredMethod = Activity.class.getDeclaredMethod("convertFromTranslucent", new Class[0]);
            declaredMethod.setAccessible(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, fragmentActivity, new Object[0]);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ba.act.TranslucentUtils", "con1acftra10", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void LIZJ(AppCompatActivity appCompatActivity, Boolean bool) {
        if (appCompatActivity == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            appCompatActivity.setTranslucent(bool.booleanValue());
        } else if (bool.booleanValue()) {
            LIZIZ(appCompatActivity, null);
        } else {
            LIZ(appCompatActivity);
        }
        if (bool.booleanValue()) {
            appCompatActivity.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        }
    }

    public static void LIZIZ(Activity activity, C0IRL c0irl) {
        if (Build.VERSION.SDK_INT >= 35) {
            try {
                Class<?> cls = null;
                for (Class<?> cls2 : Activity.class.getDeclaredClasses()) {
                    if (cls2.getSimpleName().contains("TranslucentConversionListener")) {
                        cls = cls2;
                    }
                }
                final WeakReference weakReference = new WeakReference(c0irl);
                Object objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(Activity.class.getClassLoader(), new Class[]{cls}, new InvocationHandler(weakReference) { // from class: X.0IRK
                    public final WeakReference<C0IRL> a;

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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.act.TranslucentUtils$MyInvocationHandler", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            if (this.a.get() != null) {
                                this.a.get().LIZIZ();
                                return null;
                            }
                            return null;
                        }
                    }
                });
                Method declaredMethod = Activity.class.getDeclaredMethod("convertToTranslucent", cls, ActivityOptions.class);
                declaredMethod.setAccessible(true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, activity, new Object[]{objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance, null});
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ba.act.TranslucentUtils", "convertActivityToTranslucentAfterTarget35", "java/lang/Throwable", ProfileManager.VERSION);
                if (c0irl != null) {
                    c0irl.LIZIZ();
                    return;
                }
                return;
            }
        }
        Class<?> cls3 = null;
        try {
            Method declaredMethod2 = Activity.class.getDeclaredMethod("getActivityOptions", new Class[0]);
            declaredMethod2.setAccessible(true);
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod2, activity, new Object[0]);
            for (Class<?> cls4 : Activity.class.getDeclaredClasses()) {
                if (cls4.getSimpleName().contains("TranslucentConversionListener")) {
                    cls3 = cls4;
                }
            }
            final WeakReference weakReference2 = new WeakReference(c0irl);
            Object objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(Activity.class.getClassLoader(), new Class[]{cls3}, new InvocationHandler(weakReference2) { // from class: X.0IRK
                public final WeakReference<C0IRL> a;

                {
                    this.a = weakReference2;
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.act.TranslucentUtils$MyInvocationHandler", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        if (this.a.get() != null) {
                            this.a.get().LIZIZ();
                            return null;
                        }
                        return null;
                    }
                }
            });
            Method declaredMethod3 = Activity.class.getDeclaredMethod("convertToTranslucent", cls3, ActivityOptions.class);
            declaredMethod3.setAccessible(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod3, activity, new Object[]{objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance2, objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke});
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ba.act.TranslucentUtils", "con1acttra10afl", "java/lang/Throwable", ProfileManager.VERSION);
            if (c0irl != null) {
                c0irl.LIZIZ();
            }
        }
    }
}
