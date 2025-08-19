package X;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1540, reason: invalid class name */
/* loaded from: classes37.dex */
public final class AnonymousClass1540 {
    public boolean LIZ;
    public int LIZIZ;
    public AnonymousClass1545 LIZJ = new AnonymousClass1545(0);
    public C470970ISe LIZLLL = new C470970ISe(0);
    public HashMap<String, AnonymousClass1544> LJ = new HashMap<>();

    public final boolean LIZ() {
        if (this.LIZIZ <= 0) {
            return false;
        }
        HashMap<String, AnonymousClass1544> map = this.LJ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, AnonymousClass1544> entry : map.entrySet()) {
            AnonymousClass1544 value = entry.getValue();
            if (value.LIZ != 0 || value.LIZJ != 0 || value.LJ != 0) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return !linkedHashMap.isEmpty();
    }

    public static AnonymousClass1545 LIZIZ(JSONObject jSONObject) {
        return new AnonymousClass1545(jSONObject.optInt("java_release_strategy"), jSONObject.optInt("java_available_memory"), jSONObject.optInt("physics_release_strategy"), jSONObject.optInt("physics_available_memory"), jSONObject.optInt("virtual_release_strategy"), jSONObject.optInt("virtual_available_memory"));
    }

    public static HashMap LIZJ(JSONObject jSONObject) {
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkExpressionValueIsNotNull(itKeys, "mapConfig.keys()");
        while (itKeys.hasNext()) {
            String path = itKeys.next();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(path);
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            Intrinsics.checkExpressionValueIsNotNull(path, "path");
            map.put(path, LIZIZ(jSONObjectOptJSONObject));
        }
        return map;
    }
}
