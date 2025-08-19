package X;

import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.search.common.ECSearchHelper;
import com.ss.android.ugc.aweme.search.common.ECSearchViewModel;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;

/* renamed from: X.0YKI, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YKI {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Fragment fragment, SearchAggregateCommodity searchAggregateCommodity) {
        ECSearchParam eCSearchParam;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isEnterFromLiveWindowOrShopCard enterfrom ");
        ECSearchHelper eCSearchHelper = ECSearchHelper.LIZ;
        if (fragment != null) {
            fragment.getActivity();
        }
        ECSearchViewModel eCSearchViewModelLIZ = C0YJD.LIZ(C1174180gYH.LIZIZ());
        ECSearchParam eCSearchParam2 = null;
        if (eCSearchViewModelLIZ != null) {
            eCSearchParam = eCSearchViewModelLIZ.j;
        } else {
            eCSearchParam = null;
        }
        eCSearchHelper.getClass();
        sb.append(ECSearchHelper.LJ(eCSearchParam));
        StringBuilderCache.release(sb);
        if (fragment != null) {
            fragment.getActivity();
        }
        ECSearchViewModel eCSearchViewModelLIZ2 = C0YJD.LIZ(C1174180gYH.LIZIZ());
        if (eCSearchViewModelLIZ2 != null) {
            eCSearchParam2 = eCSearchViewModelLIZ2.j;
        }
        if (ECSearchHelper.LJ(eCSearchParam2) && searchAggregateCommodity != null) {
            String commonCardInfo = searchAggregateCommodity.getCommonCardInfo();
            if (commonCardInfo != null && commonCardInfo.equals("live_inner_shop")) {
                return true;
            }
            String commonCardInfo2 = searchAggregateCommodity.getCommonCardInfo();
            if (commonCardInfo2 != null && commonCardInfo2.equals("live_inner_window")) {
                return true;
            }
        }
        return false;
    }
}
