package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* renamed from: X.025e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5731025e {
    public static volatile TransmitHandler LIZ;

    public static void LIZ(Runnable runnable) {
        if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
            runnable.run();
            return;
        }
        if (LIZ == null) {
            synchronized (C5731025e.class) {
                if (LIZ == null) {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "ThreadUtils_getUiThreadHandler_sMainHandler");
                    LIZ = transmitHandler;
                }
            }
        }
        LIZ.post(runnable);
    }
}
