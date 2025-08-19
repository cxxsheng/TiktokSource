package X;

import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18cB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21362818cB {
    public static C21362218c5 LIZ(JSONObject jSONObject) {
        C21362918cC c21362918cC = null;
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("button_text");
        Intrinsics.checkNotNullExpressionValue(strOptString, "jsonObject.optString(\"button_text\")");
        int iOptInt = jSONObject.optInt("action_type");
        int iOptInt2 = jSONObject.optInt("slide_strategy");
        float fOptDouble = (float) jSONObject.optDouble("track_slide_distance");
        float fOptDouble2 = (float) jSONObject.optDouble("slide_distance", 0.0d);
        C21342218Xh c21342218XhLIZ = C21342218Xh.LIZ(jSONObject.optJSONObject("guide_icon"));
        if (c21342218XhLIZ != null) {
            c21342218XhLIZ.LJII = "key_qcpx_button_guide_image";
        } else {
            c21342218XhLIZ = null;
        }
        C21342218Xh c21342218XhLIZ2 = C21342218Xh.LIZ(jSONObject.optJSONObject("coupon_background"));
        if (c21342218XhLIZ2 != null) {
            c21342218XhLIZ2.LJII = "key_qcpx_button_background_image";
        } else {
            c21342218XhLIZ2 = null;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("button_area");
        if (jSONObjectOptJSONObject != null) {
            String strOptString2 = jSONObjectOptJSONObject.optString(MiPushMessage.KEY_TITLE);
            Intrinsics.checkNotNullExpressionValue(strOptString2, "jsonObject.optString(\"title\")");
            String strOptString3 = jSONObjectOptJSONObject.optString("price");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "jsonObject.optString(\"price\")");
            String strOptString4 = jSONObjectOptJSONObject.optString("price_unit");
            Intrinsics.checkNotNullExpressionValue(strOptString4, "jsonObject.optString(\"price_unit\")");
            String strOptString5 = jSONObjectOptJSONObject.optString("price_sub_title");
            Intrinsics.checkNotNullExpressionValue(strOptString5, "jsonObject.optString(\"price_sub_title\")");
            String strOptString6 = jSONObjectOptJSONObject.optString("button_title");
            Intrinsics.checkNotNullExpressionValue(strOptString6, "jsonObject.optString(\"button_title\")");
            String strOptString7 = jSONObjectOptJSONObject.optString("button_sub_title");
            Intrinsics.checkNotNullExpressionValue(strOptString7, "jsonObject.optString(\"button_sub_title\")");
            String strOptString8 = jSONObjectOptJSONObject.optString("confirm_title");
            Intrinsics.checkNotNullExpressionValue(strOptString8, "jsonObject.optString(\"confirm_title\")");
            c21362918cC = new C21362918cC(strOptString2, strOptString3, strOptString4, strOptString5, strOptString6, strOptString7, strOptString8);
        }
        return new C21362218c5(strOptString, iOptInt, iOptInt2, fOptDouble, fOptDouble2, c21342218XhLIZ, c21342218XhLIZ2, c21362918cC);
    }
}
