package X;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* renamed from: X.1HAw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2357711HAw {
    public static final Unsafe LIZ;
    public static final boolean LIZIZ;

    public static boolean LIZIZ() {
        if (LIZ != null && !LIZIZ) {
            return true;
        }
        return false;
    }

    static {
        boolean z;
        if (System.getProperty("rx.unsafe-disable") != null) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
        Unsafe unsafe = null;
        try {
            Field declaredField = Unsafe.class.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            unsafe = (Unsafe) declaredField.get(null);
        } catch (Throwable unused) {
        }
        LIZ = unsafe;
    }

    public static long LIZ(Class<?> cls, String str) throws NoSuchFieldException {
        try {
            return LIZ.objectFieldOffset(cls.getDeclaredField(str));
        } catch (NoSuchFieldException e) {
            InternalError internalError = new InternalError();
            internalError.initCause(e);
            throw internalError;
        }
    }
}
