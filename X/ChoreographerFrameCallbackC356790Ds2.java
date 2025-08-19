package X;

import android.view.Choreographer;

/* renamed from: X.0Ds2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class ChoreographerFrameCallbackC356790Ds2 implements Choreographer.FrameCallback {
    public final /* synthetic */ C356800Ds3 a;
    public final /* synthetic */ C356770Ds0 b;

    public ChoreographerFrameCallbackC356790Ds2(C356800Ds3 c356800Ds3, C356770Ds0 c356770Ds0) {
        this.a = c356800Ds3;
        this.b = c356770Ds0;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        C356800Ds3 c356800Ds3 = this.a;
        int i = c356800Ds3.LIZJ + 1;
        c356800Ds3.LIZJ = i;
        if (i >= c356800Ds3.LIZ) {
            c356800Ds3.LIZIZ.run();
            return;
        }
        C356770Ds0 c356770Ds0 = this.b;
        c356770Ds0.getClass();
        Choreographer.getInstance().postFrameCallback(new ChoreographerFrameCallbackC356790Ds2(c356800Ds3, c356770Ds0));
    }
}
