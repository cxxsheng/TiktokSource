package X;

import com.bytedance.ies.ugc.aweme.commercialize.ad.hybridinteraction.presenter.AdHybridInteractionPresenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0qud, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class RunnableC1572440qud implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AdHybridInteractionPresenter a;

    @Override // java.lang.Runnable
    public final void run() {
        long jX = this.a.X();
        if (0 <= jX && jX < 1000) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onReplay: progress is ");
            sb.append(jX);
            sb.append(", ");
            sb.append(hashCode());
            AdALogHelper.LIZIZ("AdHybridInteraction", StringBuilderCache.release(sb));
            this.a.a0();
            return;
        }
        this.a.j.postDelayed(this, 100L);
    }

    public RunnableC1572440qud(AdHybridInteractionPresenter adHybridInteractionPresenter) {
        this.a = adHybridInteractionPresenter;
    }
}
