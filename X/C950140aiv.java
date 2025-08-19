package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0aiv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C950140aiv {
    public static void LJ(Map json) {
        Intrinsics.checkNotNullParameter(json, "json");
        TypeIntrinsics.isMutableMap(json);
    }

    public static Map LIZJ(String jsonStr) {
        Intrinsics.checkNotNullParameter(jsonStr, "jsonStr");
        Object objFromJson = GsonProtectorUtils.fromJson(new Gson(), jsonStr, new TypeToken<Map<String, Object>>() { // from class: X.01mB
        }.getType());
        Intrinsics.checkNotNullExpressionValue(objFromJson, "Gson().fromJson(jsonStr, mapType)");
        return (Map) objFromJson;
    }

    public static String LIZLLL(Map json) {
        Intrinsics.checkNotNullParameter(json, "json");
        String json2 = GsonProtectorUtils.toJson(new Gson(), json);
        Intrinsics.checkNotNullExpressionValue(json2, "Gson().toJson(json)");
        return json2;
    }

    public static Object LIZ(Map json, String key) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(key, "key");
        return json.get(key);
    }

    public static boolean LIZIZ(String key, Map json) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(key, "key");
        return json.containsKey(key);
    }
}
