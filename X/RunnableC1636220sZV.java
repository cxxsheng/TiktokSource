package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0sZV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class RunnableC1636220sZV implements Runnable {
    public CallbackRunnable _d_p;
    public boolean a;
    public final Runnable b;

    @Override // java.lang.Runnable
    public final void run() {
        if (!this.a) {
            this.a = true;
            this.b.run();
        }
    }

    public RunnableC1636220sZV(Runnable runnable) {
        this.b = runnable;
    }
}
