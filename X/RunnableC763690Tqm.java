package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0Tqm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC763690Tqm implements Runnable {
    public CallbackRunnable _d_p;
    public boolean a;
    public final /* synthetic */ C763670Tqk b;

    @Override // java.lang.Runnable
    public final void run() {
        if (!this.a) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C763670Tqk c763670Tqk = this.b;
            if (jCurrentTimeMillis >= c763670Tqk.l) {
                c763670Tqk.LIZLLL();
            }
        }
    }

    public RunnableC763690Tqm(C763670Tqk c763670Tqk) {
        this.b = c763670Tqk;
    }
}
