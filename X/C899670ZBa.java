package X;

import android.app.Activity;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.discover.presenter.prefetch.SearchFeedPrefetcher;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZBa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C899670ZBa {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(Activity activity, SearchResultParam searchResultParam) {
        Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
        if ((activity instanceof FragmentActivity) && activity != null) {
            searchResultParam.targetTab = "poi";
            SearchFeedPrefetcher.LIZ.LJII(LIZ((FragmentActivity) activity, searchResultParam), searchResultParam);
        }
    }

    public static String LIZ(FragmentActivity fragmentActivity, SearchResultParam searchResultParam) {
        C1178820gfl c1178820gfl;
        String searchFrom;
        Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
        if (C1168140gOX.LJIILJJIL(searchResultParam.getSearchEnterParam())) {
            searchFrom = searchResultParam.getSearchFrom();
            if (TextUtils.isEmpty(searchFrom)) {
                searchFrom = searchResultParam.getEnterMethod();
            }
        } else {
            SearchEnterParam searchEnterParam = searchResultParam.getSearchEnterParam();
            String targetTabName = null;
            if (searchEnterParam != null) {
                targetTabName = searchEnterParam.getTargetTabName();
            }
            if (Intrinsics.areEqual(targetTabName, "poi")) {
                String enterMethod = searchResultParam.getEnterMethod();
                if (enterMethod != null && enterMethod.length() != 0) {
                    searchFrom = searchResultParam.getEnterMethod();
                } else {
                    searchFrom = searchResultParam.getSearchFrom();
                }
                if (searchFrom == null) {
                }
                return "";
            }
            if (C1176270gbe.LIZJ) {
                if (fragmentActivity != null && (c1178820gfl = (C1178820gfl) ViewModelProviders.of(fragmentActivity).get(C1178820gfl.class)) != null && c1178820gfl.b) {
                    return "click_mall_filter";
                }
                if (!searchResultParam.isDirectJump()) {
                    return "click_more_general_list";
                }
            } else if (!searchResultParam.isDirectJump()) {
                return "switch_tab";
            }
            return "";
        }
        if (searchFrom == null) {
            return "";
        }
        return searchFrom;
    }
}
