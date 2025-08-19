package X;

import com.bytedance.common.profilesdk.ProfileManager;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Noi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C609530Noi {
    public static final Map<String, String> LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", "open_url"), TuplesKt.to("entrance_location", "open_url"), TuplesKt.to("store_source_page", "open_url"), TuplesKt.to("store_source_method", "open_url"), TuplesKt.to("store_group_type", "open_url"), TuplesKt.to("pre_product_id", null), TuplesKt.to("pre_room_id", null), TuplesKt.to("pre_group_id", null));
    public static final Map<String, String> LIZIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("request_id", ""), TuplesKt.to("cid", ""));

    public static String LIZ(C02Y7 c02y7) throws JSONException {
        String strLIZ = c02y7.LIZ("search_jump");
        String str = "";
        if (strLIZ == null) {
            strLIZ = "";
        }
        String strLIZ2 = c02y7.LIZ("search_params");
        JSONObject jSONObject = null;
        if (strLIZ2 == null) {
            return null;
        }
        if (!Intrinsics.areEqual(strLIZ, ProfileManager.VERSION)) {
            return strLIZ2;
        }
        JSONObject jSONObjectLJIJI = C337620D5h.LJIJI(strLIZ2);
        if (jSONObjectLJIJI != null) {
            String strLIZ3 = c02y7.LIZ("previous_page");
            if (strLIZ3 != null) {
                str = strLIZ3;
            }
            jSONObjectLJIJI.put("search_jump", strLIZ);
            jSONObjectLJIJI.put("previous_page", str);
            jSONObject = jSONObjectLJIJI;
        }
        return String.valueOf(jSONObject);
    }
}
