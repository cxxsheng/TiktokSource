package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread;

/* renamed from: X.0Gvb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class HandlerThreadC435440Gvb extends TransmitHandlerThread {
    public CallbackRunnable _d_p;
    public volatile boolean b;

    public HandlerThreadC435440Gvb() {
        super("common_handler_thread");
    }

    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2, com.ss.android.ugc.bytex.pthread.base.convergence.hook.HandlerThreadProxyWrapper, java.lang.Thread
    public final synchronized void start() {
        if (this.b) {
            return;
        }
        this.b = true;
        super.start();
    }

    public HandlerThreadC435440Gvb(String str, int i) {
        super(str, i);
    }
}
