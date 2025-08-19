package X;

import java.util.HashSet;

/* renamed from: X.02OJ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02OJ {
    public static void LIZ(Class<?> cls, HashSet<Class<?>> hashSet) {
        while (cls != null) {
            for (Class<?> cls2 : cls.getInterfaces()) {
                if (hashSet.add(cls2)) {
                    LIZ(cls2, hashSet);
                }
            }
            cls = cls.getSuperclass();
        }
    }
}
