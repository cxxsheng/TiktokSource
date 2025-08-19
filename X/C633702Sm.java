package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: X.02Sm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C633702Sm {
    /* JADX WARN: Type inference failed for: r1v0, types: [X.02Sk] */
    public static Object LIZ(final Class cls, Object obj, final String str) {
        Object objLIZ;
        ?? r1 = new Object(cls, str) { // from class: X.02Sk
            public final Class<?> LIZ;
            public final String LIZIZ;
            public boolean LIZJ;
            public Field LIZLLL;

            public final synchronized void LIZIZ() {
                if (this.LIZJ) {
                    return;
                }
                for (Class<?> superclass = this.LIZ; superclass != null; superclass = superclass.getSuperclass()) {
                    try {
                        Field declaredField = superclass.getDeclaredField(this.LIZIZ);
                        declaredField.setAccessible(true);
                        this.LIZLLL = declaredField;
                        break;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.os.ref24.ReflectField", "pre2", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                this.LIZJ = true;
            }

            public final synchronized Object LIZ(Object obj2) {
                Field field;
                LIZIZ();
                field = this.LIZLLL;
                if (field != null) {
                    try {
                    } catch (ClassCastException e) {
                        CatcherTrace.reportThrowable(e, "c.b.os.ref24.ReflectField", "g", "java/lang/ClassCastException", ProfileManager.VERSION);
                        throw new IllegalArgumentException("unable to cast object");
                    }
                } else {
                    throw new NoSuchFieldException();
                }
                return field.get(obj2);
            }

            {
                if (cls != null && str.length() != 0) {
                    this.LIZ = cls;
                    this.LIZIZ = str;
                    return;
                }
                throw new IllegalArgumentException("Both of invoker and fieldName can not be null or nil.");
            }
        };
        synchronized (r1) {
            objLIZ = r1.LIZ(obj);
        }
        return objLIZ;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.02Sl] */
    public static Object LIZIZ(final Class cls, final String str, Object... objArr) {
        Object objLIZ;
        final Class[] clsArr = new Class[0];
        ?? r1 = new Object(cls, str, clsArr) { // from class: X.02Sl
            public final Class<?> LIZ;
            public final String LIZIZ;
            public boolean LIZJ;
            public Method LIZLLL;
            public final Class[] LJ;

            public final synchronized void LIZIZ() {
                if (this.LIZJ) {
                    return;
                }
                for (Class<?> superclass = this.LIZ; superclass != null; superclass = superclass.getSuperclass()) {
                    try {
                        Method declaredMethod = superclass.getDeclaredMethod(this.LIZIZ, this.LJ);
                        declaredMethod.setAccessible(true);
                        this.LIZLLL = declaredMethod;
                        break;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.os.ref24.ReflectMethod", "pre2", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                this.LIZJ = true;
            }

            public final synchronized Object LIZ(Object... objArr2) {
                Method method;
                LIZIZ();
                method = this.LIZLLL;
                if (method != null) {
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Method ");
                    sb.append(this.LIZIZ);
                    sb.append(" is not exists.");
                    throw new NoSuchFieldException(StringBuilderCache.release(sb));
                }
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, objArr2);
            }

            {
                if (cls != null && str.length() != 0) {
                    this.LIZ = cls;
                    this.LIZIZ = str;
                    this.LJ = clsArr;
                    return;
                }
                throw new IllegalArgumentException("Both of invoker and fieldName can not be null or nil.");
            }
        };
        synchronized (r1) {
            objLIZ = r1.LIZ(objArr);
        }
        return objLIZ;
    }
}
