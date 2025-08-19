package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qEf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1546420qEf {
    public final Map<Class<?>, InterfaceC1546430qEg<?>> LIZ = new LinkedHashMap();

    public final <T> T LIZ(Class<T> clazz) {
        T t2;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        InterfaceC1546430qEg interfaceC1546430qEg = (InterfaceC1546430qEg) ((LinkedHashMap) this.LIZ).get(clazz);
        if (interfaceC1546430qEg == null || (t2 = (T) interfaceC1546430qEg.provideInstance()) == null || !clazz.isAssignableFrom(t2.getClass())) {
            return null;
        }
        return t2;
    }

    public final <T> void LIZIZ(Class<T> clazz, InterfaceC1546430qEg<T> provider) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(provider, "provider");
        InterfaceC1546430qEg interfaceC1546430qEg = (InterfaceC1546430qEg) ((LinkedHashMap) this.LIZ).get(clazz);
        if (interfaceC1546430qEg != null) {
            interfaceC1546430qEg.release();
        }
        this.LIZ.put(clazz, provider);
    }
}
