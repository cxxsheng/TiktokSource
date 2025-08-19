package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;

/* renamed from: X.02Oq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C623702Oq {
    public final Object LIZ;
    public final boolean LIZIZ;

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public final String toString() {
        return this.LIZ.toString();
    }

    public final Class<?> LJIIIZ() {
        if (this.LIZIZ) {
            return (Class) this.LIZ;
        }
        return this.LIZ.getClass();
    }

    public final C623702Oq LIZIZ() throws SecurityException {
        Object[] objArr = new Object[0];
        try {
            return LJI(this.LIZ, LIZJ(), objArr);
        } catch (NoSuchMethodException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.route_monitor.ut.Reflect", "cal", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            try {
                LJIIIIZZ();
                throw null;
            } catch (NoSuchMethodException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.route_monitor.ut.Reflect", "cal", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                throw new RuntimeException(e2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.reflect.Method LIZJ() throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        /*
            r8 = this;
            java.lang.String r6 = "get"
            java.lang.Class r7 = r8.LJIIIZ()
            r5 = 0
            java.lang.reflect.Method r0 = r7.getMethod(r6, r5)     // Catch: java.lang.NoSuchMethodException -> Lc
            return r0
        Lc:
            r0 = move-exception
            java.lang.String r4 = "c.s.a.u.route_monitor.ut.Reflect"
            java.lang.String r3 = "exactMethod"
            java.lang.String r2 = "java/lang/NoSuchMethodException"
            java.lang.String r1 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r3, r2, r1)
        L18:
            java.lang.reflect.Method r0 = r7.getDeclaredMethod(r6, r5)     // Catch: java.lang.NoSuchMethodException -> L1d
            return r0
        L1d:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r3, r2, r1)
            java.lang.Class r7 = r7.getSuperclass()
            if (r7 != 0) goto L18
            java.lang.Class r0 = r8.LJIIIZ()
            java.lang.reflect.Method[] r4 = r0.getMethods()
            int r3 = r4.length
            r2 = 0
        L31:
            if (r2 >= r3) goto L49
            r1 = r4[r2]
            java.lang.String r0 = r1.getName()
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L46
            java.lang.Class[] r0 = r1.getParameterTypes()
            if (r0 == 0) goto L46
            throw r5
        L46:
            int r2 = r2 + 1
            goto L31
        L49:
            java.lang.NoSuchMethodException r0 = new java.lang.NoSuchMethodException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C623702Oq.LIZJ():java.lang.reflect.Method");
    }

    public final Method LJIIIIZZ() throws NoSuchMethodException, SecurityException {
        Class<?> clsLJIIIZ = LJIIIZ();
        for (Method method : clsLJIIIZ.getMethods()) {
            LJFF(method);
        }
        do {
            for (Method method2 : clsLJIIIZ.getDeclaredMethods()) {
                LJFF(method2);
            }
            clsLJIIIZ = clsLJIIIZ.getSuperclass();
        } while (clsLJIIIZ != null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No similar method ");
        sb.append(FetchV3Method.METHOD_GET);
        sb.append(" with params ");
        sb.append(Arrays.toString((Object[]) null));
        sb.append(" could be found on type ");
        sb.append(LJIIIZ());
        sb.append(".");
        throw new NoSuchMethodException(StringBuilderCache.release(sb));
    }

    public C623702Oq(Object obj) {
        this.LIZ = obj;
    }

    public C623702Oq(Class<?> cls) {
        this.LIZ = cls;
        this.LIZIZ = true;
    }

    public static boolean LJFF(Method method) {
        if (!method.getName().equals(FetchV3Method.METHOD_GET)) {
            return false;
        }
        method.getParameterTypes();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C623702Oq) {
            return this.LIZ.equals(((C623702Oq) obj).LIZ);
        }
        return false;
    }

    public static <T extends AccessibleObject> T LIZ(T t2) throws SecurityException {
        if (t2 == null) {
            return null;
        }
        if (t2 instanceof Member) {
            Member member = (Member) t2;
            if (Modifier.isPublic(member.getModifiers()) && Modifier.isPublic(member.getDeclaringClass().getModifiers())) {
                return t2;
            }
        }
        if (!t2.isAccessible()) {
            t2.setAccessible(true);
        }
        return t2;
    }

    public final void LJII(Object obj) throws IllegalAccessException, IllegalArgumentException {
        try {
            Field fieldLJ = LJ("mInstance", new Class[0]);
            Object obj2 = this.LIZ;
            if (obj instanceof C623702Oq) {
                obj = ((C623702Oq) obj).LIZ;
            }
            fieldLJ.set(obj2, obj);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.route_monitor.ut.Reflect", "se", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public final C623702Oq LIZLLL(String str, Class<?>... clsArr) {
        try {
            return new C623702Oq(LJ(str, clsArr).get(this.LIZ));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.route_monitor.ut.Reflect", "field", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public final Field LJ(String str, Class<?>... clsArr) {
        Class<?> clsLJIIIZ = LJIIIZ();
        if (clsArr.length <= 0) {
            try {
                return clsLJIIIZ.getField(str);
            } catch (NoSuchFieldException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.route_monitor.ut.Reflect", "field0", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                do {
                    try {
                        return (Field) LIZ(clsLJIIIZ.getDeclaredField(str));
                    } catch (NoSuchFieldException e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.route_monitor.ut.Reflect", "field0", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                        clsLJIIIZ = clsLJIIIZ.getSuperclass();
                    }
                } while (clsLJIIIZ != null);
                throw new RuntimeException(e);
            }
        }
        do {
            try {
                for (Field field : clsLJIIIZ.getDeclaredFields()) {
                    Class<?> type = field.getType();
                    if (type != null && type.getName().equals(clsArr[0].getName()) && field.getName().equals(str)) {
                        return (Field) LIZ(field);
                    }
                }
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.route_monitor.ut.Reflect", "field0", "java/lang/Exception", ProfileManager.VERSION);
            }
            clsLJIIIZ = clsLJIIIZ.getSuperclass();
        } while (clsLJIIIZ != null);
        throw new RuntimeException("NoSuchFieldException");
    }

    public static C623702Oq LJI(Object obj, Method method, Object... objArr) {
        try {
            LIZ(method);
            if (method.getReturnType() == Void.TYPE) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, objArr);
                return new C623702Oq(obj);
            }
            return new C623702Oq(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, objArr));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.route_monitor.ut.Reflect", "on", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }
}
