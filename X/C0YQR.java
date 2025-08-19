package X;

import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchIterationCodeSettings;

/* renamed from: X.0YQR, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YQR {
    public static int LIZ;

    public static boolean LIZ(MultiColumnViewModel multiColumnViewModel) {
        if (multiColumnViewModel != null && multiColumnViewModel.fl1().getValue() != null && 2 == multiColumnViewModel.fl1().getValue().LIZ) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(SearchCardUiInfo searchCardUiInfo, MultiColumnViewModel multiColumnViewModel) {
        if (!C0YOT.LIZ(searchCardUiInfo)) {
            return false;
        }
        if (!LIZ(multiColumnViewModel) && (SearchIterationCodeSettings.LIZIZ("fix_multi_colum_layout_case") || searchCardUiInfo == null || searchCardUiInfo.isWaterfallLayout() != 1)) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ(SearchMixFeed searchMixFeed, MultiColumnViewModel multiColumnViewModel) {
        SearchCardUiInfo cardUiInfo;
        if (searchMixFeed != null) {
            cardUiInfo = searchMixFeed.getCardUiInfo();
        } else {
            cardUiInfo = null;
        }
        if (C0YOT.LIZ(cardUiInfo) && LIZ(multiColumnViewModel)) {
            return true;
        }
        return false;
    }
}
