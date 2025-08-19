package X;

import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YlR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C887780YlR {
    @JvmStatic
    public static final int LIZ(SearchMixFeed searchMixFeed) {
        Intrinsics.checkNotNullParameter(searchMixFeed, "searchMixFeed");
        if (searchMixFeed.isLynx()) {
            SearchDynamicPatch dynamicPatch = searchMixFeed.getDynamicPatch();
            if (dynamicPatch != null) {
                return dynamicPatch.getOriginType();
            }
            return searchMixFeed.getOriginFeedType();
        }
        if (searchMixFeed.getFeedType() == 998) {
            C887790YlS searchCardInfo = searchMixFeed.getSearchCardInfo();
            if (searchCardInfo == null) {
                return -1;
            }
            if (searchCardInfo.LJIIL() != null) {
                return 154;
            }
            if (searchCardInfo.LJIIJJI() != null) {
                return 155;
            }
            if (searchCardInfo.LJIIJ() == null) {
                return -1;
            }
            return 156;
        }
        return searchMixFeed.getOriginFeedType();
    }
}
