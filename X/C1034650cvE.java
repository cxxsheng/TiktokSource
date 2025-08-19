package X;

import com.bytedance.android.ec.sdk.helper.ECUserService;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cvE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1034650cvE {
    public static C1785960wT1 LIZIZ(Map map) {
        Intrinsics.checkNotNullParameter(map, "map");
        String currentUserId = ECUserService.INSTANCE.getCurrentUserId();
        String str = (String) LIZJ("", "scene_id", map);
        String str2 = (String) LIZJ("", "business", map);
        int iIntValue = ((Number) LIZJ(0, "count", map)).intValue();
        long jLongValue = ((Number) LIZJ(Long.valueOf(System.currentTimeMillis()), "timestamp", map)).longValue();
        return new C1785960wT1(iIntValue, currentUserId, str, str2, (String) LIZJ("", "data", map), jLongValue, ((Number) LIZJ(0L, "reserved_long", map)).longValue(), (String) LIZJ("", "reserved_string", map));
    }

    public static boolean LIZ(Map map, Set set) {
        if ((set instanceof Collection) && set.isEmpty()) {
            return true;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!map.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    public static Object LIZJ(Object obj, String str, Map map) {
        Object obj2 = map.get(str);
        if (obj2 != null) {
            return obj2;
        }
        return obj;
    }
}
