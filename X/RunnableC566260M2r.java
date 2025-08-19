package X;

import com.ss.android.ugc.aweme.detail.extensions.ui.DetailAwemeQModel;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0M2r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC566260M2r implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ DetailFeedUIAbility a;
    public final /* synthetic */ Aweme b;
    public final /* synthetic */ Aweme c;

    public RunnableC566260M2r(DetailFeedUIAbility detailFeedUIAbility, Aweme aweme, Aweme aweme2) {
        this.a = detailFeedUIAbility;
        this.b = aweme;
        this.c = aweme2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DetailFeedUIAbility detailFeedUIAbility = this.a;
        detailFeedUIAbility.h.bind(DetailFeedUIAbility.DetailFeedRootUIModule.class, new DetailAwemeQModel(this.b, this.c, detailFeedUIAbility.b.LJJIL().getEventType()));
    }
}
