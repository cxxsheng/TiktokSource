package X;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: X.14RL, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14RL {
    public static Method LIZ = null;
    public static Field LIZIZ = null;
    public static Method LIZJ = null;
    public static Class LIZLLL = null;
    public static Method LJ = null;
    public static Field LJFF = null;
    public static Class LJI = null;
    public static Method LJII = null;
    public static Field LJIIIIZZ = null;
    public static Field LJIIIZ = null;
    public static Field LJIIJ = null;
    public static Method LJIIJJI = null;
    public static Field LJIIL = null;
    public static Field LJIILIIL = null;
    public static int LJIILJJIL = -1;
    public static boolean LJIILL;

    public static void LIZ(Field field) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (LJIIL == null) {
            Field fieldLIZIZ = C639502Us.LIZIZ(Field.class, "accessFlags");
            LJIIL = fieldLIZIZ;
            fieldLIZIZ.setAccessible(true);
        }
        Field field2 = LJIIL;
        field2.set(field, Integer.valueOf(((Integer) field2.get(field)).intValue() & (-17)));
    }
}
