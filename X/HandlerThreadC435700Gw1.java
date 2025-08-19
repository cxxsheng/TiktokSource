package X;

import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* renamed from: X.0Gw1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class HandlerThreadC435700Gw1 extends TransmitHandlerThread {
    public static HandlerThreadC435700Gw1 b;
    public static TransmitHandler c;
    public CallbackRunnable _d_p;

    public HandlerThreadC435700Gw1() {
        super("helios.worker", 0);
    }

    public static HandlerThreadC435700Gw1 LIZLLL() {
        HandlerThreadC435700Gw1 handlerThreadC435700Gw1;
        HandlerThreadC435700Gw1 handlerThreadC435700Gw12 = b;
        if (handlerThreadC435700Gw12 != null) {
            return handlerThreadC435700Gw12;
        }
        synchronized (HandlerThreadC435700Gw1.class) {
            ensureThreadLocked();
            handlerThreadC435700Gw1 = b;
        }
        return handlerThreadC435700Gw1;
    }

    public static TransmitHandler LJ() {
        TransmitHandler transmitHandler;
        TransmitHandler transmitHandler2 = c;
        if (transmitHandler2 != null) {
            return transmitHandler2;
        }
        synchronized (HandlerThreadC435700Gw1.class) {
            ensureThreadLocked();
            transmitHandler = c;
        }
        return transmitHandler;
    }

    public static void ensureThreadLocked() {
        if (b == null) {
            HandlerThreadC435700Gw1 handlerThreadC435700Gw1 = new HandlerThreadC435700Gw1();
            b = handlerThreadC435700Gw1;
            ThreadMethodProxy.start(handlerThreadC435700Gw1);
            TransmitHandler transmitHandler = new TransmitHandler(b.getLooper());
            QmiHandler.setName2(transmitHandler, "WorkerThread_ensureThreadLocked_sHandler");
            c = transmitHandler;
        }
    }
}
