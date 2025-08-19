package X;

import android.content.pm.PackageParser;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: X.0HrA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C458170HrA {
    public static volatile boolean LIZ;
    public static Method LIZIZ;
    public static Field LIZJ;
    public static Field LIZLLL;
    public static Field LJ;
    public static Field LJFF;
    public static Field LJI;
    public static Field LJII;
    public static Field LJIIIIZZ;
    public static Field LJIIIZ;
    public static Field LJIIJ;
    public static Field LJIIJJI;
    public static Field LJIIL;
    public static Field LJIILIIL;
    public static Field LJIILJJIL;
    public static Field LJIILL;
    public static Field LJIILLIIL;
    public static Field LJIIZILJ;
    public static Field LJIJ;
    public static Field LJIJI;
    public static Field LJIJJ;

    /* JADX WARN: Removed duplicated region for block: B:27:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ() throws java.lang.SecurityException {
        /*
            boolean r0 = X.C458170HrA.LIZ
            if (r0 != 0) goto L7d
            java.lang.Class<java.lang.reflect.Field> r1 = java.lang.reflect.Field.class
            java.lang.String r0 = "accessFlags"
            java.lang.reflect.Field r0 = LIZIZ(r1, r0)
            X.C458170HrA.LIZJ = r0
            r5 = 0
            r9 = 1
            if (r0 == 0) goto L7b
            java.lang.Class<java.lang.reflect.Method> r1 = java.lang.reflect.Method.class
            java.lang.String r0 = "artMethod"
            java.lang.reflect.Field r8 = LIZIZ(r1, r0)
            if (r8 == 0) goto L7b
            java.lang.Class<android.content.IntentFilter> r2 = android.content.IntentFilter.class
            java.lang.Class[] r1 = new java.lang.Class[r9]
            java.lang.Class<android.os.Parcel> r0 = android.os.Parcel.class
            r1[r5] = r0
            r7 = 0
            java.lang.reflect.Constructor r0 = r2.getDeclaredConstructor(r1)     // Catch: java.lang.Throwable -> L7b
            r0.setAccessible(r9)     // Catch: java.lang.Throwable -> L7b
            java.lang.Object r6 = r8.get(r0)     // Catch: java.lang.Throwable -> L7b
            if (r6 == 0) goto L7b
            java.lang.Class<java.lang.Object> r2 = java.lang.Object.class
            java.lang.String r1 = "internalClone"
            java.lang.Class[] r0 = new java.lang.Class[r5]
            java.lang.reflect.Method r4 = r2.getDeclaredMethod(r1, r0)     // Catch: java.lang.Throwable -> L7b
            r4.setAccessible(r9)     // Catch: java.lang.Throwable -> L7b
            java.lang.Class<android.content.IntentFilter> r3 = android.content.IntentFilter.class
            java.lang.String r2 = "getAction"
            java.lang.Class[] r1 = new java.lang.Class[r9]
            java.lang.Class r0 = java.lang.Integer.TYPE
            r1[r5] = r0
            java.lang.reflect.Method r1 = r3.getMethod(r2, r1)     // Catch: java.lang.Throwable -> L7b
            r1.setAccessible(r9)     // Catch: java.lang.Throwable -> L7b
            java.lang.Object[] r0 = new java.lang.Object[r5]
            java.lang.Object r7 = r4.invoke(r1, r0)     // Catch: java.lang.Throwable -> L56
        L56:
            java.lang.reflect.Method r7 = (java.lang.reflect.Method) r7
            if (r7 == 0) goto L7b
            r7.setAccessible(r9)
            r8.set(r7, r6)     // Catch: java.lang.Throwable -> L7b
            X.C458170HrA.LIZIZ = r7
            boolean r0 = LIZLLL()
            if (r0 == 0) goto L7b
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 33
            if (r1 < r0) goto L7a
            java.lang.Class<android.content.pm.ApplicationInfo> r1 = android.content.pm.ApplicationInfo.class
            java.lang.String r0 = "mAppClassNamesByProcess"
            java.lang.reflect.Field r0 = LIZIZ(r1, r0)
            X.C458170HrA.LJIJJ = r0
            if (r0 == 0) goto L7b
        L7a:
            r5 = 1
        L7b:
            X.C458170HrA.LIZ = r5
        L7d:
            boolean r0 = X.C458170HrA.LIZ
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C458170HrA.LIZ():boolean");
    }

    public static boolean LIZLLL() {
        Field fieldLIZJ = LIZJ(PackageParser.Package.class, "applicationInfo");
        LIZLLL = fieldLIZJ;
        if (fieldLIZJ == null) {
            return false;
        }
        LJ(fieldLIZJ);
        Field fieldLIZJ2 = LIZJ(PackageParser.Package.class, "permissions");
        LJ = fieldLIZJ2;
        if (fieldLIZJ2 == null) {
            return false;
        }
        LJ(fieldLIZJ2);
        Field fieldLIZJ3 = LIZJ(PackageParser.Package.class, "activities");
        LJFF = fieldLIZJ3;
        if (fieldLIZJ3 == null) {
            return false;
        }
        LJ(fieldLIZJ3);
        Field fieldLIZJ4 = LIZJ(PackageParser.Package.class, "receivers");
        LJI = fieldLIZJ4;
        if (fieldLIZJ4 == null) {
            return false;
        }
        LJ(fieldLIZJ4);
        Field fieldLIZJ5 = LIZJ(PackageParser.Package.class, "providers");
        LJII = fieldLIZJ5;
        if (fieldLIZJ5 == null) {
            return false;
        }
        LJ(fieldLIZJ5);
        Field fieldLIZJ6 = LIZJ(PackageParser.Package.class, "services");
        LJIIIIZZ = fieldLIZJ6;
        if (fieldLIZJ6 == null) {
            return false;
        }
        LJ(fieldLIZJ6);
        Field fieldLIZJ7 = LIZJ(PackageParser.Package.class, "requestedPermissions");
        LJIIIZ = fieldLIZJ7;
        if (fieldLIZJ7 == null) {
            return false;
        }
        LJ(fieldLIZJ7);
        Field fieldLIZJ8 = LIZJ(PackageParser.Permission.class, "info");
        LJIIJ = fieldLIZJ8;
        if (fieldLIZJ8 == null) {
            return false;
        }
        LJ(fieldLIZJ8);
        Field fieldLIZJ9 = LIZJ(PackageParser.Service.class, "info");
        LJIIJJI = fieldLIZJ9;
        if (fieldLIZJ9 == null) {
            return false;
        }
        LJ(fieldLIZJ9);
        Field fieldLIZJ10 = LIZJ(PackageParser.Activity.class, "info");
        LJIIL = fieldLIZJ10;
        if (fieldLIZJ10 == null) {
            return false;
        }
        LJ(fieldLIZJ10);
        Field fieldLIZJ11 = LIZJ(PackageParser.Provider.class, "info");
        LJIILIIL = fieldLIZJ11;
        if (fieldLIZJ11 == null) {
            return false;
        }
        LJ(fieldLIZJ11);
        Field fieldLIZJ12 = LIZJ(PackageParser.ServiceIntentInfo.class, "service");
        LJIILJJIL = fieldLIZJ12;
        if (fieldLIZJ12 == null) {
            return false;
        }
        LJ(fieldLIZJ12);
        Field fieldLIZJ13 = LIZJ(PackageParser.ActivityIntentInfo.class, "activity");
        LJIILL = fieldLIZJ13;
        if (fieldLIZJ13 == null) {
            return false;
        }
        LJ(fieldLIZJ13);
        Field fieldLIZJ14 = LIZJ(PackageParser.ProviderIntentInfo.class, "provider");
        LJIILLIIL = fieldLIZJ14;
        if (fieldLIZJ14 == null) {
            return false;
        }
        LJ(fieldLIZJ14);
        Field fieldLIZJ15 = LIZJ(PackageParser.Component.class, "owner");
        LJIIZILJ = fieldLIZJ15;
        if (fieldLIZJ15 == null) {
            return false;
        }
        LJ(fieldLIZJ15);
        Field fieldLIZJ16 = LIZJ(PackageParser.Component.class, "intents");
        LJIJ = fieldLIZJ16;
        if (fieldLIZJ16 == null) {
            return false;
        }
        LJ(fieldLIZJ16);
        Field fieldLIZJ17 = LIZJ(PackageParser.Component.class, "className");
        LJIJI = fieldLIZJ17;
        if (fieldLIZJ17 == null) {
            return false;
        }
        LJ(fieldLIZJ17);
        return true;
    }

    public static void LJ(Field field) {
        int iIntValue;
        try {
            Object obj = LIZJ.get(field);
            if (obj != null && (iIntValue = ((Integer) obj).intValue()) != -1) {
                LIZJ.set(field, Integer.valueOf(iIntValue & (-17)));
            }
        } catch (Throwable unused) {
        }
    }

    public static Field LIZIZ(Class<?> cls, String str) {
        while (cls != null) {
            try {
                Field declaredField = cls.getDeclaredField(str);
                declaredField.setAccessible(true);
                return declaredField;
            } catch (Throwable unused) {
                cls = cls.getSuperclass();
            }
        }
        return null;
    }

    public static Field LIZJ(Class<?> cls, String str) {
        while (cls != null) {
            try {
                Field field = cls.getField(str);
                field.setAccessible(true);
                return field;
            } catch (Throwable unused) {
                cls = cls.getSuperclass();
            }
        }
        return null;
    }

    public static void LJFF(Object obj, Field field, Object obj2) {
        if (field != null && obj != null) {
            try {
                field.set(obj, obj2);
            } catch (Throwable unused) {
            }
        }
    }
}
