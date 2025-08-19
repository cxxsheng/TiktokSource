package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18dB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21369018dB {
    public static C21370618dR LIZ(JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        JSONObject jSONObjectOptJSONObject = jsonObject.optJSONObject("live_info");
        if (jSONObjectOptJSONObject == null) {
            return new C21370618dR();
        }
        String liveFirstTitle = jSONObjectOptJSONObject.optString("first_title");
        String liveFirstTitleColor = jSONObjectOptJSONObject.optString("first_title_color");
        String liveSecondTitle = jSONObjectOptJSONObject.optString("second_title");
        String liveSecondTitleColor = jSONObjectOptJSONObject.optString("second_title_color");
        C21342218Xh c21342218XhLIZ = C21342218Xh.LIZ(jSONObjectOptJSONObject.optJSONObject("store_status_image"));
        C21342218Xh c21342218XhLIZ2 = C21342218Xh.LIZ(jSONObjectOptJSONObject.optJSONObject("title_status_image"));
        C21342218Xh c21342218XhLIZ3 = C21342218Xh.LIZ(jSONObjectOptJSONObject.optJSONObject("head_image"));
        C21370618dR c21370618dR = new C21370618dR();
        Intrinsics.checkNotNullExpressionValue(liveFirstTitle, "liveFirstTitle");
        c21370618dR.LIZ = liveFirstTitle;
        Intrinsics.checkNotNullExpressionValue(liveFirstTitleColor, "liveFirstTitleColor");
        c21370618dR.LIZIZ = liveFirstTitleColor;
        Intrinsics.checkNotNullExpressionValue(liveSecondTitle, "liveSecondTitle");
        c21370618dR.LIZJ = liveSecondTitle;
        Intrinsics.checkNotNullExpressionValue(liveSecondTitleColor, "liveSecondTitleColor");
        c21370618dR.LIZLLL = liveSecondTitleColor;
        c21370618dR.LJI = c21342218XhLIZ;
        c21370618dR.LJ = c21342218XhLIZ2;
        c21370618dR.LJFF = c21342218XhLIZ3;
        return c21370618dR;
    }
}
