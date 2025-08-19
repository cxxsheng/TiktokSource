package X;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.02L6, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02L6 {
    public final String LIZ;
    public final Map<String, List<String>> LIZIZ;
    public final C5753026a LIZJ;
    public final C5754026b LIZLLL;
    public final Map<String, C02N3> LJ;

    public C02L6() {
        throw null;
    }

    public C02L6(JSONObject jSONObject) {
        LinkedHashMap linkedHashMap;
        C5753026a c5753026a;
        Iterator<String> itKeys;
        String strOptString = jSONObject.optString("project");
        Intrinsics.checkExpressionValueIsNotNull(strOptString, "config.optString(\"project\")");
        Intrinsics.checkExpressionValueIsNotNull(jSONObject.optString("version"), "config.optString(\"version\")");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("occasions");
        if (jSONObjectOptJSONObject != null) {
            linkedHashMap = new LinkedHashMap();
            Iterator<String> itKeys2 = jSONObjectOptJSONObject.keys();
            Intrinsics.checkExpressionValueIsNotNull(itKeys2, "keys()");
            while (itKeys2.hasNext()) {
                String key = itKeys2.next();
                Intrinsics.checkExpressionValueIsNotNull(key, "key");
                linkedHashMap.put(key, C619002Mv.LJ(jSONObjectOptJSONObject.optJSONArray(key)));
            }
        } else {
            linkedHashMap = null;
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("rules");
        if (jSONObjectOptJSONObject2 != null) {
            c5753026a = new C5753026a(jSONObjectOptJSONObject2);
        } else {
            c5753026a = null;
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("restful_rules");
        C5754026b c5754026b = jSONObjectOptJSONObject3 != null ? new C5754026b(jSONObjectOptJSONObject3) : null;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("prefetch_apis");
        if (jSONObjectOptJSONObject4 != null && (itKeys = jSONObjectOptJSONObject4.keys()) != null) {
            while (itKeys.hasNext()) {
                String apiName = itKeys.next();
                JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject4.optJSONObject(apiName);
                if (jSONObjectOptJSONObject5 != null) {
                    Intrinsics.checkExpressionValueIsNotNull(apiName, "apiName");
                    linkedHashMap2.put(apiName, new C02N3(jSONObjectOptJSONObject5));
                }
            }
        }
        this.LIZ = strOptString;
        this.LIZIZ = linkedHashMap;
        this.LIZJ = c5753026a;
        this.LIZLLL = c5754026b;
        this.LJ = linkedHashMap2;
    }
}
