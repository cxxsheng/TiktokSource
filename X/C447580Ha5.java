package X;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: X.0Ha5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C447580Ha5 extends AbstractC447600Ha7 {
    public static volatile C447580Ha5 f;
    public Method e;

    @Override // X.AbstractC447600Ha7
    public final String LIZJ() {
        return "ActivityManagerServiceHooker";
    }

    public static C447580Ha5 LIZLLL() {
        if (f == null) {
            synchronized (C447580Ha5.class) {
                if (f == null) {
                    f = new C447580Ha5();
                }
            }
        }
        return f;
    }

    @Override // X.AbstractC447600Ha7
    public final synchronized boolean LIZIZ() {
        try {
            if (this.d) {
                return true;
            }
            Field declaredField = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityManager").getDeclaredField("IActivityManagerSingleton");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(null);
            Field declaredField2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.util.Singleton").getDeclaredField("mInstance");
            declaredField2.setAccessible(true);
            this.b = declaredField2.get(obj);
            declaredField2.set(obj, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(ThreadMethodProxy.currentThread().getContextClassLoader(), new Class[]{GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.IActivityManager")}, this));
            C463080Hz5.LIZ(this.a, "success hook  ActivityManager");
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.us.eng1.pro15.ActivityManagerServiceHooker", "doHook", "java/lang/Throwable", ProfileManager.VERSION);
            C463080Hz5.LIZJ(this.a, "error when hook ActivityThread ", th);
            return false;
        }
    }

    public final synchronized Method LJ() {
        Method method = this.e;
        if (method != null) {
            return method;
        }
        try {
            Class<?> cls = this.b.getClass();
            Class cls2 = Integer.TYPE;
            Method methodLJIIIIZZ = C02ZK.LJIIIIZZ(cls, "getIntentSenderWithFeature", cls2, String.class, String.class, IBinder.class, String.class, cls2, Intent[].class, String[].class, cls2, Bundle.class, cls2);
            this.e = methodLJIIIIZZ;
            methodLJIIIIZZ.setAccessible(true);
            return this.e;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.us.eng1.pro15.ActivityManagerServiceHooker", "getIntentSenderWithFeatureMethod", "java/lang/Throwable", ProfileManager.VERSION);
            C463080Hz5.LIZJ(this.a, "error when getIntentSenderWithFeatureMethod ", th);
            return null;
        }
    }

    public final Object LJFF(Object[] objArr) {
        if (objArr.length != 11) {
            C463080Hz5.LIZIZ(this.a, "failed when rebuildPendingIntent because  args len is invalid");
            return null;
        }
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.us.eng1.pro15.ActivityManagerServiceHooker", "rebuildPendingIntent", "java/lang/Throwable", ProfileManager.VERSION);
            C463080Hz5.LIZJ(this.a, "failed when rebuildPendingIntent ", th);
        }
        if (this.b == null && !LIZIZ()) {
            C463080Hz5.LIZIZ(this.a, "failed when rebuildPendingIntent because mBase is null");
            return null;
        }
        Method methodLJ = LJ();
        if (methodLJ != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(methodLJ, this.b, objArr);
        }
        return null;
    }
}
