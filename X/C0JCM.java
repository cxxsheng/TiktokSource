package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread;

/* renamed from: X.0JCM, reason: invalid class name */
/* loaded from: classes4.dex */
public class C0JCM extends TransmitHandlerThread {
    public CallbackRunnable _d_p;
    public volatile boolean b;

    public C0JCM() {
        super("platform-handler");
    }

    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2, com.ss.android.ugc.bytex.pthread.base.convergence.hook.HandlerThreadProxyWrapper, java.lang.Thread
    public final synchronized void start() {
        if (this.b) {
            return;
        }
        this.b = true;
        super.start();
    }

    public C0JCM(int i) {
        super("platform-back-handler", 10);
    }
}
