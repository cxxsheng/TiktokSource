package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.0Mjg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C580930Mjg {
    public static TransmitHandler LIZ;

    public static void LIZ(Runnable runnable) {
        synchronized (C580930Mjg.class) {
            if (LIZ == null) {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "UIThread_cancelRunnable_sMainHandler");
                LIZ = transmitHandler;
            }
        }
        QmiHandler.removeCallbacks2(LIZ, runnable);
    }

    public static void LIZIZ(Runnable runnable) {
        if (LIZ == null) {
            synchronized (C580930Mjg.class) {
                if (LIZ == null) {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "UIThread_runOnUiThread_sMainHandler");
                    LIZ = transmitHandler;
                }
            }
        }
        LIZ.post(runnable);
    }

    public static void LIZJ(Runnable runnable, long j) {
        synchronized (C580930Mjg.class) {
            if (LIZ == null) {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "UIThread_runOnUiThread_sMainHandler");
                LIZ = transmitHandler;
            }
        }
        LIZ.postDelayed(runnable, j);
    }
}
