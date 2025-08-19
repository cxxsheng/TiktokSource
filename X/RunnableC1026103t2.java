package X;

import com.ss.android.ugc.aweme.ug_common.flip.FlipNumberNormalView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.03t2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class RunnableC1026103t2 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ FlipNumberNormalView a;
    public final /* synthetic */ float b;
    public final /* synthetic */ int c;

    public RunnableC1026103t2(FlipNumberNormalView flipNumberNormalView, float f, int i) {
        this.a = flipNumberNormalView;
        this.b = f;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.LJ();
        this.a.LIZJ(this.c, 0.0f, this.b, false);
        this.a.LIZLLL(this.c, 0.0f, this.b, false);
    }
}
