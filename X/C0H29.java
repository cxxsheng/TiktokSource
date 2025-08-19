package X;

import Y.ARunnableS36S1200000_10;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.avframework.livestreamv2.core.LiveCore;
import org.json.JSONObject;

/* renamed from: X.0H29, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H29 extends TransmitHandlerThread implements LiveCore.Builder.ILogMonitor {
    public CallbackRunnable _d_p;
    public final LiveCore.Builder.ILogMonitor b;
    public TransmitHandler c;

    @Override // android.os.HandlerThread
    public final void onLooperPrepared() {
        try {
            StackCarrier.replay((IContextGetter) this);
            super.onLooperPrepared();
            TransmitHandler transmitHandler = new TransmitHandler(getLooper());
            QmiHandler.setName2(transmitHandler, "LogMonitorAsynWrapper_com_bytedance_android_live_pushstream_utils_LogMonitorAsynWrapper_fork_by_async_onLooperPrepared_mThreadHandler");
            this.c = transmitHandler;
        } finally {
            StackCarrier.restore((IContextGetter) this);
        }
    }

    public C0H29(LiveCore.Builder.ILogMonitor iLogMonitor) {
        super("LogMonitorAsynWrapper");
        this.b = iLogMonitor;
        ThreadMethodProxy.start(this);
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore.Builder.ILogMonitor
    public final void onLogMonitor(String str, JSONObject jSONObject) {
        TransmitHandler transmitHandler = this.c;
        if (transmitHandler != null) {
            transmitHandler.post(new ARunnableS36S1200000_10(this, jSONObject, str, 2));
        }
    }
}
