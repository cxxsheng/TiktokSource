package X;

import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.discover.absettings.LifeForceLightModeSetting;
import com.ss.android.ugc.aweme.discover.absettings.LifeSearchForceDisplayLightModeUiEnabled;
import com.ss.android.ugc.aweme.discover.absettings.PoiSearchStyleExpenrment;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.model.SearchRunInfoCache;
import com.ss.android.ugc.aweme.search.model.SearchTypeCache;
import com.ss.android.ugc.aweme.settings.SearchCommodityEntranceSceneSettings;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0gOX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1168140gOX {
    @JvmStatic
    public static String LIZ() throws JSONException {
        String str = C1164630gIs.g;
        if (str != null && str.length() != 0) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("aweme_ecom_search_refresh", C1164630gIs.g);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("pitaya_upload_info", jSONObject);
            return FormatExtensionKtKt.toJSONString(jSONObject2);
        }
        return "";
    }

    @JvmStatic
    public static boolean LIZIZ(SearchEnterParam searchEnterParam) {
        if (searchEnterParam != null) {
            return Intrinsics.areEqual(searchEnterParam.getEnterFromSecond(), "homepage_comment");
        }
        return false;
    }

    @JvmStatic
    public static boolean LJIIIIZZ(String str) {
        if (str != null) {
            return Intrinsics.areEqual(str, "experience_search");
        }
        return false;
    }

    @JvmStatic
    public static boolean LJIJ(Context context) {
        if ((context instanceof FragmentActivity) && context != null) {
            return context instanceof InterfaceC1168150gOY;
        }
        return false;
    }

    @Deprecated(message = "请调用电商接口", replaceWith = @ReplaceWith(expression = "CommodityMobHelper", imports = {}))
    @JvmStatic
    public static boolean LIZJ(Context context) {
        FragmentActivity fragmentActivity;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            return LIZLLL(((C1164630gIs) ViewModelProviders.of(fragmentActivity).get(C1164630gIs.class)).a);
        }
        return false;
    }

    @JvmStatic
    public static boolean LJI(Context context) {
        FragmentActivity fragmentActivity;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            return LJII(((C1164630gIs) ViewModelProviders.of(fragmentActivity).get(C1164630gIs.class)).a);
        }
        return false;
    }

    @JvmStatic
    public static boolean LJIIJ(Context context) {
        FragmentActivity fragmentActivity;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            return LJIIJJI(((C1164630gIs) ViewModelProviders.of(fragmentActivity).get(C1164630gIs.class)).a);
        }
        return false;
    }

    @JvmStatic
    public static boolean LJIILIIL(Context context) {
        FragmentActivity fragmentActivity;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            return LJIILJJIL(((C1164630gIs) ViewModelProviders.of(fragmentActivity).get(C1164630gIs.class)).a);
        }
        return false;
    }

    @JvmStatic
    public static C1164630gIs LJIJI(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return new C1164630gIs();
        }
        C1164630gIs c1164630gIs = (C1164630gIs) ViewModelProviders.of(fragmentActivity).get(C1164630gIs.class);
        if (c1164630gIs.a == null) {
            c1164630gIs.a = LJIJJLI(fragmentActivity);
        }
        return c1164630gIs;
    }

    @JvmStatic
    public static String LJIJJ(SearchEnterParam searchEnterParam) {
        String intermediatePageParams;
        if (searchEnterParam == null || (intermediatePageParams = searchEnterParam.getIntermediatePageParams()) == null || intermediatePageParams.length() <= 0) {
            return null;
        }
        return FormatExtensionKtKt.getString(C02JM.LIZ(intermediatePageParams), "empty_default_keyword");
    }

    @JvmStatic
    public static String LJIL(SearchEnterParam searchEnterParam) {
        String intermediatePageParams;
        if (searchEnterParam == null || (intermediatePageParams = searchEnterParam.getIntermediatePageParams()) == null || intermediatePageParams.length() <= 0) {
            return null;
        }
        return (String) ((LinkedHashMap) C02JM.LIZ(intermediatePageParams)).get("life_channel");
    }

    @JvmStatic
    public static boolean LJJIFFI(Context context) {
        FragmentActivity fragmentActivity;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            return LJJII(((C1164630gIs) ViewModelProviders.of(fragmentActivity).get(C1164630gIs.class)).a);
        }
        return false;
    }

    @Deprecated(message = "请调用电商接口", replaceWith = @ReplaceWith(expression = "CommodityMobHelper", imports = {}))
    @JvmStatic
    public static boolean LIZLLL(SearchEnterParam searchEnterParam) {
        String enterSearchFrom;
        String searchStyle;
        SearchTypeCache searchTypeCache;
        Boolean cTypeCommodityCenter;
        if (searchEnterParam != null) {
            if (SearchRunInfoCache.LIZ() && (cTypeCommodityCenter = searchEnterParam.getSearchTypeCache().getCTypeCommodityCenter()) != null) {
                return cTypeCommodityCenter.booleanValue();
            }
            enterSearchFrom = searchEnterParam.getEnterSearchFrom();
            searchStyle = searchEnterParam.getSearchStyle();
        } else {
            enterSearchFrom = null;
            searchStyle = null;
        }
        boolean zLJ = LJ(enterSearchFrom, searchStyle);
        if (SearchRunInfoCache.LIZ() && searchEnterParam != null && (searchTypeCache = searchEnterParam.getSearchTypeCache()) != null) {
            searchTypeCache.setCTypeCommodityCenter(Boolean.valueOf(zLJ));
        }
        return zLJ;
    }

    @Deprecated(message = "请调用电商接口", replaceWith = @ReplaceWith(expression = "CommodityMobHelper", imports = {}))
    @JvmStatic
    public static boolean LJFF(SearchResultParam searchResultParam) {
        SearchEnterParam searchEnterParam;
        String enterMethod = null;
        if (searchResultParam != null) {
            searchEnterParam = searchResultParam.getSearchEnterParam();
        } else {
            searchEnterParam = null;
        }
        if (LIZLLL(searchEnterParam)) {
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
    public static boolean LJII(SearchEnterParam searchEnterParam) {
        Boolean cTypeHangoutSearch;
        if (searchEnterParam != null) {
            if (SearchRunInfoCache.LIZ() && (cTypeHangoutSearch = searchEnterParam.getSearchTypeCache().getCTypeHangoutSearch()) != null) {
                return cTypeHangoutSearch.booleanValue();
            }
            boolean zLJIIIIZZ = LJIIIIZZ(searchEnterParam.getSearchStyle());
            if (SearchRunInfoCache.LIZ()) {
                searchEnterParam.getSearchTypeCache().setCTypeHangoutSearch(Boolean.valueOf(zLJIIIIZZ));
            }
            return zLJIIIIZZ;
        }
        return false;
    }

    @JvmStatic
    public static boolean LJIILJJIL(SearchEnterParam searchEnterParam) {
        String enterSearchFrom;
        Boolean cTypePoiLifeMallCenter;
        if (SearchRunInfoCache.LIZ() && searchEnterParam != null && (cTypePoiLifeMallCenter = searchEnterParam.getSearchTypeCache().getCTypePoiLifeMallCenter()) != null) {
            return cTypePoiLifeMallCenter.booleanValue();
        }
        String searchStyle = null;
        if (searchEnterParam != null) {
            enterSearchFrom = searchEnterParam.getEnterSearchFrom();
            searchStyle = searchEnterParam.getSearchStyle();
        } else {
            enterSearchFrom = null;
        }
        boolean zLJIILL = LJIILL(enterSearchFrom, searchStyle);
        if (SearchRunInfoCache.LIZ() && searchEnterParam != null) {
            searchEnterParam.getSearchTypeCache().setCTypePoiLifeMallCenter(Boolean.valueOf(zLJIILL));
        }
        return zLJIILL;
    }

    @JvmStatic
    public static boolean LJIILLIIL(SearchEnterParam searchEnterParam) {
        String enterSearchFrom;
        String searchStyle = null;
        if (searchEnterParam != null) {
            enterSearchFrom = searchEnterParam.getEnterSearchFrom();
            searchStyle = searchEnterParam.getSearchStyle();
        } else {
            enterSearchFrom = null;
        }
        if (LJIILL(enterSearchFrom, searchStyle) && Intrinsics.areEqual(LJIL(searchEnterParam), "hotel")) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static SearchEnterParam LJIJJLI(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return null;
        }
        SearchEnterParam searchEnterParam = (SearchEnterParam) ((LinkedHashMap) C1164630gIs.f).get(Integer.valueOf(fragmentActivity.hashCode()));
        if (searchEnterParam != null) {
            return searchEnterParam;
        }
        return ((C1164630gIs) ViewModelProviders.of(fragmentActivity).get(C1164630gIs.class)).a;
    }

    @JvmStatic
    public static boolean LJJI(SearchEnterParam searchEnterParam) {
        String intermediatePageParams;
        if (searchEnterParam != null) {
            intermediatePageParams = searchEnterParam.getIntermediatePageParams();
        } else {
            intermediatePageParams = null;
        }
        if (intermediatePageParams == null || intermediatePageParams.length() <= 0) {
            return false;
        }
        return Intrinsics.areEqual(((LinkedHashMap) C02JM.LIZ(intermediatePageParams)).get("is_get_word_mode"), ProfileManager.VERSION);
    }

    @JvmStatic
    public static boolean LJJII(SearchEnterParam searchEnterParam) {
        String enterSearchFrom;
        if (!LJIILJJIL(searchEnterParam) || ((Number) LifeSearchForceDisplayLightModeUiEnabled.LIZ.getValue()).intValue() != 1) {
            return false;
        }
        ArrayList<String> arrayList = LifeForceLightModeSetting.LIZ;
        if (searchEnterParam == null || (enterSearchFrom = searchEnterParam.getEnterSearchFrom()) == null || enterSearchFrom.length() == 0 || !((ArrayList) LifeForceLightModeSetting.LIZJ.getValue()).contains(enterSearchFrom)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static boolean LJIIIZ(SearchEnterParam searchEnterParam) {
        Boolean cTypeMyUserProfileCenter;
        boolean z = false;
        if (searchEnterParam == null) {
            return false;
        }
        if (SearchRunInfoCache.LIZ() && (cTypeMyUserProfileCenter = searchEnterParam.getSearchTypeCache().getCTypeMyUserProfileCenter()) != null) {
            return cTypeMyUserProfileCenter.booleanValue();
        }
        if ((TextUtils.equals(searchEnterParam.getEnterSearchFrom(), "others_homepage") || TextUtils.equals(searchEnterParam.getEnterSearchFrom(), "douyinsearch_homepage_my_tab")) && AccountProxyService.userService().isMe(searchEnterParam.getAuthorId()) && Intrinsics.areEqual(searchEnterParam.getSearchStyle(), "user_profile")) {
            z = true;
        }
        if (SearchRunInfoCache.LIZ()) {
            searchEnterParam.getSearchTypeCache().setCTypeMyUserProfileCenter(Boolean.valueOf(z));
        }
        return z;
    }

    @JvmStatic
    public static boolean LJIIJJI(SearchEnterParam searchEnterParam) {
        Boolean cTypeNormalSearch;
        boolean z = false;
        if (searchEnterParam != null) {
            if (SearchRunInfoCache.LIZ() && (cTypeNormalSearch = searchEnterParam.getSearchTypeCache().getCTypeNormalSearch()) != null) {
                return cTypeNormalSearch.booleanValue();
            }
            if (!LJIILJJIL(searchEnterParam) && !LJIIIZ(searchEnterParam) && !LJIIL(searchEnterParam) && !LIZLLL(searchEnterParam) && !LJIIZILJ(searchEnterParam) && !LJII(searchEnterParam)) {
                z = true;
            }
            if (SearchRunInfoCache.LIZ()) {
                searchEnterParam.getSearchTypeCache().setCTypeNormalSearch(Boolean.valueOf(z));
            }
        }
        return z;
    }

    @JvmStatic
    public static boolean LJIIL(SearchEnterParam searchEnterParam) {
        Boolean cTypeOtherUserProfileCenter;
        boolean z = false;
        if (searchEnterParam == null) {
            return false;
        }
        if (SearchRunInfoCache.LIZ() && (cTypeOtherUserProfileCenter = searchEnterParam.getSearchTypeCache().getCTypeOtherUserProfileCenter()) != null) {
            return cTypeOtherUserProfileCenter.booleanValue();
        }
        if (TextUtils.equals(searchEnterParam.getEnterSearchFrom(), "others_homepage") && !AccountProxyService.userService().isMe(searchEnterParam.getAuthorId()) && Intrinsics.areEqual(searchEnterParam.getSearchStyle(), "user_profile")) {
            z = true;
        }
        if (SearchRunInfoCache.LIZ()) {
            searchEnterParam.getSearchTypeCache().setCTypeOtherUserProfileCenter(Boolean.valueOf(z));
        }
        return z;
    }

    @JvmStatic
    public static boolean LJIIZILJ(SearchEnterParam searchEnterParam) {
        Boolean cTypeViewedHistorySearch;
        boolean z = false;
        if (searchEnterParam != null) {
            if (SearchRunInfoCache.LIZ() && (cTypeViewedHistorySearch = searchEnterParam.getSearchTypeCache().getCTypeViewedHistorySearch()) != null) {
                return cTypeViewedHistorySearch.booleanValue();
            }
            if (Intrinsics.areEqual(searchEnterParam.getEnterSearchFrom(), "personal_homepage") && Intrinsics.areEqual(searchEnterParam.getSearchStyle(), "history")) {
                z = true;
            }
            if (SearchRunInfoCache.LIZ()) {
                searchEnterParam.getSearchTypeCache().setCTypeViewedHistorySearch(Boolean.valueOf(z));
            }
        }
        return z;
    }

    @JvmStatic
    public static String LJJ(Context context) {
        FragmentActivity fragmentActivity;
        SearchEnterParam searchEnterParam;
        if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null || (searchEnterParam = ((C1164630gIs) ViewModelProviders.of(fragmentActivity).get(C1164630gIs.class)).a) == null) {
            return null;
        }
        if (LIZLLL(searchEnterParam)) {
            return "commodity_center";
        }
        if (LJIILJJIL(searchEnterParam)) {
            return "life_mall_search";
        }
        if (LJII(searchEnterParam)) {
            return "experience_search";
        }
        if (searchEnterParam.isPersonalSearch()) {
            return "user_profile";
        }
        if (LJIIZILJ(searchEnterParam)) {
            return "history";
        }
        if (Intrinsics.areEqual(searchEnterParam.getEnterSearchFrom(), "homepage_fresh")) {
            return "nearby_search";
        }
        return LiveAudienceAvatarConfig.DEFAULT;
    }

    @Deprecated(message = "请调用电商接口", replaceWith = @ReplaceWith(expression = "CommodityMobHelper", imports = {}))
    @JvmStatic
    public static boolean LJ(String str, String str2) {
        Set set = (Set) SearchCommodityEntranceSceneSettings.LIZIZ.getValue();
        if ((set == null || !CollectionsKt___CollectionsKt.contains(set, str)) && !Intrinsics.areEqual(str, "search_order_center") && !Intrinsics.areEqual(str, "search_good_things") && !Intrinsics.areEqual(str, "xtab_homepage_video") && !Intrinsics.areEqual(str2, "commodity_center") && !Intrinsics.areEqual(str, "search_product_detail") && !Intrinsics.areEqual(str, "order_center_video") && !Intrinsics.areEqual(str, "hot_search_ecom_full_board") && !Intrinsics.areEqual(str2, "live_commerce_search")) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static boolean LJIILL(String str, String str2) {
        if (str == null) {
            return false;
        }
        int iIntValue = ((Number) PoiSearchStyleExpenrment.LIZ.getValue()).intValue();
        if (iIntValue == 1) {
            if (!Intrinsics.areEqual(str2, "life_mall_search")) {
                if (str2 != null) {
                    return false;
                }
                if (!Intrinsics.areEqual(str, "life_mall_channel") && !Intrinsics.areEqual(str, "life_mall_channel_search") && !Intrinsics.areEqual(str, "poi_page")) {
                    return false;
                }
            }
            return true;
        }
        if (iIntValue == 2) {
            if (!Intrinsics.areEqual(str2, "life_mall_search")) {
                if (str2 != null) {
                    return false;
                }
                if (!Intrinsics.areEqual(str, "life_mall_channel") && !Intrinsics.areEqual(str, "life_mall_channel_search")) {
                    return false;
                }
            }
            return true;
        }
        if (!Intrinsics.areEqual(str, "life_mall_channel") && !Intrinsics.areEqual(str, "life_mall_channel_search") && !Intrinsics.areEqual(str, "poi_page") && !Intrinsics.areEqual(str2, "life_mall_search")) {
            return false;
        }
        return true;
    }
}
