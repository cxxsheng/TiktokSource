package X;

/* renamed from: X.02TJ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02TJ {
    public static final Object[] LIZ = new Object[0];
    public static final Class<?>[] LIZIZ = new Class[0];

    public static Class<?>[] LIZ(Object... objArr) {
        Class<?> cls;
        if (objArr.length == 0) {
            return LIZIZ;
        }
        Class<?>[] clsArr = new Class[objArr.length];
        for (int i = 0; i < objArr.length; i++) {
            Object obj = objArr[i];
            if (obj == null) {
                cls = null;
            } else {
                cls = obj.getClass();
            }
            clsArr[i] = cls;
        }
        return clsArr;
    }
}
