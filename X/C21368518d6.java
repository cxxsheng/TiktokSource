package X;

import android.graphics.Rect;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18d6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21368518d6 {
    public static C21367318cu LIZ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("first_title");
        String strOptString2 = jSONObject.optString("first_title_color");
        String strOptString3 = jSONObject.optString("second_title");
        String strOptString4 = jSONObject.optString("second_title_color");
        C21342218Xh c21342218XhLIZ = C21342218Xh.LIZ(jSONObject.optJSONObject("logo_image"));
        C21342218Xh c21342218XhLIZ2 = C21342218Xh.LIZ(jSONObject.optJSONObject("goods_image"));
        C21342218Xh c21342218XhLIZ3 = C21342218Xh.LIZ(jSONObject.optJSONObject("atmosphere_image"));
        C21342218Xh c21342218XhLIZ4 = C21342218Xh.LIZ(jSONObject.optJSONObject("guide_image"));
        String strOptString5 = jSONObject.optString("background_color");
        Rect rectLIZJ = C1147780frh.LIZJ(jSONObject.optJSONObject("breath_extra_size"));
        String strOptString6 = jSONObject.optString("gradient_left");
        String strOptString7 = jSONObject.optString("gradient_right");
        Rect rectLIZJ2 = C1147780frh.LIZJ(jSONObject.optJSONObject("click_extra_size"));
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(\"first_title\")");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(\"first_title_color\")");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(\"second_title\")");
        Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(\"second_title_color\")");
        Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(\"background_color\")");
        Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(\"gradient_left\")");
        Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(\"gradient_right\")");
        return new C21367318cu(strOptString, strOptString2, strOptString3, strOptString4, c21342218XhLIZ, c21342218XhLIZ2, c21342218XhLIZ3, c21342218XhLIZ4, strOptString5, strOptString6, strOptString7, rectLIZJ, rectLIZJ2);
    }
}
