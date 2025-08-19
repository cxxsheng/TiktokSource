package X;

import java.util.HashMap;
import java.util.Map;

/* renamed from: X.02Nt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C621402Nt {
    public static final Map<Class<?>, Class<?>> LIZ;
    public static final Map<Class<?>, Class<?>> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Class cls = Integer.TYPE;
        Class cls2 = Long.TYPE;
        Class cls3 = Float.TYPE;
        LIZ = new HashMap();
        HashMap map = new HashMap();
        LIZIZ = map;
        map.put(Boolean.TYPE, Boolean.class);
        map.put(Byte.TYPE, Byte.class);
        map.put(Character.TYPE, Character.class);
        map.put(Short.TYPE, Short.class);
        map.put(cls, Integer.class);
        map.put(cls2, Long.class);
        map.put(Double.TYPE, Double.class);
        map.put(cls3, Float.class);
        Class cls4 = Void.TYPE;
        map.put(cls4, cls4);
        for (Object obj : map.keySet()) {
            Class<?> cls5 = LIZIZ.get(obj);
            if (cls5 != null && !obj.equals(cls5)) {
                LIZ.put(cls5, obj);
            }
        }
    }
}
