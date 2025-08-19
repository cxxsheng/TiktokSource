package X;

import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.model.Data;
import com.ss.android.ugc.aweme.discover.model.KYAladdinSearchInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.model.card.ISearchData;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YY4, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YY4 {
    public static final /* synthetic */ int LIZ = 0;

    public static Data LIZIZ(Object obj) {
        if (obj instanceof SearchMixFeed) {
            return ((SearchMixFeed) obj).getData();
        }
        if (obj instanceof DynamicCardData) {
            return ((DynamicPatch) obj).getData();
        }
        return null;
    }

    public static ISearchData LIZJ(FeedStructModel feedStructModel) {
        Object data;
        BusinessDataItem businessDataItem;
        if (feedStructModel != null && (businessDataItem = feedStructModel.getBusinessDataItem()) != null) {
            data = businessDataItem.getData();
        } else {
            data = null;
        }
        if (!(data instanceof ISearchData)) {
            return null;
        }
        return (ISearchData) data;
    }

    public static Aweme LIZ(Object obj) {
        String strLIZ;
        C887790YlS searchCardInfo;
        KYAladdinSearchInfo kYAladdinSearchInfoLJI;
        if (obj instanceof SearchMixFeed) {
            SearchMixFeed searchMixFeed = (SearchMixFeed) obj;
            if (searchMixFeed.getAweme() != null) {
                return searchMixFeed.getAweme();
            }
            C887790YlS searchCardInfo2 = searchMixFeed.getSearchCardInfo();
            if (searchCardInfo2 != null) {
                strLIZ = searchCardInfo2.LIZ();
            } else {
                strLIZ = null;
            }
            if (!Intrinsics.areEqual(strLIZ, "ky_album_info_card") || (searchCardInfo = searchMixFeed.getSearchCardInfo()) == null || (kYAladdinSearchInfoLJI = searchCardInfo.LJI()) == null) {
                return null;
            }
            return kYAladdinSearchInfoLJI.LIZ();
        }
        if (!(obj instanceof DynamicCardData)) {
            return null;
        }
        return C0YXY.LIZ((C0YXZ) obj);
    }
}
