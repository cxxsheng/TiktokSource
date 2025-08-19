package X;

import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;

/* renamed from: X.0Yjg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C886690Yjg {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(FeedStructModel feedStructModel) {
        Object data;
        BusinessDataItem businessDataItem;
        if (feedStructModel != null && (businessDataItem = feedStructModel.getBusinessDataItem()) != null) {
            data = businessDataItem.getData();
        } else {
            data = null;
        }
        if (data instanceof DynamicPatch) {
            return ((DynamicPatch) data).getOriginType();
        }
        if (data instanceof SearchMixFeed) {
            return ((SearchMixFeed) data).getOriginFeedType();
        }
        return 0;
    }
}
