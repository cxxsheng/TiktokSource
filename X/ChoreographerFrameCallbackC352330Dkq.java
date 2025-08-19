package X;

import android.view.Choreographer;

/* renamed from: X.0Dkq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class ChoreographerFrameCallbackC352330Dkq implements Choreographer.FrameCallback {
    public final /* synthetic */ C352340Dkr a;
    public final /* synthetic */ C352320Dkp b;

    public ChoreographerFrameCallbackC352330Dkq(C352340Dkr c352340Dkr, C352320Dkp c352320Dkp) {
        this.a = c352340Dkr;
        this.b = c352320Dkp;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        C352340Dkr c352340Dkr = this.a;
        int i = c352340Dkr.LIZJ + 1;
        c352340Dkr.LIZJ = i;
        if (i >= c352340Dkr.LIZ) {
            c352340Dkr.LIZIZ.run();
            return;
        }
        C352320Dkp c352320Dkp = this.b;
        c352320Dkp.getClass();
        Choreographer.getInstance().postFrameCallback(new ChoreographerFrameCallbackC352330Dkq(c352340Dkr, c352320Dkp));
    }
}
