package X;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.08vi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2316708vi {
    public static final HashMap<String, Map<String, String>> LIZ = new HashMap<>();

    public static Map LIZ(String str) {
        if (str == null) {
            return new LinkedHashMap();
        }
        return LIZ.get(str);
    }
}
