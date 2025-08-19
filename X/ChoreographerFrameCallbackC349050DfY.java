package X;

import android.view.Choreographer;

/* renamed from: X.0DfY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class ChoreographerFrameCallbackC349050DfY implements Choreographer.FrameCallback {
    public final /* synthetic */ C349120Dff a;

    public ChoreographerFrameCallbackC349050DfY(C349120Dff c349120Dff) {
        this.a = c349120Dff;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        C349120Dff c349120Dff = this.a;
        int i = c349120Dff.LIZJ + 1;
        c349120Dff.LIZJ = i;
        if (i >= c349120Dff.LIZ) {
            c349120Dff.LIZIZ.run();
        } else {
            Choreographer.getInstance().postFrameCallback(new ChoreographerFrameCallbackC349050DfY(c349120Dff));
        }
    }
}
