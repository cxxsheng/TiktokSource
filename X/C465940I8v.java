package X;

import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0I8v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C465940I8v {
    public static final ConcurrentHashMap<String, C465940I8v> LIZIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<Class, Object> LIZ = new ConcurrentHashMap<>();

    public C465940I8v() {
        new ConcurrentHashMap();
    }

    public static <T> T LIZ(Class<T> cls, String str) {
        C465940I8v c465940I8v = LIZIZ.get(str);
        if (c465940I8v != null) {
            return (T) c465940I8v.LIZ.get(cls);
        }
        return null;
    }

    public static <T> void LIZIZ(Class<T> cls, T t2, String str) {
        ConcurrentHashMap<String, C465940I8v> concurrentHashMap = LIZIZ;
        C465940I8v c465940I8v = concurrentHashMap.get(str);
        if (c465940I8v == null) {
            c465940I8v = new C465940I8v();
            concurrentHashMap.put(str, c465940I8v);
        }
        c465940I8v.LIZ.put(cls, t2);
    }
}
