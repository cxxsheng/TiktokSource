package X;

import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import java.util.ArrayList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0IsX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C484500IsX {
    @JvmStatic
    public static C484530Isa LIZ(JSONObject json) {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(json, "json");
        JSONObjectProtectorUtils.getLong(json, "err_no");
        C484530Isa c484530Isa = new C484530Isa(json);
        C484510IsY c484510IsY = null;
        json.optString("err_msg", null);
        json.optString("log_id", null);
        if (json.has("data")) {
            JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(json, "data");
            Intrinsics.checkNotNullExpressionValue(jSONObject2, "json.getJSONObject(\"data\")");
            C484510IsY c484510IsY2 = new C484510IsY(jSONObject2);
            JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("task_info_list");
            if (jSONArrayOptJSONArray != null) {
                ArrayList arrayList = new ArrayList();
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    arrayList.add(JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i));
                }
                c484510IsY2.LIZIZ = arrayList;
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("encrypted_conversation_infos");
            if (jSONArrayOptJSONArray2 != null) {
                ArrayList arrayList2 = new ArrayList();
                int length2 = jSONArrayOptJSONArray2.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    JSONObject jSONObject3 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray2, i2);
                    Intrinsics.checkNotNullExpressionValue(jSONObject3, "it.getJSONObject(i1)");
                    C484520IsZ c484520IsZ = new C484520IsZ(jSONObject3);
                    c484520IsZ.LIZ = jSONObject3.optString("chat_type", null);
                    if (jSONObject3.has("encrypted_conversation_id_map")) {
                        jSONObject = JSONObjectProtectorUtils.getJSONObject(jSONObject3, "encrypted_conversation_id_map");
                    } else {
                        jSONObject = null;
                    }
                    c484520IsZ.LIZIZ = jSONObject;
                    arrayList2.add(c484520IsZ);
                }
                c484510IsY2.LIZJ = arrayList2;
            }
            c484510IsY = c484510IsY2;
        }
        c484530Isa.LIZ = c484510IsY;
        return c484530Isa;
    }
}
