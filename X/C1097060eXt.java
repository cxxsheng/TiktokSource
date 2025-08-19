package X;

import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;

/* renamed from: X.0eXt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1097060eXt {
    public static C1097060eXt LJ;
    public TransmitHandler LIZ;
    public PthreadHandlerThreadV2 LIZIZ;
    public int LIZJ;
    public final Object LIZLLL = new Object();

    public final void LIZJ() {
        synchronized (this.LIZLLL) {
            this.LIZIZ.quit();
            this.LIZIZ = null;
            this.LIZ = null;
        }
    }

    public final void LIZ() {
        synchronized (this.LIZLLL) {
            if (this.LIZ == null) {
                if (this.LIZJ > 0) {
                    PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("CameraThread");
                    this.LIZIZ = pthreadHandlerThreadV2;
                    ThreadMethodProxy.start(pthreadHandlerThreadV2);
                    TransmitHandler transmitHandler = new TransmitHandler(this.LIZIZ.getLooper());
                    QmiHandler.setName2(transmitHandler, "CameraThread_checkRunning_handler");
                    this.LIZ = transmitHandler;
                } else {
                    throw new IllegalStateException("CameraThread is not open");
                }
            }
        }
    }

    public final void LIZIZ(Runnable runnable) {
        synchronized (this.LIZLLL) {
            LIZ();
            this.LIZ.post(runnable);
        }
    }
}
