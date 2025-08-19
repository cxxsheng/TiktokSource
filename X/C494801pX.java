package X;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.01pX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C494801pX {
    public static final Map LIZ(String key, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (jSONObject.has(key)) {
            JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, key);
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String innerKey = itKeys.next();
                Object objOpt = jSONObject2.opt(innerKey);
                if (objOpt != null) {
                    Intrinsics.checkNotNullExpressionValue(innerKey, "innerKey");
                    linkedHashMap.put(innerKey, objOpt);
                }
            }
        }
        return linkedHashMap;
    }

    public static final void LIZIZ(String key, Object obj, JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj != null && !jSONObject.has(key)) {
            jSONObject.put(key, obj);
        }
    }
}
