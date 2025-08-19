package X;

import java.util.HashSet;
import java.util.Set;

/* renamed from: X.02Nw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C621702Nw {
    public static void LIZ(Class<?> cls, Set<Class<?>> set) {
        while (cls != null && cls != Object.class) {
            Class<?>[] interfaces = cls.getInterfaces();
            if (interfaces != null && interfaces.length > 0) {
                for (Class<?> cls2 : interfaces) {
                    if (((HashSet) set).add(cls2)) {
                        LIZ(cls2, set);
                    }
                }
            }
            cls = cls.getSuperclass();
        }
    }
}
