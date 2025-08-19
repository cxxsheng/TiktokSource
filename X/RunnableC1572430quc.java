package X;

import com.bytedance.ies.ugc.aweme.commercialize.ad.hybridinteraction.presenter.AdHybridInteractionPresenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0quc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class RunnableC1572430quc implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AdHybridInteractionPresenter a;

    @Override // java.lang.Runnable
    public final void run() {
        AdHybridInteractionPresenter adHybridInteractionPresenter = this.a;
        if (!adHybridInteractionPresenter.n && adHybridInteractionPresenter.k > 0) {
            long jX = adHybridInteractionPresenter.X();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showInteraction:: progress=");
            sb.append(jX);
            sb.append(", interactionShowSeconds=");
            sb.append(this.a.k);
            sb.append(": ");
            sb.append(hashCode());
            AdALogHelper.LIZIZ("AdHybridInteraction", StringBuilderCache.release(sb));
            if (jX == -1) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("showInteraction:: get progress error: ");
                sb2.append(hashCode());
                AdALogHelper.LIZIZ("AdHybridInteraction", StringBuilderCache.release(sb2));
                return;
            }
            AdHybridInteractionPresenter adHybridInteractionPresenter2 = this.a;
            long j = adHybridInteractionPresenter2.k * 1000;
            if (jX >= j) {
                adHybridInteractionPresenter2.b0("showInteractionRunnable");
                return;
            } else {
                adHybridInteractionPresenter2.j.postDelayed(this, j - jX);
                return;
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("showInteraction: already showed, return, ");
        sb3.append(hashCode());
        AdALogHelper.LIZIZ("AdHybridInteraction", StringBuilderCache.release(sb3));
    }

    public RunnableC1572430quc(AdHybridInteractionPresenter adHybridInteractionPresenter) {
        this.a = adHybridInteractionPresenter;
    }
}
