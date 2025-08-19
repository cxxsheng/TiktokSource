package X;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0D6P, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D6P {
    public static final boolean LIZIZ(JSONArray json, String holder, Object replaceWith) throws JSONException {
        boolean zLIZIZ;
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(replaceWith, "replaceWith");
        int length = json.length();
        for (int i = 0; i < length; i++) {
            Object obj = json.get(i);
            if (obj instanceof JSONObject) {
                zLIZIZ = LIZ(holder, replaceWith, (JSONObject) obj);
            } else if (obj instanceof JSONArray) {
                zLIZIZ = LIZIZ((JSONArray) obj, holder, replaceWith);
            } else {
                continue;
            }
            if (zLIZIZ) {
                return true;
            }
        }
        return false;
    }

    public static final boolean LIZ(String holder, Object replaceWith, JSONObject json) throws JSONException {
        boolean zLIZ;
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(replaceWith, "replaceWith");
        Iterator<String> itKeys = json.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object obj = json.get(next);
            if (Intrinsics.areEqual(obj, holder)) {
                json.put(next, replaceWith);
                return true;
            }
            if (obj instanceof JSONObject) {
                zLIZ = LIZ(holder, replaceWith, (JSONObject) obj);
            } else if (obj instanceof JSONArray) {
                zLIZ = LIZIZ((JSONArray) obj, holder, replaceWith);
            } else {
                continue;
            }
            if (zLIZ) {
                return true;
            }
        }
        return false;
    }
}
