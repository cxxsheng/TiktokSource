package X;

import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0NxO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C614910NxO {
    public static C0O0D LIZ(Map map) {
        if (map == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            linkedHashMap.put(C616410Nzo.LIZ(str), entry.getValue());
        }
        return new C0O0D(linkedHashMap);
    }
}
