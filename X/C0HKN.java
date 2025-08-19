package X;

import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0HKN, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HKN {
    public static final ConcurrentHashMap<Class, Object> LIZ = new ConcurrentHashMap<>();

    public static <T> T LIZ(Class<T> cls, C0HKJ c0hkj) {
        T t2;
        ConcurrentHashMap<Class, Object> concurrentHashMap = LIZ;
        T t3 = (T) concurrentHashMap.get(cls);
        if (t3 == null) {
            synchronized (C0HKN.class) {
                t2 = (T) concurrentHashMap.get(cls);
                if (t2 == null && (t2 = (T) c0hkj.create(cls)) != null) {
                    concurrentHashMap.put(cls, t2);
                }
            }
            return t2;
        }
        return t3;
    }
}
