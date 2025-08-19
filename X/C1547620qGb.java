package X;

import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0qGb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1547620qGb {
    public static final ConcurrentHashMap<Class, InterfaceC1547630qGc> LIZ;

    static {
        ConcurrentHashMap<Class, InterfaceC1547630qGc> concurrentHashMap = new ConcurrentHashMap<>();
        LIZ = concurrentHashMap;
        concurrentHashMap.put(InterfaceC1549010qIq.class, new InterfaceC1547630qGc<InterfaceC1549010qIq>() { // from class: X.0qGa
            @Override // X.InterfaceC1547630qGc
            public final void provide() {
            }
        });
    }

    public static <T> T LIZ(Class<T> cls) {
        InterfaceC1547630qGc interfaceC1547630qGc = LIZ.get(cls);
        if (interfaceC1547630qGc != null) {
            interfaceC1547630qGc.provide();
            return (T) C1547600qGZ.LIZ;
        }
        return null;
    }
}
