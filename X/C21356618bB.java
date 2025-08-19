package X;

import java.util.ArrayList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.18bB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21356618bB {
    @JvmStatic
    public static C21356718bC LIZ(JSONObject jSONObject) {
        C21357018bF c21357018bF = null;
        if (jSONObject == null) {
            return null;
        }
        int iOptInt = jSONObject.optInt("compliance_type");
        int iOptInt2 = jSONObject.optInt("render_type");
        long jOptLong = jSONObject.optLong("render_time_limit");
        String renderData = jSONObject.optString("render_data");
        int iOptInt3 = jSONObject.optInt("enable_gesture");
        int iOptInt4 = jSONObject.optInt("template_load_async");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("common_gesture");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        int iOptInt5 = jSONObjectOptJSONObject.optInt("type");
        C21364118cO c21364118cOLIZ = C21364618cT.LIZ(jSONObjectOptJSONObject.optJSONObject("slide_info"));
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("twist_info");
        if (jSONObjectOptJSONObject2 != null) {
            c21357018bF = new C21357018bF(jSONObjectOptJSONObject2.optInt("twist_angle_x"), jSONObjectOptJSONObject2.optInt("twist_angle_y"), jSONObjectOptJSONObject2.optInt("twist_angle_z"), jSONObjectOptJSONObject2.optInt("is_bidirection"));
        }
        C21356918bE c21356918bE = new C21356918bE(iOptInt5, c21364118cOLIZ, c21357018bF, jSONObjectOptJSONObject.optString("ad_extra_data"));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("common_download_list");
        if (jSONArrayOptJSONArray == null) {
            jSONArrayOptJSONArray = new JSONArray();
        }
        ArrayList arrayList = new ArrayList();
        int length = jSONArrayOptJSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(i);
            int iOptInt6 = jSONObjectOptJSONObject3.optInt("type");
            String uri = jSONObjectOptJSONObject3.optString("uri");
            String url = jSONObjectOptJSONObject3.optString("url");
            Intrinsics.checkNotNullExpressionValue(uri, "uri");
            Intrinsics.checkNotNullExpressionValue(url, "url");
            arrayList.add(new C780050Uc4(iOptInt6, uri, url));
        }
        Intrinsics.checkNotNullExpressionValue(renderData, "renderData");
        return new C21356718bC(iOptInt, iOptInt2, jOptLong, renderData, iOptInt3, iOptInt4, c21356918bE, arrayList);
    }
}
