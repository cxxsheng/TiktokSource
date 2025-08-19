package X;

import android.content.pm.ApplicationInfo;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.log.MiraLogger;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;

/* renamed from: X.0HqU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C457750HqU {
    public static Class LIZ;
    public static Object LIZIZ;

    public static Map LIZJ() throws NoSuchFieldException, SecurityException {
        Object objLIZIZ;
        Object objLIZIZ2 = LIZIZ();
        if (objLIZIZ2 != null) {
            try {
                objLIZIZ = C02TL.LIZIZ(objLIZIZ2, "mPackages");
            } catch (IllegalAccessException e) {
                MiraLogger.LIZIZ("mira/load", "ActivityThreadHelper getCachedLoadedApkMap failed.", e);
            }
        } else {
            objLIZIZ = null;
        }
        if (!(objLIZIZ instanceof Map)) {
            return null;
        }
        return (Map) objLIZIZ;
    }

    public static final Object LIZIZ() {
        if (LIZIZ == null) {
            try {
                synchronized (C457750HqU.class) {
                    if (LIZIZ == null) {
                        if (LIZ == null) {
                            LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread");
                        }
                        LIZIZ = C02TI.LJFF(LIZ, "currentActivityThread", new Object[0]);
                    }
                    if (LIZIZ == null && Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                        final Object obj = new Object();
                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler, "ActivityThreadHelper_currentActivityThread");
                        transmitHandler.post(new Runnable() { // from class: X.0HqV
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                try {
                                    try {
                                        C457750HqU.LIZIZ = C02TI.LJFF(C457750HqU.LIZ, "currentActivityThread", new Object[0]);
                                        synchronized (obj) {
                                            obj.notify();
                                        }
                                    } catch (Exception e) {
                                        MiraLogger.LIZIZ("mira", "ActivityThreadHelper main looper invoke currentActivityThread failed.", e);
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
                        if (LIZIZ == null) {
                            synchronized (obj) {
                                try {
                                    obj.wait(5000L);
                                } catch (InterruptedException e) {
                                    MiraLogger.LIZIZ("mira", "ActivityThreadHelper currentActivityThread interruptedException failed.", e);
                                }
                            }
                        }
                    }
                }
            } catch (Exception e2) {
                MiraLogger.LIZIZ("mira", "ActivityThreadHelper currentActivityThread failed.", e2);
            }
        }
        return LIZIZ;
    }

    public static void LIZLLL(String str) {
        Map mapLIZJ = LIZJ();
        if (mapLIZJ != null && mapLIZJ.containsKey(str)) {
            mapLIZJ.remove(str);
        }
    }

    public static Object LIZ(ApplicationInfo applicationInfo) {
        boolean z;
        Object objLIZLLL = null;
        try {
            Object objLIZIZ = LIZIZ();
            C458800HsB c458800HsB = C457700HqP.LIZ().LIZLLL;
            if (c458800HsB != null && c458800HsB.LJJIIZ) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                objLIZLLL = C457770HqW.LIZIZ(applicationInfo, C457740HqT.LIZJ());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ActivityThreadHelper createLoadedApk with new method, ");
                sb.append(applicationInfo);
                sb.append(" >> ");
                sb.append(objLIZLLL);
                MiraLogger.LIZJ("mira/load", StringBuilderCache.release(sb));
            }
            if (objLIZLLL == null) {
                objLIZLLL = C02TI.LIZLLL(objLIZIZ, "getPackageInfoNoCheck", applicationInfo, C457740HqT.LIZIZ());
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ActivityThreadHelper createLoadedApk with old method, ");
                sb2.append(applicationInfo);
                sb2.append(" >> ");
                sb2.append(objLIZLLL);
                MiraLogger.LIZJ("mira/load", StringBuilderCache.release(sb2));
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("ActivityThreadHelper createLoadedApk, ");
            sb3.append(applicationInfo);
            sb3.append(" >> ");
            sb3.append(objLIZLLL);
            MiraLogger.LIZJ("mira/load", StringBuilderCache.release(sb3));
            return objLIZLLL;
        } catch (Exception e) {
            MiraLogger.LIZIZ("mira/load", "ActivityThreadHelper createLoadedApk failed.", e);
            return objLIZLLL;
        }
    }
}
