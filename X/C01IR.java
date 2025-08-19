package X;

import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.01IR, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01IR {
    public static final Map<String, String> LIZ(Map<String, ? extends Object> map) {
        String string;
        if (map == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value == null || (string = value.toString()) == null) {
                string = "";
            }
            linkedHashMap.put(key, string);
        }
        return linkedHashMap;
    }
}
