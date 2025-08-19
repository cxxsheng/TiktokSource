package X;

import java.lang.reflect.Method;

/* renamed from: X.02UR, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02UR {
    public static final Method LIZ;

    static {
        try {
            LIZ = Class.class.getDeclaredMethod("getDeclaredField", String.class);
            Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
            Class.class.getDeclaredMethod("getDeclaredConstructor", Class[].class);
        } catch (Throwable unused) {
        }
    }
}
