package X;

import com.ixigua.downloader.pojo.Task;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.12ew, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class RunnableC19851112ew implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ RunnableC19850812et a;
    public final /* synthetic */ Task b;
    public final /* synthetic */ C19850512eq c;

    @Override // java.lang.Runnable
    public final void run() {
        RunnableC19850812et runnableC19850812et = this.a;
        synchronized (runnableC19850812et.f) {
            Iterator it = ((ArrayList) runnableC19850812et.f).iterator();
            while (it.hasNext()) {
                ((RunnableC19850912eu) it.next()).LIZJ();
            }
        }
        this.a.n.lock();
        try {
            C19850112em.LIZIZ(this.b);
            this.a.n.unlock();
            this.c.LIZ.LIZIZ.post(new Runnable() { // from class: X.12f1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C19850412ep.LIZJ(this.a.b);
                }
            });
        } catch (Throwable th) {
            this.a.n.unlock();
            throw th;
        }
    }

    public RunnableC19851112ew(C19850512eq c19850512eq, RunnableC19850812et runnableC19850812et, Task task) {
        this.c = c19850512eq;
        this.a = runnableC19850812et;
        this.b = task;
    }
}
