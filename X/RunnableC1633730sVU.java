package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.subjects.UnicastSubject;

/* renamed from: X.0sVU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class RunnableC1633730sVU implements Runnable {
    public CallbackRunnable _d_p;
    public final UnicastSubject<T> a;
    public final /* synthetic */ RunnableC1633580sVF b;

    @Override // java.lang.Runnable
    public final void run() {
        RunnableC1633580sVF runnableC1633580sVF = this.b;
        runnableC1633580sVF.c.offer(new C1633770sVY(this.a, false));
        if (runnableC1633580sVF.LIZIZ()) {
            runnableC1633580sVF.LJI();
        }
    }

    public RunnableC1633730sVU(RunnableC1633580sVF runnableC1633580sVF, UnicastSubject<T> unicastSubject) {
        this.b = runnableC1633580sVF;
        this.a = unicastSubject;
    }
}
