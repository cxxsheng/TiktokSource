package X;

import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread;

/* renamed from: X.0Gvd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class HandlerThreadC435460Gvd extends TransmitHandlerThread {
    public CallbackRunnable _d_p;
    public TransmitHandler b;

    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2, com.ss.android.ugc.bytex.pthread.base.convergence.hook.HandlerThreadProxyWrapper, java.lang.Thread
    public final synchronized void start() {
        super.start();
        TransmitHandler transmitHandler = new TransmitHandler(getLooper());
        QmiHandler.setName2(transmitHandler, "AsyncMessageHandler$DispatcherThread_start_mAsyncHandler");
        this.b = transmitHandler;
    }

    public HandlerThreadC435460Gvd(String str) {
        super(str);
    }
}
