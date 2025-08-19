package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0sVT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class RunnableC1633720sVT implements Runnable {
    public CallbackRunnable _d_p;
    public final long a;
    public final C1633590sVG<?> b;

    @Override // java.lang.Runnable
    public final void run() {
        C1633590sVG<?> c1633590sVG = this.b;
        if (!c1633590sVG.d) {
            c1633590sVG.c.offer(this);
        } else {
            c1633590sVG.r = true;
            c1633590sVG.LJI();
        }
        if (c1633590sVG.LIZIZ()) {
            c1633590sVG.LJII();
        }
    }

    public RunnableC1633720sVT(long j, C1633590sVG<?> c1633590sVG) {
        this.a = j;
        this.b = c1633590sVG;
    }
}
