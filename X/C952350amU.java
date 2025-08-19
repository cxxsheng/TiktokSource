package X;

import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.SoftReference;

/* renamed from: X.0amU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C952350amU {
    public static SoftReference<Handler> LIZ;

    public static Handler LIZIZ() {
        Handler handler;
        SoftReference<Handler> softReference = LIZ;
        if (softReference != null && (handler = softReference.get()) != null) {
            return handler;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ThreadUtils_getMainThreadHandler_handler");
        LIZ = new SoftReference<>(transmitHandler);
        return transmitHandler;
    }

    public static void LIZ(Runnable runnable) {
        QmiHandler.removeCallbacks2(LIZIZ(), runnable);
    }

    public static void LIZLLL(Runnable runnable) {
        LIZIZ().post(runnable);
    }

    public static void LIZJ(Runnable runnable, long j) {
        LIZIZ().postDelayed(runnable, j);
    }
}
