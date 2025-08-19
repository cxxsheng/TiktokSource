package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0rO4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class RunnableC1590690rO4 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1588900rLB a;
    public final /* synthetic */ int b;

    public RunnableC1590690rO4(C1588900rLB c1588900rLB, int i) {
        this.a = c1588900rLB;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.notifyItemChanged(this.b);
    }
}
