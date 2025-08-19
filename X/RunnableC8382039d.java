package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.antiaddiction.component.AntiAddictionComponent;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.039d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class RunnableC8382039d implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AntiAddictionComponent a;
    public final /* synthetic */ Aweme b;

    public RunnableC8382039d(AntiAddictionComponent antiAddictionComponent, Aweme aweme) {
        this.a = antiAddictionComponent;
        this.b = aweme;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String aid;
        IFeedDataContext iFeedDataContextFeedDataContext = this.a.a.feedDataContext();
        Aweme aweme = this.b;
        Integer numValueOf = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        C083V c083vLJIIJ = iFeedDataContextFeedDataContext.LJIIJ(aid, "none");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("deleteResult: ");
        if (c083vLJIIJ != null) {
            numValueOf = Integer.valueOf(c083vLJIIJ.LIZJ);
        }
        sb.append(numValueOf);
        CrashlyticsWrapper.log(4, "AntiAddiction_Test", StringBuilderCache.release(sb));
    }
}
