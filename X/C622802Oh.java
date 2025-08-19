package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.02Oh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C622802Oh {
    public static final Map<String, Method> LIZ = new HashMap();

    public static Method LIZJ(String str) throws SecurityException {
        Method method;
        Map<String, Method> map = LIZ;
        synchronized (map) {
            method = (Method) ((HashMap) map).get(str);
        }
        if (method != null) {
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            return method;
        }
        return null;
    }

    public static Object LIZLLL(Class cls, Object... objArr) throws NoSuchMethodException, SecurityException {
        Object[] objArr2;
        Class<?>[] clsArr;
        Class<?> cls2;
        if (objArr.length > 0) {
            objArr2 = objArr;
        } else {
            objArr2 = C622902Oi.LIZ;
        }
        if (objArr.length == 0) {
            clsArr = C622902Oi.LIZIZ;
        } else {
            clsArr = new Class[objArr.length];
            for (int i = 0; i < objArr.length; i++) {
                Object obj = objArr[i];
                if (obj == null) {
                    cls2 = null;
                } else {
                    cls2 = obj.getClass();
                }
                clsArr[i] = cls2;
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append(cls.toString());
        sb.append("#currentActivityThread");
        if (clsArr.length > 0) {
            for (Class<?> cls3 : clsArr) {
                sb.append(cls3.toString());
                sb.append("#");
            }
        } else {
            sb.append(Void.class.toString());
        }
        String string = sb.toString();
        Method methodLIZJ = LIZJ(string);
        if (methodLIZJ == null) {
            try {
                methodLIZJ = cls.getMethod("currentActivityThread", clsArr);
                C623002Oj.LIZJ(methodLIZJ);
                Map<String, Method> map = LIZ;
                synchronized (map) {
                    ((HashMap) map).put(string, methodLIZJ);
                }
            } catch (NoSuchMethodException e) {
                CatcherTrace.reportThrowable(e, "c.b.mon.uti.MethodUtils", "findMatchingAccessibleMethod", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                methodLIZJ = LIZ(cls, string, clsArr);
            }
        }
        if (methodLIZJ != null) {
            if (objArr2.length <= 0) {
                objArr2 = C622902Oi.LIZ;
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(methodLIZJ, null, objArr2);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("No such accessible method: ");
        sb2.append("currentActivityThread");
        sb2.append("() on object: ");
        sb2.append(cls.getName());
        throw new NoSuchMethodException(StringBuilderCache.release(sb2));
    }

    public static Method LIZIZ(Class<?> cls, String str, Class<?>... clsArr) {
        while (cls != null) {
            Class<?>[] interfaces = cls.getInterfaces();
            for (int i = 0; i < interfaces.length; i++) {
                if (Modifier.isPublic(interfaces[i].getModifiers())) {
                    try {
                        return interfaces[i].getDeclaredMethod(str, clsArr);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.mon.uti.MethodUtils", "getAccessibleMethodFromInterfaceNest", "java/lang/Exception", ProfileManager.VERSION);
                        Method methodLIZIZ = LIZIZ(interfaces[i], str, clsArr);
                        if (methodLIZIZ != null) {
                            return methodLIZIZ;
                        }
                    }
                }
            }
            cls = cls.getSuperclass();
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00a1, code lost:
    
        r9 = r1.getMethod(r3, r2);
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00d1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00d1 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.reflect.Method LIZ(java.lang.Class r12, java.lang.String r13, java.lang.Class... r14) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C622802Oh.LIZ(java.lang.Class, java.lang.String, java.lang.Class[]):java.lang.reflect.Method");
    }
}
