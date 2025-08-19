package X;

import O.O;
import android.os.IBinder;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* renamed from: X.02VQ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02VQ implements InvocationHandler {
    public final IBinder a;
    public IBinder b;
    public final C02VS c;
    public final Class<?> d;
    public final Class<?> e;

    public C02VQ(IBinder iBinder, C02VS c02vs) {
        this.a = iBinder;
        this.c = c02vs;
        try {
            String strLJ = c02vs.LJ();
            new StringBuilder();
            this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(O.C(strLJ, "$Stub"));
            this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(strLJ);
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.bat13.hoo.BinderProxyHookHandler", "<i", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        if ("queryLocalInterface".equals(method.getName())) {
            ClassLoader classLoader = obj.getClass().getClassLoader();
            Class[] clsArr = {this.e};
            final IBinder iBinder = this.a;
            final Class<?> cls = this.d;
            final C02VS c02vs = this.c;
            final IBinder iBinder2 = this.b;
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(classLoader, clsArr, new InvocationHandler(iBinder, cls, c02vs, iBinder2) { // from class: X.02VR
                public final Object a;
                public final C02VS b;
                public final IBinder c;

                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj2, Method method2, Object[] objArr2) {
                    if (this.c != null && method2.getName().equals("asBinder")) {
                        return this.c;
                    }
                    this.b.LIZIZ(method2, objArr2);
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, this.a, objArr2);
                }

                {
                    try {
                        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(cls.getDeclaredMethod("asInterface", IBinder.class), null, new Object[]{iBinder});
                        this.b = c02vs;
                        this.c = iBinder2;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.apm.bat13.hoo.BinderHookHandler", "<i", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.a, objArr);
    }
}
