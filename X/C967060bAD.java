package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.discover.absettings.SearchCommodityGradientBgDisabledMap;
import kotlin.collections.ArraysKt___ArraysKt;

@ABKey("ecom_search_gradient_bg_color_disable_map")
/* renamed from: X.0bAD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967060bAD {

    @Group(isDefault = true, value = "默认值")
    public static final SearchCommodityGradientBgDisabledMap LIZ = new SearchCommodityGradientBgDisabledMap(null, null);

    public static boolean LIZ(String str, String str2) {
        ABManager aBManager = ABManager.getInstance();
        SearchCommodityGradientBgDisabledMap searchCommodityGradientBgDisabledMap = LIZ;
        SearchCommodityGradientBgDisabledMap searchCommodityGradientBgDisabledMap2 = (SearchCommodityGradientBgDisabledMap) aBManager.getValueSafely(true, "ecom_search_gradient_bg_color_disable_map", 31744, SearchCommodityGradientBgDisabledMap.class, searchCommodityGradientBgDisabledMap);
        if (searchCommodityGradientBgDisabledMap2 != null) {
            searchCommodityGradientBgDisabledMap = searchCommodityGradientBgDisabledMap2;
        }
        String[] disabledScenes = searchCommodityGradientBgDisabledMap.getDisabledScenes();
        if (disabledScenes != null && ArraysKt___ArraysKt.contains(disabledScenes, str)) {
            return true;
        }
        String[] disabledTabs = searchCommodityGradientBgDisabledMap.getDisabledTabs();
        if (disabledTabs != null && ArraysKt___ArraysKt.contains(disabledTabs, str2)) {
            return true;
        }
        return false;
    }
}
