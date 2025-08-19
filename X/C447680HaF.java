package X;

import android.appwidget.AppWidgetManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.0HaF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C447680HaF {
    public static volatile C447680HaF LIZIZ;
    public static final Set<InterfaceC447640HaB> LIZJ = new HashSet();
    public final Set<WeakReference<AppWidgetManager>> LIZ = new HashSet();

    public static C447680HaF LIZIZ() {
        if (LIZIZ == null) {
            synchronized (C447680HaF.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C447680HaF();
                }
            }
        }
        return LIZIZ;
    }

    public static boolean LIZ(AppWidgetManager appWidgetManager) {
        try {
            Field declaredField = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.appwidget.AppWidgetManager").getDeclaredField("mService");
            declaredField.setAccessible(true);
            final Object obj = declaredField.get(appWidgetManager);
            declaredField.set(appWidgetManager, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(ThreadMethodProxy.currentThread().getContextClassLoader(), new Class[]{GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.android.internal.appwidget.IAppWidgetService")}, new InvocationHandler(obj) { // from class: X.0HaE
                public final Object a;

                {
                    this.a = obj;
                }

                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj2, Method method, Object[] objArr) {
                    Object[] array;
                    Set<InterfaceC447640HaB> set = C447680HaF.LIZJ;
                    synchronized (set) {
                        array = set.toArray();
                    }
                    for (Object obj3 : array) {
                        C447660HaD c447660HaDLJIIIZ = ((InterfaceC447640HaB) obj3).LJIIIZ(this.a, method, objArr);
                        if (c447660HaDLJIIIZ != null && c447660HaDLJIIIZ.LIZ) {
                            return c447660HaDLJIIIZ.LIZIZ;
                        }
                    }
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.a, objArr);
                }
            }));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("success hook ");
            sb.append(appWidgetManager);
            C463080Hz5.LIZ("AppWidgetManagerHooker", StringBuilderCache.release(sb));
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.us.eng1.pro15.AppWidgetManagerHooker", "doHook", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("error when hook ");
            sb2.append(appWidgetManager);
            C463080Hz5.LIZJ("AppWidgetManagerHooker", StringBuilderCache.release(sb2), th);
            return false;
        }
    }
}
