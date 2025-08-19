package X;

import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ITO, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0ITO {
    public static final C0ITO LIZ = new C0ITO();
    public static volatile TransmitHandler LIZIZ;
    public static final TransmitHandler LIZJ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SExecutorContext_<clinit>_mainHandler");
        LIZJ = transmitHandler;
    }

    public final Handler LIZ() {
        if (LIZIZ == null) {
            synchronized (this) {
                if (LIZIZ == null) {
                    PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("SExecutor");
                    ThreadMethodProxy.start(pthreadHandlerThreadV2);
                    TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
                    QmiHandler.setName2(transmitHandler, "SExecutorContext_work_workHandler");
                    LIZIZ = transmitHandler;
                }
            }
        }
        TransmitHandler transmitHandler2 = LIZIZ;
        Intrinsics.checkNotNull(transmitHandler2);
        return transmitHandler2;
    }
}
