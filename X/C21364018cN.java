package X;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.18cN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21364018cN {
    public static C21368018d1 LIZ(JSONObject jSONObject) {
        String strOptString;
        C21342218Xh c21342218XhLIZ;
        C21342218Xh c21342218XhLIZ2;
        C21342218Xh c21342218XhLIZ3;
        ArrayList arrayList = null;
        if (jSONObject == null) {
            return null;
        }
        C21364118cO c21364118cOLIZ = C21364618cT.LIZ(jSONObject.optJSONObject("slide_area"));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("gift_meet_info");
        if (jSONObjectOptJSONObject != null) {
            strOptString = jSONObjectOptJSONObject.optString("tips_label");
            Intrinsics.checkNotNullExpressionValue(strOptString, "info.optString(\"tips_label\")");
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("tips_format");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
                int length = jSONArrayOptJSONArray.length();
                arrayList = new ArrayList(length);
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
                    arrayList.add(new C11HN(jSONObjectOptJSONObject2.optString("color"), jSONObjectOptJSONObject2.optInt("location"), jSONObjectOptJSONObject2.optInt("length")));
                }
            }
            c21342218XhLIZ = C21342218Xh.LIZ(jSONObjectOptJSONObject.optJSONObject("belt_image"));
            c21342218XhLIZ2 = C21342218Xh.LIZ(jSONObjectOptJSONObject.optJSONObject("gift_meet_image"));
            c21342218XhLIZ3 = C21342218Xh.LIZ(jSONObjectOptJSONObject.optJSONObject("atmosphere_animation_image"));
        } else {
            strOptString = "";
            c21342218XhLIZ = null;
            c21342218XhLIZ2 = null;
            c21342218XhLIZ3 = null;
        }
        return new C21368018d1(c21364118cOLIZ, strOptString, arrayList, c21342218XhLIZ, c21342218XhLIZ2, c21342218XhLIZ3);
    }
}
