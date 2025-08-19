package X;

import com.ss.android.ugc.aweme.mix.component.FeedCompilationComponent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0uD2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class RunnableC1699170uD2 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ FeedCompilationComponent a;
    public final /* synthetic */ C556810Lls b;
    public final /* synthetic */ long c;

    public RunnableC1699170uD2(FeedCompilationComponent feedCompilationComponent, C556810Lls c556810Lls, long j) {
        this.a = feedCompilationComponent;
        this.b = c556810Lls;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.LJLIL(this.b.Il1(this.c + 1));
    }
}
