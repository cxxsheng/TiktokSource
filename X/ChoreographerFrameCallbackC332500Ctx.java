package X;

import android.view.Choreographer;

/* renamed from: X.0Ctx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class ChoreographerFrameCallbackC332500Ctx implements Choreographer.FrameCallback {
    public final /* synthetic */ C332520Ctz a;

    public ChoreographerFrameCallbackC332500Ctx(C332520Ctz c332520Ctz) {
        this.a = c332520Ctz;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        C332520Ctz c332520Ctz = this.a;
        int i = c332520Ctz.LIZJ + 1;
        c332520Ctz.LIZJ = i;
        if (i >= c332520Ctz.LIZ) {
            c332520Ctz.LIZIZ.run();
        } else {
            Choreographer.getInstance().postFrameCallback(new ChoreographerFrameCallbackC332500Ctx(c332520Ctz));
        }
    }
}
