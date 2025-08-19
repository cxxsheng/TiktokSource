package X;

import com.ss.android.ugc.aweme.poi.mob.TrackParamsSource;
import com.ss.android.ugc.aweme.trade.goods.mob.DefaultMobParamsGenerator;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.16IN, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16IN {
    public static void LIZIZ(String key, String str, HashMap map, Function3 getMergeResult, Function3 callback) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(getMergeResult, "getMergeResult");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Object obj = null;
        if (C16IR.LIZ(key)) {
            if (C16IR.LIZ(key)) {
                key = key.substring(3);
                Intrinsics.checkNotNullExpressionValue(key, "substring(...)");
            }
            if (map != null) {
                obj = map.get(str);
            }
            callback.invoke(key, obj, Boolean.FALSE);
            return;
        }
        if (C16IR.LIZIZ(key)) {
            if (C16IR.LIZIZ(key)) {
                key = key.substring(9);
                Intrinsics.checkNotNullExpressionValue(key, "substring(...)");
            }
            if (map != null) {
                obj = map.get(key);
            }
            callback.invoke(key, getMergeResult.invoke(key, obj, str), Boolean.TRUE);
            return;
        }
        callback.invoke(key, str, Boolean.FALSE);
    }

    public static Pair LIZ(String key, JSONObject jSONObject, Map map, JSONObject jSONObject2, int i) {
        String sessionKey;
        String queryKey;
        String tabKey;
        Function3<String, String, String, String> function3 = DefaultMobParamsGenerator.LJI;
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
            return new Pair(map.get(queryKey), TrackParamsSource.schema);
        }
        if (jSONObject != null && C041T.LIZ(sessionKey) && C041T.LIZ(jSONObject.optString(sessionKey))) {
            return new Pair(jSONObject.optString(sessionKey), TrackParamsSource.session);
        }
        if (jSONObject2 == null || !C041T.LIZ(tabKey) || !C041T.LIZ(jSONObject2.optString(tabKey))) {
            return null;
        }
        return new Pair(jSONObject2.optString(tabKey), TrackParamsSource.schemaCommonExtra);
    }
}
