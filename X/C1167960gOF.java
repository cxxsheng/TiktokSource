package X;

import com.ss.android.ugc.aweme.discover.commodity.helper.ECSearchIntermediateHelper;
import com.ss.android.ugc.aweme.discover.commodity.settings.CommodityIntermediateContainerSettingsHistory;
import com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService;
import com.ss.android.ugc.aweme.search.ecommerce.api.middlepage.IEcMiddlePageBffManager;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gOF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1167960gOF {
    public static void LIZ(SearchEnterParam searchEnterParam, IEcMiddlePageBffManager manager) {
        FeedModel feedModelLIZIZ;
        Intrinsics.checkNotNullParameter(searchEnterParam, "searchEnterParam");
        Intrinsics.checkNotNullParameter(manager, "manager");
        ICommodityBusinessService.LIZ.getClass();
        ICommodityBusinessService iCommodityBusinessServiceLIZ = C877770YOu.LIZ();
        if (iCommodityBusinessServiceLIZ == null || (feedModelLIZIZ = iCommodityBusinessServiceLIZ.LJJ()) == null) {
            feedModelLIZIZ = ECSearchIntermediateHelper.LIZIZ();
        }
        manager.prefetchMiddlePageBff(ECSearchIntermediateHelper.LIZ(null, feedModelLIZIZ, searchEnterParam, CommodityIntermediateContainerSettingsHistory.LIZJ, 10, null));
    }
}
