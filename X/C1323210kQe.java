package X;

import Y.ACListenerS16S0101000_28;
import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.utils.AdDataUtilsServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStarAtlas;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kQe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1323210kQe extends FeedKtAsyncPresenter {
    public final String q = "star_atlas_url_redirect";

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        int reviewStatus;
        String string;
        String aid;
        AwemeStarAtlas starAtlasInfo;
        Intrinsics.checkNotNullParameter(view, "view");
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null && (starAtlasInfo = awemeLJJIJLIJ.getStarAtlasInfo()) != null) {
            reviewStatus = starAtlasInfo.getReviewStatus();
        } else {
            reviewStatus = -1;
        }
        String str = "";
        if (reviewStatus != 1) {
            if (reviewStatus != 2) {
                if (reviewStatus != 3) {
                    if (reviewStatus != 4) {
                        if (reviewStatus != 6) {
                            if (reviewStatus != 7) {
                                string = "";
                            } else {
                                string = getQContext().context().getString(R.string.__res_0x7f1185ac);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            }
                        } else {
                            string = getQContext().context().getString(R.string.__res_0x7f1185a8);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        }
                    } else {
                        string = getQContext().context().getString(R.string.__res_0x7f1185aa);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    }
                } else {
                    string = getQContext().context().getString(R.string.__res_0x7f1185bc);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                }
            } else {
                string = getQContext().context().getString(R.string.__res_0x7f1185be);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
        } else {
            string = getQContext().context().getString(R.string.__res_0x7f1185b3);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        getQuery().LJIIJ(R.id.yxp).LJJIII(string);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
        if (awemeLJJIJLIJ2 != null && (aid = awemeLJJIJLIJ2.getAid()) != null) {
            str = aid;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str);
        eventMapBuilderNewBuilder.appendParam("tag_label", AdDataUtilsServiceImpl.LJJ().LIZLLL(reviewStatus));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("starmap_bar_review_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomStarAtlasPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomStarAtlasPresenter", "onAsyncBind", "(Lcom/ss/android/ugc/aweme/kiwi/model/QModel;Landroid/view/View;)V", "0");
        getQuery().LJIIJ(R.id.ikn).LJFF(new ACListenerS16S0101000_28(this, reviewStatus, 0));
    }
}
