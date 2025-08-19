package X;

import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.1C7u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2229511C7u {
    @JvmStatic
    public static C1C84 LIZ(JSONObject json) {
        Long lValueOf;
        Long lValueOf2;
        Long lValueOf3;
        Intrinsics.checkNotNullParameter(json, "json");
        JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
        Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
        C1C82 c1c82 = new C1C82(jSONObject);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("apps");
        if (jSONArrayOptJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
                Intrinsics.checkNotNullExpressionValue(jSONObject2, "it.getJSONObject(i1)");
                C2229561C7z c2229561C7z = new C2229561C7z(jSONObject2);
                Long lValueOf4 = null;
                c2229561C7z.LIZ = jSONObject2.optString("ttid", null);
                c2229561C7z.LIZIZ = jSONObject2.optString(Constants.APP_ID, null);
                c2229561C7z.LIZJ = jSONObject2.optString("name", null);
                c2229561C7z.LIZLLL = jSONObject2.optString("icon", null);
                c2229561C7z.LJ = jSONObject2.optString("schema", null);
                if (jSONObject2.has("type")) {
                    lValueOf = Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject2, "type"));
                } else {
                    lValueOf = null;
                }
                c2229561C7z.LJFF = lValueOf;
                if (jSONObject2.has("orientation")) {
                    lValueOf2 = Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject2, "orientation"));
                } else {
                    lValueOf2 = null;
                }
                c2229561C7z.LJI = lValueOf2;
                if (jSONObject2.has("state")) {
                    lValueOf3 = Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject2, "state"));
                } else {
                    lValueOf3 = null;
                }
                c2229561C7z.LJII = lValueOf3;
                c2229561C7z.LJIIIIZZ = jSONObject2.optString("summary", null);
                c2229561C7z.LJIIIZ = jSONObject2.optString("min_jssdk", null);
                if (jSONObject2.has("timestamp")) {
                    lValueOf4 = Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject2, "timestamp"));
                }
                c2229561C7z.LJIIJ = lValueOf4;
                arrayList.add(c2229561C7z);
            }
            c1c82.LIZ = arrayList;
        }
        return new C1C84(c1c82, json);
    }
}
