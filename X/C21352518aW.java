package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18aW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21352518aW {
    public static C21352618aX LIZ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C21364118cO c21364118cOLIZ = C21364618cT.LIZ(jSONObject.optJSONObject("slide_area"));
        String strOptString = jSONObject.optString("tips_label");
        long jOptLong = jSONObject.optLong("delay_time");
        String strOptString2 = jSONObject.optString("sub_tips_label");
        C21342618Xl c21342618XlLIZ = C21342718Xm.LIZ(jSONObject.optJSONObject("guide_alpha_video_info"));
        C21342618Xl c21342618XlLIZ2 = C21342718Xm.LIZ(jSONObject.optJSONObject("egg_alpha_video_info"));
        int iOptInt = jSONObject.optInt("eggs_enable_launch_mode", 1);
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(\"tips_label\")");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(\"sub_tips_label\")");
        return new C21352618aX(c21364118cOLIZ, strOptString, jOptLong, strOptString2, c21342618XlLIZ2, c21342618XlLIZ, iOptInt);
    }
}
