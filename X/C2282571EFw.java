package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EFw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2282571EFw {
    public static final Map<String, Map<String, C2282731EGm>> LIZ = new LinkedHashMap();

    public static void LIZIZ(C2282731EGm preloadItem) {
        Intrinsics.checkNotNullParameter(preloadItem, "preloadItem");
        String str = preloadItem.LIZ;
        Map<String, Map<String, C2282731EGm>> map = LIZ;
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        if (linkedHashMap.get(str) == null) {
            map.put(str, new LinkedHashMap());
        }
        Map map2 = (Map) linkedHashMap.get(str);
        if (map2 != null) {
            map2.put(preloadItem.LIZLLL, preloadItem);
        }
    }

    public static C2282731EGm LIZ(String instanceId, String key) {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Intrinsics.checkNotNullParameter(key, "key");
        Map map = (Map) ((LinkedHashMap) LIZ).get(instanceId);
        if (map != null) {
            return (C2282731EGm) map.get(key);
        }
        return null;
    }
}
