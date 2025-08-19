package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.02OB, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02OB {
    public static final Map<String, Method> LIZ = new HashMap();

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a0, code lost:
    
        r1 = r1.getMethod(r3, r2);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.reflect.Method LIZIZ(java.lang.Class r7, java.lang.Class... r8) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        /*
            java.lang.String r4 = "getLifecycleStateRequest"
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r0 = r7.toString()
            r6.append(r0)
            java.lang.String r5 = "#"
            java.lang.String r0 = "#getLifecycleStateRequest"
            r6.append(r0)
            int r0 = r8.length
            r3 = 0
            if (r0 <= 0) goto L2c
            int r2 = r8.length
            r1 = 0
        L1b:
            if (r1 >= r2) goto L35
            r0 = r8[r1]
            java.lang.String r0 = r0.toString()
            r6.append(r0)
            r6.append(r5)
            int r1 = r1 + 1
            goto L1b
        L2c:
            java.lang.Class<java.lang.Void> r0 = java.lang.Void.class
            java.lang.String r0 = r0.toString()
            r6.append(r0)
        L35:
            java.lang.String r5 = r6.toString()
            java.util.Map<java.lang.String, java.lang.reflect.Method> r1 = X.C02OB.LIZ
            monitor-enter(r1)
            r0 = r1
            java.util.HashMap r0 = (java.util.HashMap) r0     // Catch: java.lang.Throwable -> Lc2
            java.lang.Object r2 = r0.get(r5)     // Catch: java.lang.Throwable -> Lc2
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch: java.lang.Throwable -> Lc2
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lc2
            r1 = 1
            if (r2 == 0) goto L53
            boolean r0 = r2.isAccessible()
            if (r0 != 0) goto L52
            r2.setAccessible(r1)
        L52:
            return r2
        L53:
            java.lang.reflect.Method r1 = r7.getMethod(r4, r8)
            java.util.Map<java.lang.Class<?>, java.lang.Class<?>> r0 = X.C621402Nt.LIZ
            if (r1 == 0) goto L6c
            int r0 = r1.getModifiers()
            boolean r0 = java.lang.reflect.Modifier.isPublic(r0)
            if (r0 == 0) goto L6c
            boolean r0 = r1.isSynthetic()
            if (r0 != 0) goto L6c
            r3 = 1
        L6c:
            if (r3 == 0) goto Lb1
            java.lang.Class r4 = r1.getDeclaringClass()
            int r0 = r4.getModifiers()
            boolean r0 = java.lang.reflect.Modifier.isPublic(r0)
            if (r0 != 0) goto Lb2
            java.lang.String r3 = r1.getName()
            java.lang.Class[] r2 = r1.getParameterTypes()
            java.lang.reflect.Method r1 = LIZ(r4, r3, r2)
            if (r1 != 0) goto Lb2
            java.lang.Class r1 = r4.getSuperclass()
        L8e:
            if (r1 == 0) goto Lb1
            int r0 = r1.getModifiers()
            boolean r0 = java.lang.reflect.Modifier.isPublic(r0)
            if (r0 == 0) goto L9b
            goto La0
        L9b:
            java.lang.Class r1 = r1.getSuperclass()
            goto L8e
        La0:
            java.lang.reflect.Method r1 = r1.getMethod(r3, r2)     // Catch: java.lang.Throwable -> La5
            goto Lb2
        La5:
            r4 = move-exception
            java.lang.String r3 = "c.s.ali19.mon.ref24.MethodUtils"
            java.lang.String r2 = "getMethodFromSuperclass"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        Lb1:
            r1 = 0
        Lb2:
            java.util.Map<java.lang.String, java.lang.reflect.Method> r2 = X.C02OB.LIZ
            monitor-enter(r2)
            if (r1 == 0) goto Lbd
            r0 = r2
            java.util.HashMap r0 = (java.util.HashMap) r0     // Catch: java.lang.Throwable -> Lbf
            r0.put(r5, r1)     // Catch: java.lang.Throwable -> Lbf
        Lbd:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lbf
            return r1
        Lbf:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lbf
            throw r0
        Lc2:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lc2
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C02OB.LIZIZ(java.lang.Class, java.lang.Class[]):java.lang.reflect.Method");
    }

    public static Method LIZ(Class<?> cls, String str, Class<?>... clsArr) {
        while (cls != null) {
            Class<?>[] interfaces = cls.getInterfaces();
            int length = interfaces.length;
            for (int i = 0; i < length; i++) {
                if (Modifier.isPublic(interfaces[i].getModifiers())) {
                    try {
                        return interfaces[i].getDeclaredMethod(str, clsArr);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.ali19.mon.ref24.MethodUtils", "getMethodFromInterfaces", "java/lang/Throwable", ProfileManager.VERSION);
                        Method methodLIZ = LIZ(interfaces[i], str, clsArr);
                        if (methodLIZ != null) {
                            return methodLIZ;
                        }
                    }
                }
            }
            cls = cls.getSuperclass();
        }
        return null;
    }
}
