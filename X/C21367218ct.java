package X;

import android.graphics.Rect;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18ct, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21367218ct {
    public static C21364318cQ LIZ(JSONObject jSONObject) {
        boolean z;
        C21366818cp c21366818cp = null;
        if (jSONObject == null) {
            return null;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("goods_button_area");
        if (jSONObjectOptJSONObject != null) {
            C21342218Xh c21342218XhLIZ = C21342218Xh.LIZ(jSONObjectOptJSONObject.optJSONObject("goods_image"));
            C21342218Xh c21342218XhLIZ2 = C21342218Xh.LIZ(jSONObjectOptJSONObject.optJSONObject("flagship_icon"));
            String goodsBorderColor = jSONObjectOptJSONObject.optString("goods_border_color");
            float fOptDouble = (float) jSONObjectOptJSONObject.optDouble("goods_border_width", 0.0d);
            String firstTitle = jSONObjectOptJSONObject.optString("first_title");
            String firstTitleColor = jSONObjectOptJSONObject.optString("first_title_color");
            String secondTitle = jSONObjectOptJSONObject.optString("second_title");
            String secondTitleColor = jSONObjectOptJSONObject.optString("second_title_color");
            String backgroundColor = jSONObjectOptJSONObject.optString("background_color");
            if (jSONObjectOptJSONObject.optInt("out_window") == 1) {
                z = true;
            } else {
                z = false;
            }
            Rect rectLIZJ = C1147780frh.LIZJ(jSONObjectOptJSONObject.optJSONObject("click_extra_size"));
            Rect rectLIZJ2 = C1147780frh.LIZJ(jSONObjectOptJSONObject.optJSONObject("breath_extra_size"));
            C21342218Xh c21342218XhLIZ3 = C21342218Xh.LIZ(jSONObjectOptJSONObject.optJSONObject("animated_goods_image"));
            C21342218Xh c21342218XhLIZ4 = C21342218Xh.LIZ(jSONObjectOptJSONObject.optJSONObject("atmosphere_animation_image"));
            C21370618dR c21370618dRLIZ = C21369018dB.LIZ(jSONObjectOptJSONObject);
            Intrinsics.checkNotNullExpressionValue(goodsBorderColor, "goodsBorderColor");
            Intrinsics.checkNotNullExpressionValue(firstTitle, "firstTitle");
            Intrinsics.checkNotNullExpressionValue(firstTitleColor, "firstTitleColor");
            Intrinsics.checkNotNullExpressionValue(secondTitle, "secondTitle");
            Intrinsics.checkNotNullExpressionValue(secondTitleColor, "secondTitleColor");
            Intrinsics.checkNotNullExpressionValue(backgroundColor, "backgroundColor");
            c21366818cp = new C21366818cp(c21342218XhLIZ, c21342218XhLIZ2, goodsBorderColor, fOptDouble, firstTitle, firstTitleColor, secondTitle, secondTitleColor, backgroundColor, z, rectLIZJ, rectLIZJ2, c21342218XhLIZ3, c21342218XhLIZ4, c21370618dRLIZ);
        }
        return new C21364318cQ(c21366818cp, C21364618cT.LIZ(jSONObject.optJSONObject("slide_area")));
    }
}
