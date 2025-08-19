package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0Tqe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC763610Tqe implements Runnable {
    public CallbackRunnable _d_p;
    public boolean a;
    public final /* synthetic */ C763590Tqc b;

    @Override // java.lang.Runnable
    public final void run() {
        if (!this.a) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C763590Tqc c763590Tqc = this.b;
            if (jCurrentTimeMillis >= c763590Tqc.o) {
                c763590Tqc.LIZJ();
            }
        }
    }

    public RunnableC763610Tqe(C763590Tqc c763590Tqc) {
        this.b = c763590Tqc;
    }
}
