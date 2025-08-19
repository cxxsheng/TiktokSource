package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0HJh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C443180HJh {
    public final LifecycleRegistry LIZ;
    public final TransmitHandler LIZIZ;
    public RunnableC443190HJi LIZJ;

    public C443180HJh(LifecycleOwner lifecycleOwner) {
        this.LIZ = new LifecycleRegistry(lifecycleOwner);
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "ServiceLifecycleDispatcher_<init>_mHandler");
        this.LIZIZ = transmitHandler;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0HJi, java.lang.Runnable] */
    public final void LIZ(final Lifecycle.Event event) {
        RunnableC443190HJi runnableC443190HJi = this.LIZJ;
        if (runnableC443190HJi != null) {
            runnableC443190HJi.run();
        }
        final LifecycleRegistry lifecycleRegistry = this.LIZ;
        ?? r1 = new Runnable(lifecycleRegistry, event) { // from class: X.0HJi
            public CallbackRunnable _d_p;
            public final LifecycleRegistry a;
            public final Lifecycle.Event b;
            public boolean c;

            @Override // java.lang.Runnable
            public final void run() {
                if (!this.c) {
                    this.a.handleLifecycleEvent(this.b);
                    this.c = true;
                }
            }

            {
                this.a = lifecycleRegistry;
                this.b = event;
            }
        };
        this.LIZJ = r1;
        AsyncStackHandler.postAtFrontOfQueue(this.LIZIZ, r1);
    }
}
