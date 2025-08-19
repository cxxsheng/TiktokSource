package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0Tqq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC763730Tqq implements Runnable {
    public CallbackRunnable _d_p;
    public boolean a;
    public final /* synthetic */ C763710Tqo b;

    @Override // java.lang.Runnable
    public final void run() {
        if (!this.a) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C763710Tqo c763710Tqo = this.b;
            if (jCurrentTimeMillis >= c763710Tqo.k) {
                c763710Tqo.LIZLLL();
            }
        }
    }

    public RunnableC763730Tqq(C763710Tqo c763710Tqo) {
        this.b = c763710Tqo;
    }
}
