package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JdD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C500480JdD {
    public static final Map<String, String> LIZ = new LinkedHashMap();
    public static final Map<String, Map<String, Long>> LIZIZ = new LinkedHashMap();

    public static void LIZ(long j, String business, String key) {
        Intrinsics.checkNotNullParameter(business, "business");
        Intrinsics.checkNotNullParameter(key, "key");
        Map map = (Map) ((LinkedHashMap) LIZIZ).get(business);
        if (map != null && map.get(key) == null) {
            map.put(key, Long.valueOf(j));
        }
    }
}
