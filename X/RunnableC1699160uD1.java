package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.mix.component.FeedCompilationComponent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0uD1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class RunnableC1699160uD1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ FeedCompilationComponent a;
    public final /* synthetic */ C556810Lls b;
    public final /* synthetic */ long c;
    public final /* synthetic */ String d;

    public RunnableC1699160uD1(FeedCompilationComponent feedCompilationComponent, C556810Lls c556810Lls, long j, String str) {
        this.a = feedCompilationComponent;
        this.b = c556810Lls;
        this.c = j;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FeedCompilationComponent feedCompilationComponent = this.a;
        Aweme awemeIl1 = this.b.Il1(this.c + 1);
        String str = this.d;
        if (awemeIl1 != null) {
            feedCompilationComponent.LJLJI(awemeIl1, Boolean.FALSE, str);
        } else {
            feedCompilationComponent.LJLJI(feedCompilationComponent.getCurrentAweme(), null, str);
        }
    }
}
