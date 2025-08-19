package X;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mGG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1393650mGG {
    public final HashMap<Class<?>, Object> LIZ = new HashMap<>();

    public final <T> T LIZ(Class<T> clz) {
        Intrinsics.checkNotNullParameter(clz, "clz");
        T t2 = (T) this.LIZ.get(clz);
        if (t2 != null) {
            return t2;
        }
        return null;
    }

    public final void LIZIZ(Class<?> clz, Object instant) {
        Intrinsics.checkNotNullParameter(clz, "clz");
        Intrinsics.checkNotNullParameter(instant, "instant");
        this.LIZ.put(clz, instant);
    }
}
