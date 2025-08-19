package X;

import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0fLE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1127650fLE {
    public static final ConcurrentHashMap<Class, Object> LIZ = new ConcurrentHashMap<>();

    public static <T> T LIZ(Class<T> cls) {
        return (T) LIZ.get(cls);
    }

    public static <T> void LIZIZ(Class<T> cls, T t2) {
        ConcurrentHashMap<Class, Object> concurrentHashMap = LIZ;
        if (!concurrentHashMap.containsKey(cls)) {
            concurrentHashMap.put(cls, t2);
        }
    }
}
