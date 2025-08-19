package X;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.01yl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C552001yl {
    public static final /* synthetic */ int LIZ = 0;

    public static Map LIZ(JSONObject jSONObject) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = jSONObject.opt(next);
            if (objOpt instanceof Long) {
                Intrinsics.checkNotNull(next);
                linkedHashMap.put(next, String.valueOf(jSONObject.optLong(next)));
            } else if (objOpt instanceof Double) {
                Intrinsics.checkNotNull(next);
                linkedHashMap.put(next, String.valueOf(jSONObject.optDouble(next)));
            } else if (objOpt instanceof Integer) {
                Intrinsics.checkNotNull(next);
                linkedHashMap.put(next, String.valueOf(jSONObject.optInt(next)));
            } else if (objOpt instanceof String) {
                Intrinsics.checkNotNull(next);
                String strOptString = jSONObject.optString(next);
                strOptString.toString();
                linkedHashMap.put(next, strOptString);
            } else if (objOpt instanceof Boolean) {
                Intrinsics.checkNotNull(next);
                linkedHashMap.put(next, String.valueOf(jSONObject.optBoolean(next)));
            } else {
                Intrinsics.checkNotNull(next);
                linkedHashMap.put(next, "");
            }
        }
        return linkedHashMap;
    }
}
