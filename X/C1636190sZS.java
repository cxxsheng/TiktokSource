package X;

import android.view.Choreographer;

/* renamed from: X.0sZS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1636190sZS {
    public long LIZ;
    public float LIZIZ;
    public final ChoreographerFrameCallbackC1636180sZR LIZJ = new Choreographer.FrameCallback() { // from class: X.0sZR
        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j) {
            C1636190sZS c1636190sZS = this.a;
            if (c1636190sZS.LIZ > 0) {
                c1636190sZS.LIZIZ = (j - r3) / 1000000;
            }
            c1636190sZS.LIZ = j;
            Choreographer.getInstance().postFrameCallback(this);
        }
    };
}
