package X;

import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.model.SearchOperationInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YmJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C888320YmJ {
    public static final boolean LIZ(SearchMixFeed data) {
        SearchOperationInfo searchOperationInfoLJIIJJI;
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.getSearchCardInfo() != null) {
            C887790YlS searchCardInfo = data.getSearchCardInfo();
            SearchOperationInfo searchOperationInfoLJIIJJI2 = null;
            if (searchCardInfo != null && searchCardInfo.LJIIJJI() != null) {
                C887790YlS searchCardInfo2 = data.getSearchCardInfo();
                if (searchCardInfo2 != null) {
                    searchOperationInfoLJIIJJI = searchCardInfo2.LJIIJJI();
                } else {
                    searchOperationInfoLJIIJJI = null;
                }
                Intrinsics.checkNotNull(searchOperationInfoLJIIJJI);
                if (searchOperationInfoLJIIJJI.getOperation() != null) {
                    C887790YlS searchCardInfo3 = data.getSearchCardInfo();
                    if (searchCardInfo3 != null) {
                        searchOperationInfoLJIIJJI2 = searchCardInfo3.LJIIJJI();
                    }
                    Intrinsics.checkNotNull(searchOperationInfoLJIIJJI2);
                    if (searchOperationInfoLJIIJJI2.getAwemeList() == null) {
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
}
