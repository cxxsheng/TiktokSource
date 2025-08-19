package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qEZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1546360qEZ {
    public final Map<Class<?>, InterfaceC1546440qEh<?>> LIZ = new LinkedHashMap();

    public final <T> T LIZ(Class<T> clazz) {
        T t2;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        InterfaceC1546440qEh interfaceC1546440qEh = (InterfaceC1546440qEh) ((LinkedHashMap) this.LIZ).get(clazz);
        if (interfaceC1546440qEh == null || (t2 = (T) interfaceC1546440qEh.provideInstance()) == null || !clazz.isAssignableFrom(t2.getClass())) {
            return null;
        }
        return t2;
    }

    public final <T> void LIZIZ(Class<T> clazz, InterfaceC1546440qEh<? extends T> provider) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(provider, "provider");
        InterfaceC1546440qEh interfaceC1546440qEh = (InterfaceC1546440qEh) ((LinkedHashMap) this.LIZ).get(clazz);
        if (interfaceC1546440qEh != null) {
            interfaceC1546440qEh.release();
        }
        this.LIZ.put(clazz, provider);
    }
}
