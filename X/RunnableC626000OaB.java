package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0OaB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC626000OaB implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ boolean a;
    public final /* synthetic */ int b;
    public final /* synthetic */ C625990OaA c;

    @Override // java.lang.Runnable
    public final void run() {
        C625990OaA c625990OaA = this.c;
        int i = c625990OaA.LJIIIIZZ;
        boolean z = this.a;
        if (z) {
            int i2 = this.b;
            if (i2 != 2) {
                if (i2 != 3) {
                    c625990OaA.LJIIIIZZ = 0;
                } else {
                    c625990OaA.LJIIIIZZ = 9;
                    c625990OaA.LIZLLL(z);
                }
            } else {
                c625990OaA.LJIIIIZZ = 8;
                c625990OaA.LIZLLL(z);
            }
        } else {
            c625990OaA.LJIIIIZZ = 0;
            c625990OaA.LIZLLL(z);
        }
        C625990OaA c625990OaA2 = this.c;
        if (i != c625990OaA2.LJIIIIZZ) {
            c625990OaA2.LIZIZ.postDelayed(new Runnable() { // from class: X.0OaE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.c.LJFF();
                }
            }, 1000L);
        }
    }

    public RunnableC626000OaB(C625990OaA c625990OaA, boolean z, int i) {
        this.c = c625990OaA;
        this.a = z;
        this.b = i;
    }
}
