package X;

import com.bytedance.bpea.basics.CheckResult;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0iMw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1244030iMw {
    public static final JSONObject LIZJ(CheckResult checkResult) {
        Object obj = checkResult.getExtraMap$basics_release().get("certConfig");
        if (!(obj instanceof JSONObject)) {
            obj = null;
        }
        return (JSONObject) obj;
    }

    public static final void LIZ(CheckResult checkResult, JSONObject jSONObject) throws JSONException {
        Object obj = checkResult.getExtraMap$basics_release().get("certConfig");
        if (!(obj instanceof JSONObject)) {
            obj = null;
        }
        JSONObject jSONObject2 = (JSONObject) obj;
        if (jSONObject2 == null) {
            checkResult.getExtraMap$basics_release().put("certConfig", jSONObject);
            return;
        }
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkExpressionValueIsNotNull(itKeys, "config.keys()");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            jSONObject2.put(next, jSONObject.get(next));
        }
    }

    public static final void LIZIZ(CheckResult checkResult, String str, Object obj) {
        Object obj2 = checkResult.getExtraMap$basics_release().get("extraInfo");
        if (!TypeIntrinsics.isMutableMap(obj2)) {
            obj2 = null;
        }
        Map linkedHashMap = (Map) obj2;
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap();
            checkResult.getExtraMap$basics_release().put("extraInfo", linkedHashMap);
        }
        linkedHashMap.put(str, obj);
    }
}
