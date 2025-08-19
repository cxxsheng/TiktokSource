package X;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.03DA, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03DA {
    public static final Map<String, String> LIZIZ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String string = JSONObjectProtectorUtils.getString(jSONObject, next);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            linkedHashMap.put(next, string);
        }
        return linkedHashMap;
    }

    public static final void LIZ(String str, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectLJ;
        if (str != null && (jSONObjectLJ = C1027390cjW.LJ(str)) != null) {
            Iterator<String> itKeys = jSONObjectLJ.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject.put(next, jSONObjectLJ.optString(next));
            }
        }
    }
}
