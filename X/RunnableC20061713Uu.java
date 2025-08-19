package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.LinkedBlockingQueue;

/* renamed from: X.13Uu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class RunnableC20061713Uu implements Runnable {
    public CallbackRunnable _d_p;
    public final C20061513Us a;
    public final C20061813Uv b;

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.a) {
            C20061813Uv c20061813Uv = this.b;
            if (!c20061813Uv.LJFF) {
                this.a.x.add(c20061813Uv);
            } else {
                ((LinkedBlockingQueue) this.a.x).clear();
                ((LinkedBlockingQueue) this.a.u).clear();
                ((LinkedBlockingQueue) this.a.u).offer(c20061813Uv);
            }
            this.a.notify();
        }
    }

    public RunnableC20061713Uu(C20061513Us c20061513Us, C20061813Uv c20061813Uv) {
        this.a = c20061513Us;
        this.b = c20061813Uv;
    }
}
