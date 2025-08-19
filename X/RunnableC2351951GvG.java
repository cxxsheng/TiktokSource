package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1GvG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class RunnableC2351951GvG implements Runnable {
    public CallbackRunnable _d_p;
    public final Runnable a;
    public final InterfaceC2352011GvM b;
    public final long c;
    public final int d;

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable = this.a;
        if (runnable != null) {
            runnable.run();
        }
        InterfaceC2352011GvM interfaceC2352011GvM = this.b;
        if (interfaceC2352011GvM != null) {
            C2351991GvK c2351991GvK = (C2351991GvK) interfaceC2352011GvM;
            C2351961GvH c2351961GvH = c2351991GvK.LIZ.LIZIZ.get(Integer.valueOf(this.d));
            if (c2351961GvH != null) {
                c2351961GvH.LIZJ.remove(this);
            }
            c2351991GvK.LIZ.LIZLLL.LIZIZ();
        }
    }

    public RunnableC2351951GvG(int i, Runnable runnable, InterfaceC2352011GvM interfaceC2352011GvM, long j) {
        this.d = -1;
        this.d = i;
        this.a = runnable;
        this.b = interfaceC2352011GvM;
        this.c = j;
    }
}
