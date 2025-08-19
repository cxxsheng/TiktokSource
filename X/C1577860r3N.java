package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r3N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1577860r3N {
    public final Map<Class<?>, C1577850r3M<?>> LIZ = new LinkedHashMap();

    public final <T extends AbstractC1579430r5u> C1577850r3M<T> LIZIZ(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Object obj = ((LinkedHashMap) this.LIZ).get(clazz);
        if (obj instanceof C1577850r3M) {
            return (C1577850r3M) obj;
        }
        return null;
    }

    public final <T extends AbstractC1579430r5u> void LIZ(Class<T> clazz, T factor, boolean z) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(factor, "factor");
        this.LIZ.put(clazz, new C1577850r3M<>(factor, z));
    }
}
