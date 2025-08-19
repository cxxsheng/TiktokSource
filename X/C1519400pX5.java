package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pX5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1519400pX5 {
    public final Map<Class<?>, InterfaceC1519390pX4<?>> LIZ = new LinkedHashMap();

    public final <T> T LIZ(Class<T> clazz) {
        T t2;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        InterfaceC1519390pX4 interfaceC1519390pX4 = (InterfaceC1519390pX4) ((LinkedHashMap) this.LIZ).get(clazz);
        if (interfaceC1519390pX4 == null || (t2 = (T) interfaceC1519390pX4.provideInstance()) == null || !clazz.isAssignableFrom(t2.getClass())) {
            return null;
        }
        return t2;
    }
}
