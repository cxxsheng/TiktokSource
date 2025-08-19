package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* renamed from: X.0Ha0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class HandlerThreadC447530Ha0 extends TransmitHandlerThread {
    public static final /* synthetic */ int b = 0;
    public CallbackRunnable _d_p;

    public HandlerThreadC447530Ha0() {
        super("plat-app-state");
        ThreadMethodProxy.start(this);
    }
}
