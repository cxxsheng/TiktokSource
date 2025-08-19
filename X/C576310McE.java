package X;

import android.content.Context;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0McE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C576310McE {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(WeakHashMap weakHashMap, Context context, String key) {
        Intrinsics.checkNotNullParameter(weakHashMap, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        Map map = (Map) weakHashMap.get(context);
        if (map != null) {
            map.remove(key);
        }
    }

    public static void LIZ(WeakHashMap weakHashMap, Context context, String key, String value) {
        Intrinsics.checkNotNullParameter(weakHashMap, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Map linkedHashMap = (Map) weakHashMap.get(context);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap();
            weakHashMap.put(context, linkedHashMap);
        }
        Set linkedHashSet = (Set) linkedHashMap.get(key);
        if (linkedHashSet == null) {
            linkedHashSet = new LinkedHashSet();
            linkedHashMap.put(key, linkedHashSet);
        }
        linkedHashSet.add(value);
    }

    public static boolean LIZIZ(WeakHashMap weakHashMap, Context context, String key, String value) {
        Set set;
        Intrinsics.checkNotNullParameter(weakHashMap, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Map map = (Map) weakHashMap.get(context);
        if (map != null && (set = (Set) map.get(key)) != null && set.contains(value)) {
            return true;
        }
        return false;
    }
}
