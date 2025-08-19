package X;

import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0NxN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C614900NxN {
    public static C614920NxP LIZ(Map map) {
        if (map != null && !map.isEmpty()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                linkedHashMap.put(C616410Nzo.LIZ(str), entry.getValue());
            }
            return new C614920NxP(linkedHashMap);
        }
        return null;
    }
}
