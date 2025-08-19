package X;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PFm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C646030PFm {
    public static final ConcurrentHashMap<Class<?>, Object> LIZ = new ConcurrentHashMap<>();

    @JvmStatic
    public static final <T extends C0PEI> T LIZ(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Object obj = LIZ.get(clazz);
        if (obj == null) {
            return null;
        }
        return (T) obj;
    }

    @JvmStatic
    public static final <T extends C0PEI> void LIZIZ(Class<T> clazz, T instance) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(instance, "instance");
        LIZ.put(clazz, instance);
    }
}
