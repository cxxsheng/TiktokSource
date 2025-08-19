package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0sVk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class RunnableC1633890sVk implements Runnable {
    public CallbackRunnable _d_p;
    public final InterfaceC1629260sOH a;
    public final Runnable b;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.b.run();
        } finally {
            this.a.onComplete();
        }
    }

    public RunnableC1633890sVk(Runnable runnable, InterfaceC1629260sOH interfaceC1629260sOH) {
        this.b = runnable;
        this.a = interfaceC1629260sOH;
    }
}
