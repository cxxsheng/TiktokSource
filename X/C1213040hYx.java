package X;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.rank.SearchGeneralOutFeedRerankDepend;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hYx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1213040hYx extends C1213060hYz {
    public final FeedStructModel LIZJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1213040hYx(FeedStructModel target, FeedStructModel preItem) {
        super(SearchGeneralOutFeedRerankDepend.ActionType.ADD, target);
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(preItem, "preItem");
        this.LIZJ = preItem;
    }
}
