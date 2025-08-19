package X;

import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchMultiColumnOptV1;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;

/* renamed from: X.0YQS, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YQS {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(FeedStructModel feedStructModel, MultiColumnViewModel multiColumnViewModel) {
        SearchMixFeed searchMixFeed;
        BusinessDataItem businessDataItem;
        Object data = null;
        if (feedStructModel != null && (businessDataItem = feedStructModel.getBusinessDataItem()) != null) {
            data = businessDataItem.getData();
        }
        if ((data instanceof SearchMixFeed) && (searchMixFeed = (SearchMixFeed) data) != null) {
            if (SearchMultiColumnOptV1.LIZ()) {
                return C0Y1F.LIZIZ(searchMixFeed.getCardUiInfo());
            }
            return C0YQR.LIZJ(searchMixFeed, multiColumnViewModel);
        }
        return false;
    }
}
