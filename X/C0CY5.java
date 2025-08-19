package X;

import java.util.HashMap;

/* renamed from: X.0CY5, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CY5 {
    public static final HashMap<String, Integer> LIZ;

    static {
        HashMap<String, Integer> map = new HashMap<>();
        LIZ = map;
        map.put("xx", 12334);
    }

    public static Integer LIZ(String str) {
        return LIZ.get(str);
    }
}
