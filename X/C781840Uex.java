package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uex, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C781840Uex {
    public final Map<Class<?>, Object> LIZ = new LinkedHashMap();

    public final <T> T LIZ(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        T t2 = (T) ((LinkedHashMap) this.LIZ).get(clazz);
        if (t2 == null) {
            return null;
        }
        return t2;
    }

    public final void LIZIZ(Class<?> clazz, Object obj) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (obj == null) {
            return;
        }
        this.LIZ.put(clazz, obj);
    }
}
