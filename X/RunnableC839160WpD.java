package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0WpD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class RunnableC839160WpD implements Runnable {
    public CallbackRunnable _d_p;
    public boolean a;
    public final /* synthetic */ C839120Wp9 b;

    @Override // java.lang.Runnable
    public final void run() {
        if (!this.a) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C839120Wp9 c839120Wp9 = this.b;
            if (jCurrentTimeMillis >= c839120Wp9.f) {
                c839120Wp9.LIZJ();
            }
        }
    }

    public RunnableC839160WpD(C839120Wp9 c839120Wp9) {
        this.b = c839120Wp9;
    }
}
