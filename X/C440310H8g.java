package X;

import android.os.Handler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;

/* renamed from: X.0H8g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C440310H8g {
    public static volatile TransmitHandler LIZIZ;
    public static final C440310H8g LIZ = new C440310H8g();
    public static long LIZJ = -1;

    public final Handler LIZ() {
        if (LIZIZ == null && ThreadMethodProxy.currentThread().getId() != LIZJ) {
            synchronized (this) {
                if (LIZIZ == null) {
                    PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("SERunnable");
                    LIZJ = pthreadHandlerThreadV2.getId();
                    ThreadMethodProxy.start(pthreadHandlerThreadV2);
                    TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
                    QmiHandler.setName2(transmitHandler, "ScalpelRunnableExecutor_stackWork_stackWorkHandler");
                    LIZIZ = transmitHandler;
                }
            }
        }
        return LIZIZ;
    }
}
