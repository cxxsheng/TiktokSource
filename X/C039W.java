package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.common.pure_card.PureCardControllerComponent;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.039W, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C039W implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ PureCardControllerComponent a;
    public final /* synthetic */ Aweme b;

    public C039W(PureCardControllerComponent pureCardControllerComponent, Aweme aweme) {
        this.a = pureCardControllerComponent;
        this.b = aweme;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Integer numValueOf;
        C083V c083vLJIIJ = this.a.a.feedDataContext().LJIIJ(this.b.getAid(), "none");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("deleteResult: ");
        if (c083vLJIIJ != null) {
            numValueOf = Integer.valueOf(c083vLJIIJ.LIZJ);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        CrashlyticsWrapper.log(4, "PureCardController", StringBuilderCache.release(sb));
    }
}
