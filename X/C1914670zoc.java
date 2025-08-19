package X;

import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.ugc.model.UgcSceneType;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0zoc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1914670zoc {
    public static final Map<String, Object> LIZ(PoiBundle poiBundle) {
        int value;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        HashMap<String, String> map;
        HashMap<String, String> map2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("show_rate_digg_hint", Integer.valueOf(!C1488660ojV.LIZIZ() ? 1 : 0));
        if (poiBundle != null) {
            value = poiBundle.ugcSceneType;
        } else {
            value = UgcSceneType.POI_UGC_LIST.getValue();
        }
        linkedHashMap.put("scene_type", Integer.valueOf(value));
        String str8 = "";
        if (poiBundle == null || (str = poiBundle.grouponProductId) == null) {
            str = "";
        }
        linkedHashMap.put("spu_id", str);
        if (poiBundle == null || (str2 = poiBundle.topRateId) == null) {
            str2 = "";
        }
        linkedHashMap.put("top_rate_id", str2);
        if (poiBundle == null || (str3 = poiBundle.enterId) == null) {
            str3 = "";
        }
        linkedHashMap.put("poi_enter_id", str3);
        if (poiBundle == null || (str4 = poiBundle.sessionId) == null) {
            str4 = "";
        }
        linkedHashMap.put("session_id", str4);
        if (poiBundle == null || (map2 = poiBundle.ugcMobParams) == null || (str5 = map2.get("enter_from")) == null) {
            str5 = "";
        }
        linkedHashMap.put("enter_from", str5);
        linkedHashMap.put("location_permission", String.valueOf(SimpleLocationHelper.Companion.isLocationEnabled()));
        if (poiBundle == null || (map = poiBundle.ugcMobParams) == null || (str6 = map.get("enter_from")) == null) {
            str6 = "";
        }
        linkedHashMap.put("comment_enter_from", str6);
        if (poiBundle != null && (str7 = poiBundle.productSubType) != null) {
            str8 = str7;
        }
        linkedHashMap.put("product_sub_type", str8);
        return linkedHashMap;
    }
}
