package X;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qSR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1554960qSR {
    public final Map<Class<?>, InterfaceC1554990qSU<?>> LIZ = new ConcurrentHashMap();

    public final <T> void LIZ(Class<T> clazz, final T t2) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        InterfaceC1554990qSU<T> interfaceC1554990qSU = new InterfaceC1554990qSU<T>(t2) { // from class: X.0qST
            public T LIZ;

            @Override // X.InterfaceC1554990qSU
            public final void release() {
                this.LIZ = null;
            }

            @Override // X.InterfaceC1554990qSU
            public final T provideInstance() {
                return this.LIZ;
            }

            {
                this.LIZ = t2;
            }
        };
        InterfaceC1554990qSU<T> interfaceC1554990qSU2 = (InterfaceC1554990qSU) ((ConcurrentHashMap) this.LIZ).get(clazz);
        if (interfaceC1554990qSU2 != null && interfaceC1554990qSU2 != interfaceC1554990qSU) {
            interfaceC1554990qSU2.release();
        }
        ((ConcurrentHashMap) this.LIZ).put(clazz, interfaceC1554990qSU);
    }
}
