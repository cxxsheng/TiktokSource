package X;

import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0NXN, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NXN {
    public static String LIZ(String passThroughApi, String entranceLocation, String str, String str2, String preGroupId, String preProductId, String preRoomId, String liveUserActParams) throws JSONException {
        JSONObject jSONObjectLJIJI;
        Intrinsics.checkNotNullParameter(passThroughApi, "passThroughApi");
        Intrinsics.checkNotNullParameter(entranceLocation, "entranceLocation");
        Intrinsics.checkNotNullParameter(preGroupId, "preGroupId");
        Intrinsics.checkNotNullParameter(preProductId, "preProductId");
        Intrinsics.checkNotNullParameter(preRoomId, "preRoomId");
        Intrinsics.checkNotNullParameter(liveUserActParams, "liveUserActParams");
        if (passThroughApi.length() == 0) {
            jSONObjectLJIJI = new JSONObject();
        } else {
            jSONObjectLJIJI = C337620D5h.LJIJI(passThroughApi);
            if (jSONObjectLJIJI != null) {
            }
            return passThroughApi;
        }
        jSONObjectLJIJI.put("entrance_location", entranceLocation);
        if (str == null) {
            str = "";
        }
        jSONObjectLJIJI.put("pre_store_source_page", str);
        if (str2 == null) {
            str2 = "";
        }
        jSONObjectLJIJI.put("pre_store_group_type", str2);
        jSONObjectLJIJI.put("pre_group_id", preGroupId);
        jSONObjectLJIJI.put("pre_product_id", preProductId);
        jSONObjectLJIJI.put("pre_live_id", preRoomId);
        jSONObjectLJIJI.put("store_type", "shop");
        jSONObjectLJIJI.put("live_user_act_params", liveUserActParams);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJIJI);
        if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString != null) {
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        }
        return passThroughApi;
    }
}
