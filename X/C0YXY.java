package X;

import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.commercialize.model.SearchAdEggData;
import com.ss.android.ugc.aweme.discover.alading.SearchSpot;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YXY, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YXY {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LJ(C0YXZ item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.isLynx() && item.getSearchDynamicPatch() != null) {
            SearchDynamicPatch searchDynamicPatch = item.getSearchDynamicPatch();
            Intrinsics.checkNotNull(searchDynamicPatch);
            if (searchDynamicPatch.getFilteredInVideoDetail() != 1) {
                SearchDynamicPatch searchDynamicPatch2 = item.getSearchDynamicPatch();
                Intrinsics.checkNotNull(searchDynamicPatch2);
                if (searchDynamicPatch2.getDetailIndex() >= 0) {
                    SearchDynamicPatch searchDynamicPatch3 = item.getSearchDynamicPatch();
                    Intrinsics.checkNotNull(searchDynamicPatch3);
                    if (!CollectionUtils.isEmpty(searchDynamicPatch3.getAwemeList())) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static Aweme LIZ(C0YXZ item) {
        int detailIndex;
        Intrinsics.checkNotNullParameter(item, "item");
        if (!LJ(item) || item.getSearchDynamicPatch() == null) {
            return null;
        }
        SearchDynamicPatch searchDynamicPatch = item.getSearchDynamicPatch();
        Intrinsics.checkNotNull(searchDynamicPatch);
        int detailIndex2 = searchDynamicPatch.getDetailIndex();
        SearchDynamicPatch searchDynamicPatch2 = item.getSearchDynamicPatch();
        Intrinsics.checkNotNull(searchDynamicPatch2);
        if (detailIndex2 >= searchDynamicPatch2.getAwemeList().size()) {
            detailIndex = 0;
        } else {
            SearchDynamicPatch searchDynamicPatch3 = item.getSearchDynamicPatch();
            Intrinsics.checkNotNull(searchDynamicPatch3);
            detailIndex = searchDynamicPatch3.getDetailIndex();
        }
        SearchDynamicPatch searchDynamicPatch4 = item.getSearchDynamicPatch();
        Intrinsics.checkNotNull(searchDynamicPatch4);
        return searchDynamicPatch4.getAwemeList().get(detailIndex);
    }

    @JvmStatic
    public static final SearchAdEggData LIZIZ(C898510Z6o c898510Z6o) {
        SearchDynamicPatch searchDynamicPatch;
        SearchAdEggData searchAdEggData;
        Long displayType;
        CopyOnWriteArrayList<BusinessDataItem> businessData = c898510Z6o.getBusinessData();
        if (businessData != null) {
            Iterator<BusinessDataItem> it = businessData.iterator();
            while (it.hasNext()) {
                Object data = it.next().getData();
                if ((data instanceof DynamicCardData) && (searchDynamicPatch = (SearchDynamicPatch) data) != null && (searchAdEggData = searchDynamicPatch.searchAdEggData) != null && (displayType = searchAdEggData.getDisplayType()) != null && displayType.longValue() == 75 && searchAdEggData.getWidth() != null && searchAdEggData.getHeight() != null) {
                    return searchAdEggData;
                }
            }
        }
        return null;
    }

    public static boolean LIZLLL(Aweme aweme, C0YXZ c0yxz) {
        SearchDynamicPatch searchDynamicPatch;
        List<Aweme> awemeList;
        if (aweme != null && c0yxz != null && LJ(c0yxz) && (searchDynamicPatch = c0yxz.getSearchDynamicPatch()) != null && (awemeList = searchDynamicPatch.getAwemeList()) != null) {
            Iterator<Aweme> it = awemeList.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(it.next().getAid(), aweme.getAid())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean LIZJ(Aweme aweme, SearchMixFeed searchMixFeed) {
        List<Aweme> awemeCards;
        SearchSpot hotSpot;
        List<Aweme> awemeCards2;
        if (aweme != null && searchMixFeed != null && searchMixFeed.getFeedType() == 118 && searchMixFeed.getHotSpot() != null) {
            SearchSpot hotSpot2 = searchMixFeed.getHotSpot();
            if (hotSpot2 != null) {
                awemeCards = hotSpot2.getAwemeCards();
            } else {
                awemeCards = null;
            }
            if (!CollectionUtils.isEmpty(awemeCards) && (hotSpot = searchMixFeed.getHotSpot()) != null && (awemeCards2 = hotSpot.getAwemeCards()) != null) {
                Iterator<Aweme> it = awemeCards2.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(it.next().getAid(), aweme.getAid())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
