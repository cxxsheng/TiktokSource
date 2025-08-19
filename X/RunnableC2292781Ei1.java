package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1Ei1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class RunnableC2292781Ei1 implements Runnable {
    public CallbackRunnable _d_p;
    public final float a;
    public final float b;
    public final /* synthetic */ C2292761Ehz c;

    @Override // java.lang.Runnable
    public final void run() {
        C2292761Ehz c2292761Ehz = this.c;
        c2292761Ehz.v = true;
        c2292761Ehz.r.set(this.a, this.b);
        this.c.s.set(this.a, this.b);
        C2292761Ehz c2292761Ehz2 = this.c;
        int offsetForPosition = c2292761Ehz2.getOffsetForPosition(this.a, this.b);
        c2292761Ehz2.n = offsetForPosition;
        c2292761Ehz2.o = offsetForPosition;
        C2292761Ehz c2292761Ehz3 = this.c;
        c2292761Ehz3.y = true;
        c2292761Ehz3.requestDisallowInterceptTouchEvent(true);
        this.c.z = null;
    }

    public RunnableC2292781Ei1(C2292761Ehz c2292761Ehz, float f, float f2) {
        this.c = c2292761Ehz;
        this.a = f;
        this.b = f2;
    }
}
