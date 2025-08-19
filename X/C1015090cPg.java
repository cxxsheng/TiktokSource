package X;

import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0cPg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1015090cPg {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Object obj, String str) {
        if (obj instanceof JSONObject) {
            return ((JSONObject) obj).optString(str);
        }
        if (obj instanceof Map) {
            Object obj2 = ((Map) obj).get(str);
            if (obj2 instanceof String) {
                return (String) obj2;
            }
            return null;
        }
        return null;
    }
}
