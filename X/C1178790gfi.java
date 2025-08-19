package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.settings.SearchCommodityEntranceSceneSettings;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gfi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1178790gfi {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final String LJFF(Context context) {
        return C0YNF.LIZLLL(context);
    }

    @JvmStatic
    public static final boolean LJ(Context context) {
        if ((context instanceof FragmentActivity) && context != null) {
            return context instanceof InterfaceC1168150gOY;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZ(Context context) {
        SearchEnterParam searchEnterParamLJJJZ;
        ISearchBusinessService iSearchBusinessService = (ISearchBusinessService) ServiceManagerExt.getOrNull(ISearchBusinessService.class);
        if (iSearchBusinessService != null) {
            searchEnterParamLJJJZ = iSearchBusinessService.LJJJZ(context);
        } else {
            searchEnterParamLJJJZ = null;
        }
        return LIZIZ(searchEnterParamLJJJZ);
    }

    @JvmStatic
    public static final boolean LIZJ(SearchResultParam searchResultParam) {
        SearchEnterParam searchEnterParam;
        String enterMethod = null;
        if (searchResultParam != null) {
            searchEnterParam = searchResultParam.getSearchEnterParam();
        } else {
            searchEnterParam = null;
        }
        if (LIZIZ(searchEnterParam)) {
            if (searchResultParam != null) {
                enterMethod = searchResultParam.getEnterMethod();
            }
            if (Intrinsics.areEqual(enterMethod, "search_order_center_second_floor_recom")) {
                return true;
            }
            return false;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZLLL(Context context) {
        SearchEnterParam searchEnterParamLJJJZ;
        ISearchBusinessService iSearchBusinessService = (ISearchBusinessService) ServiceManagerExt.getOrNull(ISearchBusinessService.class);
        if (iSearchBusinessService != null && (searchEnterParamLJJJZ = iSearchBusinessService.LJJJZ(context)) != null && searchEnterParamLJJJZ.isHalfScreenPhotoSearch()) {
            return true;
        }
        if (!(context instanceof FragmentActivity) || context == null) {
            return false;
        }
        if ((context instanceof InterfaceC1178950gfy) || (context instanceof InterfaceC1178960gfz) || LJ(context)) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZIZ(SearchEnterParam searchEnterParam) {
        String enterSearchFrom;
        String searchStyle;
        if (searchEnterParam != null) {
            enterSearchFrom = searchEnterParam.getEnterSearchFrom();
            searchStyle = searchEnterParam.getSearchStyle();
        } else {
            enterSearchFrom = null;
            searchStyle = null;
        }
        Set set = (Set) SearchCommodityEntranceSceneSettings.LIZIZ.getValue();
        if ((set == null || !CollectionsKt___CollectionsKt.contains(set, enterSearchFrom)) && !Intrinsics.areEqual(enterSearchFrom, "search_order_center") && !Intrinsics.areEqual(enterSearchFrom, "search_good_things") && !Intrinsics.areEqual(enterSearchFrom, "xtab_homepage_video") && !Intrinsics.areEqual(searchStyle, "commodity_center") && !Intrinsics.areEqual(enterSearchFrom, "search_product_detail") && !Intrinsics.areEqual(enterSearchFrom, "order_center_video") && !Intrinsics.areEqual(enterSearchFrom, "hot_search_ecom_full_board") && !Intrinsics.areEqual(searchStyle, "live_commerce_search")) {
            return false;
        }
        return true;
    }
}
