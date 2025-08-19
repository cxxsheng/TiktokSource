package X;

import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BeG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class HandlerThreadC2214011BeG extends TransmitHandlerThread {
    public CallbackRunnable _d_p;
    public final InterfaceC2214021BeH b;

    @Override // com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2, android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
    public final void run() {
        super.run();
        this.b.LIZIZ();
    }

    @Override // android.os.HandlerThread
    public final void onLooperPrepared() {
        try {
            StackCarrier.replay((IContextGetter) this);
            this.b.LIZJ(this);
        } finally {
            StackCarrier.restore((IContextGetter) this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerThreadC2214011BeG(String name, int i, InterfaceC2214021BeH callback) {
        super(name, i);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.b = callback;
    }
}
