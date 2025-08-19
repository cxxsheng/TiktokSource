package X;

import com.ss.android.ugc.aweme.ug_common.flip.FlipNumberNormalView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.03t1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class RunnableC1026003t1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ FlipNumberNormalView a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ int d;

    public RunnableC1026003t1(FlipNumberNormalView flipNumberNormalView, float f, float f2, int i) {
        this.a = flipNumberNormalView;
        this.b = f;
        this.c = f2;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.LJ();
        this.a.LIZJ(this.d, this.b, this.c, true);
        this.a.LIZLLL(this.d, this.b, this.c, true);
    }
}
