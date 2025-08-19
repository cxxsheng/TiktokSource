package X;

import java.lang.reflect.Method;

/* renamed from: X.19uw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21733919uw {
    public static final Method LIZ;
    public static final Method LIZIZ;
    public static final Method LIZJ;

    static {
        try {
            LIZ = Class.class.getDeclaredMethod("getDeclaredField", String.class);
            LIZIZ = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
            LIZJ = Class.class.getDeclaredMethod("getDeclaredConstructor", Class[].class);
        } catch (Throwable unused) {
        }
    }
}
