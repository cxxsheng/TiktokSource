package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.16IP, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16IP {
    public static String LIZ(String key, JSONObject jSONObject, Map map, JSONObject jSONObject2, int i) {
        String sessionKey;
        String queryKey;
        String tabKey;
        if ((i & 2) != 0) {
            jSONObject = null;
        }
        if ((i & 4) != 0) {
            sessionKey = key;
        } else {
            sessionKey = null;
        }
        if ((i & 8) != 0) {
            map = null;
        }
        if ((i & 16) != 0) {
            queryKey = key;
        } else {
            queryKey = null;
        }
        if ((i & 32) != 0) {
            jSONObject2 = null;
        }
        if ((i & 64) != 0) {
            tabKey = key;
        } else {
            tabKey = null;
        }
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(sessionKey, "sessionKey");
        Intrinsics.checkNotNullParameter(queryKey, "queryKey");
        Intrinsics.checkNotNullParameter(tabKey, "tabKey");
        if (map != null && C041T.LIZ(queryKey) && C041T.LIZ((String) map.get(queryKey))) {
            return (String) map.get(queryKey);
        }
        if (jSONObject != null && C041T.LIZ(sessionKey) && C041T.LIZ(jSONObject.optString(sessionKey))) {
            return jSONObject.optString(sessionKey);
        }
        if (jSONObject2 == null || !C041T.LIZ(tabKey) || !C041T.LIZ(jSONObject2.optString(tabKey))) {
            return null;
        }
        return jSONObject2.optString(tabKey);
    }
}
