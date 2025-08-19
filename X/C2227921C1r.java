package X;

import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import java.util.ArrayList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.1C1r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2227921C1r {
    @JvmStatic
    public static C2227971C1w LIZ(JSONObject json) {
        C2227901C1p c2227901C1pLIZ;
        Intrinsics.checkNotNullParameter(json, "json");
        C2227971C1w c2227971C1w = new C2227971C1w(json);
        JSONArray jSONArrayOptJSONArray = json.optJSONArray("order_info_list");
        if (jSONArrayOptJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
                Intrinsics.checkNotNullExpressionValue(jSONObject, "it.getJSONObject(i1)");
                C2227891C1o c2227891C1o = new C2227891C1o(jSONObject);
                C2227951C1u c2227951C1uLIZ = null;
                if (jSONObject.has("order_detail")) {
                    JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "order_detail");
                    Intrinsics.checkNotNullExpressionValue(jSONObject2, "json.getJSONObject(\"order_detail\")");
                    c2227901C1pLIZ = C2227911C1q.LIZ(jSONObject2);
                } else {
                    c2227901C1pLIZ = null;
                }
                c2227891C1o.LIZ = c2227901C1pLIZ;
                if (jSONObject.has("comment_info")) {
                    JSONObject jSONObject3 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "comment_info");
                    Intrinsics.checkNotNullExpressionValue(jSONObject3, "json.getJSONObject(\"comment_info\")");
                    c2227951C1uLIZ = C2227941C1t.LIZ(jSONObject3);
                }
                c2227891C1o.LIZIZ = c2227951C1uLIZ;
                arrayList.add(c2227891C1o);
            }
            c2227971C1w.LIZ = arrayList;
        }
        return c2227971C1w;
    }
}
