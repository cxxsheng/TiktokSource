package X;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pCM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1506550pCM implements InterfaceC1506560pCN {
    public final ConcurrentHashMap<Class<?>, InterfaceC1506530pCK<?>> LIZ = new ConcurrentHashMap<>();

    public final Map<Class<?>, Object> LIZIZ() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        for (Map.Entry<Class<?>, InterfaceC1506530pCK<?>> entry : this.LIZ.entrySet()) {
            concurrentHashMap.put(entry.getKey(), entry.getValue().provideInstance());
        }
        return concurrentHashMap;
    }

    public final <T> T LIZ(Class<T> clazz) {
        T t2;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        InterfaceC1506530pCK<?> interfaceC1506530pCK = this.LIZ.get(clazz);
        if (interfaceC1506530pCK == null || (t2 = (T) interfaceC1506530pCK.provideInstance()) == null || !clazz.isAssignableFrom(t2.getClass())) {
            return null;
        }
        return t2;
    }

    public final <T> void LIZJ(Class<T> clazz, T t2) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (t2 != null) {
            this.LIZ.put(clazz, new C1506540pCL(t2));
        }
    }
}
