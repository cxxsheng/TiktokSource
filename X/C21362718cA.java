package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18cA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21362718cA {
    public static C21362418c7 LIZ(JSONObject jSONObject) {
        C21363018cD c21363018cD = null;
        if (jSONObject == null) {
            return null;
        }
        String tipText = jSONObject.optString("tip_text");
        String subTipText = jSONObject.optString("sub_tip_text");
        C21342218Xh c21342218XhLIZ = C21342218Xh.LIZ(jSONObject.optJSONObject("coupon_background"));
        if (c21342218XhLIZ != null) {
            c21342218XhLIZ.LJII = "key_qcpx_v2_coupon_background_image";
        } else {
            c21342218XhLIZ = null;
        }
        C21342218Xh c21342218XhLIZ2 = C21342218Xh.LIZ(jSONObject.optJSONObject("guide_image"));
        if (c21342218XhLIZ2 != null) {
            c21342218XhLIZ2.LJII = "key_qcpx_v2_coupon_guide_image";
        } else {
            c21342218XhLIZ2 = null;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("button_area");
        if (jSONObjectOptJSONObject != null) {
            String price = jSONObjectOptJSONObject.optString("price");
            String priceUnit = jSONObjectOptJSONObject.optString("price_unit");
            String priceSubTitle = jSONObjectOptJSONObject.optString("price_sub_title");
            String buttonTitle = jSONObjectOptJSONObject.optString("button_title");
            String buttonSubTitle = jSONObjectOptJSONObject.optString("button_sub_title");
            Intrinsics.checkNotNullExpressionValue(price, "price");
            Intrinsics.checkNotNullExpressionValue(priceUnit, "priceUnit");
            Intrinsics.checkNotNullExpressionValue(priceSubTitle, "priceSubTitle");
            Intrinsics.checkNotNullExpressionValue(buttonTitle, "buttonTitle");
            Intrinsics.checkNotNullExpressionValue(buttonSubTitle, "buttonSubTitle");
            c21363018cD = new C21363018cD(price, priceUnit, priceSubTitle, buttonTitle, buttonSubTitle);
        }
        Intrinsics.checkNotNullExpressionValue(tipText, "tipText");
        Intrinsics.checkNotNullExpressionValue(subTipText, "subTipText");
        return new C21362418c7(tipText, subTipText, c21342218XhLIZ, c21342218XhLIZ2, c21363018cD);
    }
}
