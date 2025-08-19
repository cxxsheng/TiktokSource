package X;

import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.window.shop.home.ECWindowParam;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0NjE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C606130NjE {
    public static final /* synthetic */ int LIZ = 0;

    public static Map LIZJ(Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value == null) {
                value = "";
            }
            linkedHashMap.put(key, value);
        }
        return linkedHashMap;
    }

    public static String LIZ(ECWindowParam storeParam, JSONObject jSONObject) {
        HashMap<String, String> mapLJ;
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        Pair[] pairArr = new Pair[13];
        pairArr[0] = TuplesKt.to("store_source_method", storeParam.getStoreSourceMethod());
        pairArr[1] = TuplesKt.to("store_source_page", storeParam.getStoreSourcePage());
        pairArr[2] = TuplesKt.to("store_group_type", storeParam.getStoreGroupType());
        pairArr[3] = TuplesKt.to("store_type", "window");
        pairArr[4] = TuplesKt.to("temp_id", storeParam.getTempId());
        pairArr[5] = TuplesKt.to("search_params", storeParam.getSearchParams());
        pairArr[6] = TuplesKt.to("is_enter_preview", "0");
        pairArr[7] = TuplesKt.to("enter_from", storeParam.getEnterFrom());
        pairArr[8] = TuplesKt.to("enter_from_shop_id", storeParam.getAuthorId());
        pairArr[9] = TuplesKt.to("enter_from_author_id", storeParam.getAuthorId());
        pairArr[10] = TuplesKt.to("base_params", LIZJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("author_id", storeParam.getAuthorId()))));
        if (jSONObject != null) {
            mapLJ = C608470Nn0.LJ(jSONObject);
        } else {
            mapLJ = null;
        }
        pairArr[11] = TuplesKt.to("entrance_info", mapLJ);
        pairArr[12] = TuplesKt.to("entrance_location", storeParam.getEntranceLocation());
        Map mutableMap = MapsKt__MapsKt.toMutableMap(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("track_context", LIZJ(MapsKt__MapsKt.mutableMapOf(pairArr)))));
        mutableMap.put("screenWidth", Integer.valueOf(UIUtils.px2dip(ECAppInfoService.INSTANCE.getApplicationContext(), UIUtils.getScreenWidth(r1))));
        mutableMap.put("ecom_window_ssr", 1);
        return ECHybridGsonUtilKt.toJSONString(mutableMap);
    }

    public static Map LIZIZ(ECWindowViewModel shopViewModel, String str, Integer num) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(shopViewModel, "shopViewModel");
        ECWindowParam eCWindowParam = shopViewModel.i;
        Pair[] pairArr = new Pair[14];
        pairArr[0] = TuplesKt.to("store_source_method", eCWindowParam.getStoreSourceMethod());
        pairArr[1] = TuplesKt.to("store_source_page", eCWindowParam.getStoreSourcePage());
        pairArr[2] = TuplesKt.to("store_group_type", eCWindowParam.getStoreGroupType());
        pairArr[3] = TuplesKt.to("store_type", "window");
        pairArr[4] = TuplesKt.to("temp_id", eCWindowParam.getTempId());
        pairArr[5] = TuplesKt.to("search_params", eCWindowParam.getSearchParams());
        String str2 = "0";
        pairArr[6] = TuplesKt.to("is_enter_preview", "0");
        pairArr[7] = TuplesKt.to("enter_from", eCWindowParam.getEnterFrom());
        pairArr[8] = TuplesKt.to("enter_from_shop_id", eCWindowParam.getAuthorId());
        pairArr[9] = TuplesKt.to("enter_from_author_id", eCWindowParam.getAuthorId());
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        pairArr[10] = TuplesKt.to("item_index", Integer.valueOf(iIntValue));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(shopViewModel.getBaseParams());
        Integer followStatus = shopViewModel.i.getFollowStatus();
        if (followStatus == null || followStatus.intValue() != 0) {
            str2 = ProfileManager.VERSION;
        }
        linkedHashMap.put("follow_status", str2);
        if (str != null) {
            linkedHashMap.put("card_style", str);
        }
        pairArr[11] = TuplesKt.to("base_params", LIZJ(linkedHashMap));
        pairArr[12] = TuplesKt.to("entrance_info", C608470Nn0.LJ(StringExtensionsKt.toJSONObject(shopViewModel.getBaseParams().get("entrance_info"))));
        pairArr[13] = TuplesKt.to("entrance_location", shopViewModel.getBaseParams().get("entrance_location"));
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("track_context", LIZJ(MapsKt__MapsKt.mutableMapOf(pairArr))));
    }
}
