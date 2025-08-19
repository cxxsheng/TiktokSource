package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: X.0jjU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1296450jjU<T> {
    public final Class<?> LIZ;
    public final String LIZIZ;
    public final Class[] LIZJ;

    public final Method LIZ(Class<?> cls) throws NoSuchMethodException, SecurityException {
        Method method;
        Class<?> cls2;
        String str = this.LIZIZ;
        if (str != null) {
            try {
                method = cls.getMethod(str, this.LIZJ);
            } catch (NoSuchMethodException unused) {
            }
            try {
                if ((method.getModifiers() & 1) == 0) {
                    method = null;
                }
            } catch (NoSuchMethodException unused2) {
            }
            if (method == null || (cls2 = this.LIZ) == null || cls2.isAssignableFrom(method.getReturnType())) {
                return method;
            }
        }
        return null;
    }

    public final void LIZJ(Object obj, Object... objArr) throws Throwable {
        try {
            Method methodLIZ = LIZ(obj.getClass());
            if (methodLIZ != null) {
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(methodLIZ, obj, objArr);
                } catch (IllegalAccessException unused) {
                }
            }
        } catch (InvocationTargetException e) {
            Throwable targetException = e.getTargetException();
            if (targetException instanceof RuntimeException) {
                throw targetException;
            }
            AssertionError assertionError = new AssertionError("Unexpected exception");
            assertionError.initCause(targetException);
            throw assertionError;
        }
    }

    public final Object LIZIZ(T t2, Object... objArr) throws NoSuchMethodException, SecurityException {
        Method methodLIZ = LIZ(t2.getClass());
        if (methodLIZ != null) {
            try {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(methodLIZ, t2, objArr);
            } catch (IllegalAccessException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Unexpectedly could not call: ");
                sb.append(methodLIZ);
                AssertionError assertionError = new AssertionError(StringBuilderCache.release(sb));
                assertionError.initCause(e);
                throw assertionError;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Method ");
        sb2.append(this.LIZIZ);
        sb2.append(" not supported for object ");
        sb2.append(t2);
        throw new AssertionError(StringBuilderCache.release(sb2));
    }

    public C1296450jjU(Class<?> cls, String str, Class... clsArr) {
        this.LIZ = cls;
        this.LIZIZ = str;
        this.LIZJ = clsArr;
    }
}
