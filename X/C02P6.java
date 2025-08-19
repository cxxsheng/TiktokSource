package X;

import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.VivoJankOptAB;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: X.02P6, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02P6 {
    public static Class LIZ;
    public static Object LIZIZ;

    public static Object LIZ() {
        if (LIZIZ == null) {
            try {
                synchronized (C02P6.class) {
                    if (LIZIZ == null) {
                        if (LIZ == null) {
                            LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread");
                        }
                        Method declaredMethod = LIZ.getDeclaredMethod("currentActivityThread", new Class[0]);
                        declaredMethod.setAccessible(true);
                        LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[0]);
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.viv1", "cuacth", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return LIZIZ;
    }

    public static void LIZIZ() {
        try {
            Object objLIZ = LIZ();
            if (objLIZ == null) {
                return;
            }
            Field declaredField = objLIZ.getClass().getDeclaredField("mVivoActivityThread");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(objLIZ);
            Class<?> cls = obj.getClass();
            Field declaredField2 = cls.getDeclaredField("mViewAnalyzer");
            declaredField2.setAccessible(true);
            Field declaredField3 = cls.getDeclaredField("mAIEAnalyzer");
            declaredField3.setAccessible(true);
            Constructor declaredConstructor = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("vivo.contentcatcher.ViewAnalyzerFactory$DefaultViewAnalyzer").getDeclaredConstructor(new Class[0]);
            declaredConstructor.setAccessible(true);
            Object objNewInstance = declaredConstructor.newInstance(new Object[0]);
            declaredField2.set(obj, objNewInstance);
            declaredField3.set(obj, objNewInstance);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.viv1", "dohovivfie", "java/lang/Throwable", ProfileManager.VERSION);
            CrashlyticsWrapper.log(6, "VivoJankOptUtil", th.getMessage());
        }
    }

    public static void LIZJ(int i) {
        int i2;
        if (i == ((Number) VivoJankOptAB.LIZ.getValue()).intValue() && "vivo".equalsIgnoreCase(Build.MANUFACTURER) && (i2 = Build.VERSION.SDK_INT) >= 27 && i2 <= 31) {
            if (ThreadMethodProxy.currentThread() != ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                LIZIZ();
            } else {
                ThreadPoolHelper.getDefaultExecutor().submit(new Runnable() { // from class: X.02P7
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C02P6.LIZIZ();
                    }
                });
            }
        }
    }
}
