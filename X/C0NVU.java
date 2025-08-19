package X;

import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0NVU, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NVU {
    public static final Map<Long, C599500NWn> LIZ = new LinkedHashMap();
    public static final Map<Long, C0NVT> LIZIZ = new LinkedHashMap();

    public static C599500NWn LIZ(Long l) {
        return (C599500NWn) ((LinkedHashMap) LIZ).get(l);
    }

    public static C0NVT LIZIZ(Long l) {
        if (l == null) {
            return null;
        }
        Map<Long, C0NVT> map = LIZIZ;
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        if (linkedHashMap.get(l) == null) {
            map.put(l, new C0NVT());
        }
        return (C0NVT) linkedHashMap.get(l);
    }
}
