package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.camera.sdk.BuildConfig;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.02TC, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02TC {
    public static Class LIZ;
    public static Field LIZIZ;
    public static Object LIZJ;
    public static Object LIZLLL;
    public static final Set<Integer> LJ;
    public static Class LJFF;

    public static synchronized Field LIZJ() {
        if (LIZIZ == null) {
            LIZIZ = C623902Os.LIZ(LIZIZ(), "mH");
        }
        return LIZIZ;
    }

    public static synchronized Class LIZIZ() {
        if (LIZ == null) {
            try {
                LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread");
            } catch (ClassNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.b.mon.uti.ActivityThreadUtils", "getActivityThreadClass", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return LIZ;
    }

    public static synchronized Object LIZLLL() {
        if (LIZLLL == null) {
            try {
                LIZLLL = LIZJ().get(LJ());
            } catch (IllegalAccessException e) {
                CatcherTrace.reportThrowable(e, "c.b.mon.uti.ActivityThreadUtils", "getHInActivityThread", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return LIZLLL;
    }

    static {
        HashSet hashSet = new HashSet();
        LJ = hashSet;
        hashSet.add(113);
        hashSet.add(114);
        hashSet.add(115);
        hashSet.add(116);
        hashSet.add(Integer.valueOf(BuildConfig.VERSION_CODE));
        hashSet.add(122);
        hashSet.add(100);
        hashSet.add(159);
        hashSet.add(123);
    }

    public static Object LIZ() {
        if (LIZJ == null) {
            try {
                synchronized (C02TC.class) {
                    if (LIZJ == null) {
                        if (LJFF == null) {
                            LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread");
                        }
                        LIZJ = C622802Oh.LIZLLL(LJFF, new Object[0]);
                    }
                    if (LIZJ == null && Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                        final Object obj = new Object();
                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler, "ActivityThreadUtils_currentActivityThread");
                        transmitHandler.post(new Runnable() { // from class: X.02TD
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                try {
                                    try {
                                        C02TC.LIZJ = C622802Oh.LIZLLL(C02TC.LJFF, new Object[0]);
                                        synchronized (obj) {
                                            obj.notify();
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.b.mon.uti.ActivityThreadUtils$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                        synchronized (obj) {
                                            obj.notify();
                                        }
                                    }
                                } catch (Throwable th) {
                                    synchronized (obj) {
                                        obj.notify();
                                        throw th;
                                    }
                                }
                            }
                        });
                        if (LIZJ == null) {
                            synchronized (obj) {
                                try {
                                    obj.wait(5000L);
                                } catch (InterruptedException e) {
                                    CatcherTrace.reportThrowable(e, "c.b.mon.uti.ActivityThreadUtils", "cuacth", "java/lang/InterruptedException", ProfileManager.VERSION);
                                }
                            }
                        }
                    }
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.mon.uti.ActivityThreadUtils", "cuacth", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
        return LIZJ;
    }

    public static synchronized Object LJ() {
        try {
            try {
                try {
                    if (LIZJ == null) {
                        LIZJ = C622802Oh.LIZLLL(LIZIZ(), new Object[0]);
                    }
                    return LIZJ;
                } catch (NoSuchMethodException e) {
                    CatcherTrace.reportThrowable(e, "c.b.mon.uti.ActivityThreadUtils", "getsActivityThread", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                    return null;
                }
            } catch (InvocationTargetException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.mon.uti.ActivityThreadUtils", "getsActivityThread", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                return null;
            }
        } catch (IllegalAccessException e3) {
            CatcherTrace.reportThrowable(e3, "c.b.mon.uti.ActivityThreadUtils", "getsActivityThread", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            return null;
        }
    }
}
