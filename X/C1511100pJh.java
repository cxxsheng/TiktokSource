package X;

import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0pJh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1511100pJh {
    public static final HashMap LIZJ(String key, Map map) {
        Object obj;
        Intrinsics.checkNotNullParameter(key, "key");
        if (map != null) {
            obj = map.get(key);
        } else {
            obj = null;
        }
        if (!(obj instanceof HashMap)) {
            return null;
        }
        return (HashMap) obj;
    }

    public static final String LIZLLL(Map<String, ? extends Object> map, String key) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = map.get(key);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public static final JsonObject LJ(Map<String, ? extends Object> map, Function1<? super Map<String, Object>, Unit> function1) {
        if (map != null) {
            Gson gsonLIZJ = LiveLifeSaaSUtil.LIZJ();
            Map mutableMap = MapsKt__MapsKt.toMutableMap(map);
            if (function1 != null) {
                function1.invoke(mutableMap);
            }
            return GsonProtectorUtils.toJsonTree(gsonLIZJ, mutableMap).getAsJsonObject();
        }
        return null;
    }

    public static final Integer LIZIZ(String key, Map map) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = map.get(key);
        if (obj instanceof Integer) {
            return (Integer) obj;
        }
        if (obj instanceof Float) {
            return Integer.valueOf((int) ((Number) obj).floatValue());
        }
        if (obj instanceof Double) {
            return Integer.valueOf((int) ((Number) obj).doubleValue());
        }
        return null;
    }

    public static final boolean LIZ(Map<String, ? extends Object> map, String key, boolean z) {
        Object obj;
        Intrinsics.checkNotNullParameter(key, "key");
        if (map != null) {
            obj = map.get(key);
        } else {
            obj = null;
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (StringsKt__StringsJVMKt.equals(str, "true", true) || StringsKt__StringsJVMKt.equals(str, "yes", true)) {
                return true;
            }
            if (StringsKt__StringsJVMKt.equals(str, "false", true) || StringsKt__StringsJVMKt.equals(str, "no", true)) {
                return false;
            }
        }
        return z;
    }
}
