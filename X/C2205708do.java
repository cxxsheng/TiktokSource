package X;

import java.util.List;
import java.util.Map;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* renamed from: X.08do, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2205708do {
    public static final /* synthetic */ int LIZ = 0;

    public static Object LIZ(Object obj, String str) throws JSONException {
        boolean z;
        int iIntValue;
        int iIntValue2;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z || obj == null) {
            return null;
        }
        if (obj instanceof JSONObject) {
            return ((JSONObject) obj).opt(str);
        }
        if (obj instanceof JSONArray) {
            Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str);
            if (intOrNull == null || (iIntValue2 = intOrNull.intValue()) < 0 || iIntValue2 >= ((JSONArray) obj).length()) {
                return null;
            }
            return ((JSONArray) obj).get(iIntValue2);
        }
        if (obj instanceof List) {
            Integer intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(str);
            if (intOrNull2 == null || (iIntValue = intOrNull2.intValue()) < 0 || iIntValue >= ((List) obj).size()) {
                return null;
            }
            return ((List) obj).get(iIntValue);
        }
        if (obj instanceof Map) {
            return ((Map) obj).get(str);
        }
        if (!(obj instanceof String)) {
            return null;
        }
        Object objNextValue = new JSONTokener((String) obj).nextValue();
        if (objNextValue instanceof String) {
            return null;
        }
        return LIZ(objNextValue, str);
    }
}
