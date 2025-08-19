package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.reflect.TypeToken;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0akH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C950980akH {
    public static final /* synthetic */ int LIZ = 0;

    public static Map LIZ(Object obj) {
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    public static HashMap LJII(String str) {
        return (HashMap) GsonProtectorUtils.fromJson(C0E5W.LIZJ, str, new TypeToken<HashMap<String, Object>>() { // from class: X.01ko
        }.getType());
    }

    public static HashMap LJIIIIZZ(String str) {
        return (HashMap) GsonProtectorUtils.fromJson(C0E5W.LIZJ, str, new TypeToken<HashMap<String, String>>() { // from class: X.089I
        }.getType());
    }

    public static Map LIZIZ(String key, Map map) {
        Object obj;
        Intrinsics.checkNotNullParameter(key, "key");
        if (map != null && (obj = map.get(key)) != null) {
            return LIZ(obj);
        }
        return null;
    }

    public static boolean LIZJ(Map map, String key) {
        Object obj;
        Intrinsics.checkNotNullParameter(key, "key");
        if (map != null && (obj = map.get(key)) != null) {
            return C0DZ4.LIZ(obj);
        }
        return false;
    }

    public static String LJ(Map map, String key) {
        Object obj;
        Intrinsics.checkNotNullParameter(key, "key");
        if (map != null && (obj = map.get(key)) != null) {
            return C0DZ4.LJIILL(obj);
        }
        return null;
    }

    public static Map LJFF(Map map, String key) {
        Object obj;
        Intrinsics.checkNotNullParameter(key, "key");
        if (map != null) {
            obj = map.get(key);
        } else {
            obj = null;
        }
        if (!(obj instanceof Map)) {
            return null;
        }
        return (Map) obj;
    }

    public static Object LJI(int i, List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (i >= 0 && i < list.size()) {
            return list.get(i);
        }
        return null;
    }

    public static String LIZLLL(String key, Map map) {
        boolean z;
        Intrinsics.checkNotNullParameter(key, "key");
        Map mapLIZIZ = null;
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) key, new String[]{"."}, false, 0, 6, (Object) null);
        int i = 0;
        if (map != null && map.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (!z && !listSplit$default.isEmpty()) {
            if (listSplit$default.size() == 1) {
                return LJ(map, (String) CollectionsKt___CollectionsKt.first(listSplit$default));
            }
            for (Object obj : listSplit$default) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                String str = (String) obj;
                if (i == 0) {
                    mapLIZIZ = LIZIZ(str, map);
                } else {
                    if (i == listSplit$default.size() - 1) {
                        if (mapLIZIZ == null) {
                            return null;
                        }
                        return LJ(mapLIZIZ, str);
                    }
                    mapLIZIZ = LIZIZ(str, mapLIZIZ);
                }
                i = i2;
            }
        }
        return null;
    }
}
