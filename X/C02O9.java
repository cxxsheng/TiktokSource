package X;

import java.util.HashSet;

/* renamed from: X.02O9, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02O9 {
    public static final Object[] LIZ = new Object[0];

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
