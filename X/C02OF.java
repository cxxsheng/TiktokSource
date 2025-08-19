package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* renamed from: X.02OF, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02OF {
    public static <T> T LIZ(final T t2) {
        if (t2 == null) {
            return null;
        }
        try {
            Class<?> cls = t2.getClass();
            Class<?>[] interfaces = cls.getInterfaces();
            if (interfaces != null && interfaces.length > 0) {
                t2 = (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(cls.getClassLoader(), interfaces, new InvocationHandler(t2) { // from class: X.02OE
                    public final WeakReference<T> a;

                    {
                        this.a = new WeakReference<>(t2);
                    }

                    @Override // java.lang.reflect.InvocationHandler
                    public final Object invoke(Object obj, Method method, Object[] objArr) {
                        T t3 = this.a.get();
                        if (t3 == null) {
                            return null;
                        }
                        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, t3, objArr);
                    }
                });
                return t2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.liv4.uti.wea7", "wra", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return t2;
    }
}
