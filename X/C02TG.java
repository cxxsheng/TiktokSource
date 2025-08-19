package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.platform.godzilla.utils.MethodUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.02TG, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02TG {
    public static Class LIZ;
    public static Object LIZIZ;

    public static Object LIZ() {
        if (LIZIZ == null) {
            try {
                synchronized (C02TG.class) {
                    if (LIZIZ == null) {
                        if (LIZ == null) {
                            LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread");
                        }
                        LIZIZ = MethodUtils.LIZ(LIZ, "currentActivityThread", new Object[0]);
                    }
                    if (LIZIZ == null && Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                        final Object obj = new Object();
                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler, "ActivityThreadHelper_currentActivityThread");
                        transmitHandler.post(new Runnable() { // from class: X.02TH
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                try {
                                    try {
                                        C02TG.LIZIZ = MethodUtils.LIZ(C02TG.LIZ, "currentActivityThread", new Object[0]);
                                        synchronized (obj) {
                                            obj.notify();
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.b.pla.god.com.ActivityThreadHelper$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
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
                                    CatcherTrace.reportThrowable(e, "c.b.pla.god.com.ActivityThreadHelper", "cuacth", "java/lang/InterruptedException", ProfileManager.VERSION);
                                }
                            }
                        }
                    }
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.pla.god.com.ActivityThreadHelper", "cuacth", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
        return LIZIZ;
    }
}
