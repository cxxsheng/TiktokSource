package X;

import android.view.Choreographer;

/* renamed from: X.1E7X, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1E7X extends C1E7W implements Choreographer.FrameCallback {
    public final Choreographer i;

    @Override // X.C1E7W
    public final void LIZIZ() {
        this.i.removeFrameCallback(this);
    }

    @Override // X.C1E7W
    public final void LIZJ() {
        this.i.postFrameCallback(this);
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        LIZ(j / 1000000);
    }

    public C1E7X(C1E7V c1e7v, int i, int i2) {
        super(c1e7v, i, i2);
        this.i = Choreographer.getInstance();
    }
}
