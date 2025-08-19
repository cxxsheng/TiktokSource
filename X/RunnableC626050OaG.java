package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0OaG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC626050OaG implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ boolean a;
    public final /* synthetic */ C625990OaA b;

    @Override // java.lang.Runnable
    public final void run() {
        C625990OaA c625990OaA = this.b;
        boolean z = c625990OaA.LJIIL;
        boolean z2 = this.a;
        if (z == z2) {
            return;
        }
        c625990OaA.LJIIL = z2;
        if (c625990OaA.LIZJ()) {
            this.b.LIZIZ.postDelayed(new Runnable() { // from class: X.0OaH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.b.LJ();
                }
            }, 1000L);
        }
    }

    public RunnableC626050OaG(C625990OaA c625990OaA, boolean z) {
        this.b = c625990OaA;
        this.a = z;
    }
}
