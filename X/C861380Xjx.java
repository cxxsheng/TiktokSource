package X;

import Y.AObjectS159S0100000_21;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.flowfeed.vh.quick.FeedBottomVideoGroupModuleForSearch;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xjx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C861380Xjx extends AbstractC864200XoV {
    public QUIManager i;
    public final AObjectS159S0100000_21 j = new AObjectS159S0100000_21(this, 113);

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void X() {
        QLiveData<C860980XjJ> qLiveData;
        super.X();
        C865370XqO c865370XqOU = U();
        if (c865370XqOU != null && (qLiveData = c865370XqOU.g) != null) {
            qLiveData.observe(getQContext().lifecycleOwner(), this.j);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(SearchCardParams model) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(model, "model");
        if (this.i == null) {
            QUIManager qUIManager = new QUIManager();
            FeedBottomVideoGroupModuleForSearch feedBottomVideoGroupModuleForSearch = new FeedBottomVideoGroupModuleForSearch(null);
            Context context = getView().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            qUIManager.init(feedBottomVideoGroupModuleForSearch, context);
            View view = getView();
            if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
                viewGroup.addView(qUIManager.rootView());
            }
            this.i = qUIManager;
        }
        QUIManager qUIManager2 = this.i;
        if (qUIManager2 != null) {
            VideoItemParams videoItemParams = new VideoItemParams();
            videoItemParams.LJLIIIL(model.getEventType());
            videoItemParams.LJJLIIIJJI(model.f8617m);
            videoItemParams.isInFlowFeed = true;
            qUIManager2.bind(FeedBottomVideoGroupModuleForSearch.class, videoItemParams);
        }
    }
}
