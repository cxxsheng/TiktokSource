package X;

import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0IDw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C467250IDw {
    public static final ConcurrentHashMap<Class, Object> LIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<Class, InterfaceC467260IDx> LIZIZ = new ConcurrentHashMap<>();

    public static <T> T LIZ(Class<T> cls) {
        T t2;
        ConcurrentHashMap<Class, InterfaceC467260IDx> concurrentHashMap;
        InterfaceC467260IDx interfaceC467260IDx;
        ConcurrentHashMap<Class, Object> concurrentHashMap2 = LIZ;
        T t3 = (T) concurrentHashMap2.get(cls);
        if (t3 == null) {
            synchronized (concurrentHashMap2) {
                t2 = (T) concurrentHashMap2.get(cls);
                if (t2 == null && (interfaceC467260IDx = (concurrentHashMap = LIZIZ).get(cls)) != null) {
                    t2 = (T) interfaceC467260IDx.create();
                    if (t2 != null) {
                        concurrentHashMap2.put(cls, t2);
                    }
                    concurrentHashMap.remove(cls);
                }
            }
            return t2;
        }
        return t3;
    }
}
