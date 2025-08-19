package X;

import com.ixigua.downloader.pojo.Task;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.12ez, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class RunnableC19851412ez implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Task a;
    public final /* synthetic */ C19850412ep b;

    @Override // java.lang.Runnable
    public final void run() {
        C19850112em.LIZIZ(this.a);
        this.b.LIZIZ.post(new Runnable() { // from class: X.12f0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C19850412ep.LIZJ(this.a.a);
            }
        });
    }

    public RunnableC19851412ez(C19850412ep c19850412ep, Task task) {
        this.b = c19850412ep;
        this.a = task;
    }
}
