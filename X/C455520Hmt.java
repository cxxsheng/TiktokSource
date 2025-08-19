package X;

import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0Hmt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C455520Hmt {
    public static final ConcurrentHashMap<Class, Object> LIZ;

    static {
        ConcurrentHashMap<Class, Object> concurrentHashMap = new ConcurrentHashMap<>();
        LIZ = concurrentHashMap;
        C455510Hms c455510Hms = new C455510Hms();
        concurrentHashMap.put(InterfaceC455540Hmv.class, c455510Hms);
        concurrentHashMap.put(InterfaceC455570Hmy.class, c455510Hms);
        concurrentHashMap.put(InterfaceC455550Hmw.class, c455510Hms);
    }

    public static <T extends InterfaceC455310HmY> T LIZ(Class<T> cls) {
        T t2;
        ConcurrentHashMap<Class, Object> concurrentHashMap = LIZ;
        T t3 = (T) concurrentHashMap.get(cls);
        if (t3 == null) {
            synchronized (concurrentHashMap) {
                t2 = (T) concurrentHashMap.get(cls);
            }
            return t2;
        }
        return t3;
    }
}
