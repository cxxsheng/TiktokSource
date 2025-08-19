package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1Dsu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class RunnableC2274051Dsu implements Runnable {
    public CallbackRunnable _d_p;
    public int a = 2;
    public final Runnable b;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a - 1;
        this.a = i;
        if (i == 0) {
            this.b.run();
        }
    }

    public RunnableC2274051Dsu(Runnable runnable) {
        this.b = runnable;
    }
}
