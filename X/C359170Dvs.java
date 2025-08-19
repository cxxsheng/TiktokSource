package X;

import java.util.HashMap;

/* renamed from: X.0Dvs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C359170Dvs {
    public static final HashMap<String, Integer> LIZ;

    static {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("active", 30);
        map.put("passive", 7);
        LIZ = map;
    }

    public static long LIZ() {
        Integer num = (Integer) C359080Dvj.LIZLLL().get("active");
        if (num == null && (num = LIZ.get("active")) == null) {
            return 2592000000L;
        }
        return num.intValue() * 24 * 3600 * 1000;
    }

    public static long LIZIZ() {
        Integer num = (Integer) C359080Dvj.LIZLLL().get("passive");
        if (num == null && (num = LIZ.get("passive")) == null) {
            return 604800000L;
        }
        return num.intValue() * 24 * 3000 * 1000;
    }
}
