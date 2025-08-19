package X;

import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0jON, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1283360jON {
    public static final ConcurrentHashMap<Class, Object> LIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<Class, InterfaceC1283350jOM<?>> LIZIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<Class, InterfaceC1283370jOO> LIZJ = new ConcurrentHashMap<>();

    public static <T> T LIZ(Class<T> cls) {
        ConcurrentHashMap<Class, Object> concurrentHashMap = LIZ;
        T t2 = (T) concurrentHashMap.get(cls);
        if (t2 == null) {
            synchronized (C1283360jON.class) {
                ConcurrentHashMap<Class, InterfaceC1283350jOM<?>> concurrentHashMap2 = LIZIZ;
                InterfaceC1283350jOM<?> interfaceC1283350jOM = concurrentHashMap2.get(cls);
                if (interfaceC1283350jOM != null) {
                    t2 = (T) interfaceC1283350jOM.create();
                    concurrentHashMap2.remove(cls);
                    if (t2 != null) {
                        concurrentHashMap.put(cls, t2);
                        ConcurrentHashMap<Class, InterfaceC1283370jOO> concurrentHashMap3 = LIZJ;
                        InterfaceC1283370jOO interfaceC1283370jOO = concurrentHashMap3.get(cls);
                        if (interfaceC1283370jOO != null) {
                            interfaceC1283370jOO.LIZ();
                            concurrentHashMap3.remove(cls);
                        }
                        return t2;
                    }
                }
                return t2;
            }
        }
        return t2;
    }

    public static <T> void LIZIZ(Class<T> cls, InterfaceC1283350jOM<T> interfaceC1283350jOM) {
        LIZIZ.put(cls, interfaceC1283350jOM);
    }
}
