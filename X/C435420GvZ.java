package X;

import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* renamed from: X.0GvZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C435420GvZ {
    public static final TransmitHandler LIZ;
    public static boolean LIZIZ;
    public static final int LIZJ;
    public static final int LIZLLL;

    static {
        int i = C435400GvX.LIZ;
        TransmitHandlerThread transmitHandlerThread = new TransmitHandlerThread() { // from class: X.0GvY
            public CallbackRunnable _d_p;
            public volatile boolean b;

            @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2, com.ss.android.ugc.bytex.pthread.base.convergence.hook.HandlerThreadProxyWrapper, java.lang.Thread
            public final synchronized void start() {
                if (this.b) {
                    return;
                }
                this.b = true;
                super.start();
            }
        };
        ThreadMethodProxy.start(transmitHandlerThread);
        TransmitHandler transmitHandler = new TransmitHandler(transmitHandlerThread.getLooper());
        QmiHandler.setName2(transmitHandler, "ThreadMonitor_<clinit>_sHandler");
        LIZ = transmitHandler;
        LIZJ = 10000;
        LIZLLL = 10000;
    }
}
