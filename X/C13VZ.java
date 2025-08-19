package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.13VZ, reason: invalid class name */
/* loaded from: classes36.dex */
public class C13VZ implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C13VU a;

    @Override // java.lang.Runnable
    public final void run() {
        this.a.LJIIIIZZ.execute(new Runnable() { // from class: X.13Va
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C13VU c13vu = this.a.a;
                c13vu.LJIIIIZZ(c13vu.LJFF);
            }
        });
    }

    public C13VZ(C13VU c13vu) {
        this.a = c13vu;
    }
}
