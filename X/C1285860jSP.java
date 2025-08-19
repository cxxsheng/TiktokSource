package X;

import android.os.Build;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.PrintStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

/* renamed from: X.0jSP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1285860jSP {
    public static volatile boolean LIZ;
    public static volatile boolean LIZIZ;
    public static Object LIZJ;
    public static Method LIZLLL;
    public static Method LJ;
    public static Method LJFF;
    public static final Thread LJI = ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
    public static C1285900jST LJII;

    public static List<InterfaceC1286250jT2> LIZ() {
        C1285900jST c1285900jST = LJII;
        if (c1285900jST != null) {
            return c1285900jST.mObservers;
        }
        return null;
    }

    public static synchronized boolean LIZIZ() {
        if (LIZ) {
            return true;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            try {
                Object objLIZLLL = LIZLLL(Looper.class);
                LIZJ = objLIZLLL;
                if (objLIZLLL != null) {
                    LIZLLL = LIZJ(objLIZLLL.getClass(), "messageDispatchStarting", new Class[0]);
                    LJ = LIZJ(LIZJ.getClass(), "messageDispatched", Object.class, Message.class);
                    LJFF = LIZJ(LIZJ.getClass(), "dispatchingThrewException", Object.class, Message.class, Exception.class);
                }
                if (LIZLLL == null || LJ == null || LJFF == null) {
                    LIZJ = null;
                }
                LJII = (C1285900jST) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.observer.ObserverWrapper").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                if (LIZJ != null) {
                    PrintStream printStream = System.out;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("LooperObserverMonitor.init: ");
                    sb.append(LIZJ);
                    printStream.println(StringBuilderCache.release(sb));
                    LJII.setup(LIZJ);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LIZJ(Looper.class, "setObserver", GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.Looper$Observer")), null, new Object[]{LJII});
                LIZ = true;
                return LIZ;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.apm.blo.LooperObserverMonitor", "in", "java/lang/Throwable", ProfileManager.VERSION);
                LIZJ = null;
            }
        }
        LJII = new C1285900jST();
        LIZJ = null;
        LIZIZ = true;
        LIZ = true;
        return LIZ;
    }

    public static void LJ(InterfaceC1286250jT2 interfaceC1286250jT2) {
        C1285900jST c1285900jST = LJII;
        if (c1285900jST != null) {
            c1285900jST.removeMessageObserver(interfaceC1286250jT2);
        }
    }

    public static Object LIZLLL(Class cls) throws SecurityException {
        try {
            Field field = (Field) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(Class.class.getDeclaredMethod("getDeclaredField", String.class), cls, new Object[]{"sObserver"});
            field.setAccessible(true);
            return field.get(null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.blo.LooperObserverMonitor", "ref1hiob", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static Method LIZJ(Class cls, String str, Class<?>... clsArr) throws SecurityException {
        try {
            Method method = (Method) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class), cls, new Object[]{str, clsArr});
            method.setAccessible(true);
            return method;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.blo.LooperObserverMonitor", "reflectHideMethod", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
