package X;

import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.ref.SoftReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M1l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C565940M1l {
    public static SoftReference<Handler> LIZ;

    public static Handler LIZ() {
        Handler handler;
        SoftReference<Handler> softReference = LIZ;
        if (softReference == null || (handler = softReference.get()) == null) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "ThreadUtil_getMainThreadHandler_handler");
            LIZ = new SoftReference<>(transmitHandler);
            return transmitHandler;
        }
        return handler;
    }

    public static void LIZIZ(Runnable action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (ThreadMethodProxy.currentThread() == ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            action.run();
        } else {
            LIZ().post(action);
        }
    }

    public static void LIZJ(long j, Runnable action) {
        Intrinsics.checkNotNullParameter(action, "action");
        LIZ().postDelayed(action, j);
    }
}
