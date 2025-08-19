package X;

import android.graphics.Rect;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18cs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21367118cs {
    public static C21364218cP LIZ(JSONObject jSONObject) {
        C21367618cx c21367618cx;
        boolean z;
        C21366718co c21366718co = null;
        C21367818cz c21367818cz = null;
        if (jSONObject == null) {
            return null;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("store_button_area");
        if (jSONObjectOptJSONObject != null) {
            int iOptInt = jSONObjectOptJSONObject.optInt("style");
            C21342218Xh c21342218XhLIZ = C21342218Xh.LIZ(jSONObjectOptJSONObject.optJSONObject("store_image"));
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("flagship_store");
            if (jSONObjectOptJSONObject2 == null) {
                c21367618cx = null;
            } else {
                c21367618cx = new C21367618cx(C21342218Xh.LIZ(jSONObjectOptJSONObject2.optJSONObject("flagship_icon")), jSONObjectOptJSONObject2.optDouble("flagship_score", 0.0d), C21342218Xh.LIZ(jSONObjectOptJSONObject2.optJSONObject("score_background_image")), C21342218Xh.LIZ(jSONObjectOptJSONObject2.optJSONObject("score_image")));
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("reputation_store");
            if (jSONObjectOptJSONObject3 != null) {
                c21367818cz = new C21367818cz(C21342218Xh.LIZ(jSONObjectOptJSONObject3.optJSONObject("reputation_level_image")), jSONObjectOptJSONObject3.optInt("reputation_score"), C21342218Xh.LIZ(jSONObjectOptJSONObject3.optJSONObject("light_star_image")), C21342218Xh.LIZ(jSONObjectOptJSONObject3.optJSONObject("unlighted_star_image")), jSONObjectOptJSONObject3.optInt("label_type"));
            }
            String storeBorderColor = jSONObjectOptJSONObject.optString("store_border_color");
            float fOptDouble = (float) jSONObjectOptJSONObject.optDouble("store_border_width", 0.0d);
            String firstTitle = jSONObjectOptJSONObject.optString("first_title");
            String firstTitleColor = jSONObjectOptJSONObject.optString("first_title_color");
            String secondTitle = jSONObjectOptJSONObject.optString("second_title");
            String secondTitleColor = jSONObjectOptJSONObject.optString("second_title_color");
            String backgroundColor = jSONObjectOptJSONObject.optString("background_color");
            C21342218Xh c21342218XhLIZ2 = C21342218Xh.LIZ(jSONObjectOptJSONObject.optJSONObject("background_image"));
            if (jSONObjectOptJSONObject.optInt("out_window") == 1) {
                z = true;
            } else {
                z = false;
            }
            Rect rectLIZJ = C1147780frh.LIZJ(jSONObjectOptJSONObject.optJSONObject("click_extra_size"));
            Rect rectLIZJ2 = C1147780frh.LIZJ(jSONObjectOptJSONObject.optJSONObject("breath_extra_size"));
            C21370618dR c21370618dRLIZ = C21369018dB.LIZ(jSONObjectOptJSONObject);
            Intrinsics.checkNotNullExpressionValue(storeBorderColor, "storeBorderColor");
            Intrinsics.checkNotNullExpressionValue(firstTitle, "firstTitle");
            Intrinsics.checkNotNullExpressionValue(firstTitleColor, "firstTitleColor");
            Intrinsics.checkNotNullExpressionValue(secondTitle, "secondTitle");
            Intrinsics.checkNotNullExpressionValue(secondTitleColor, "secondTitleColor");
            Intrinsics.checkNotNullExpressionValue(backgroundColor, "backgroundColor");
            c21366718co = new C21366718co(iOptInt, c21342218XhLIZ, c21367618cx, c21367818cz, storeBorderColor, fOptDouble, firstTitle, firstTitleColor, secondTitle, secondTitleColor, backgroundColor, c21342218XhLIZ2, z, rectLIZJ, rectLIZJ2, c21370618dRLIZ);
        }
        return new C21364218cP(C21364618cT.LIZ(jSONObject.optJSONObject("slide_area")), c21366718co);
    }
}
