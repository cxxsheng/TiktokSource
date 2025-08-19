package X;

import com.GlobalProxyLancet;
import com.google.common.collect.ImmutableMap;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.AccessControlException;

/* renamed from: X.186w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C212735186w implements InvocationHandler {
    public static final ImmutableMap<String, Method> b;
    public final C212734186v<?> a;

    static {
        C185F c185fBuilder = ImmutableMap.builder();
        for (Method method : C212734186v.class.getMethods()) {
            if (method.getDeclaringClass().equals(C212734186v.class)) {
                try {
                    method.setAccessible(true);
                } catch (AccessControlException unused) {
                }
                c185fBuilder.LIZIZ(method.getName(), method);
            }
        }
        b = c185fBuilder.LIZ();
    }

    public C212735186w(C212734186v<?> c212734186v) {
        this.a = c212734186v;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        String name = method.getName();
        Method method2 = b.get(name);
        if (method2 != null) {
            try {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, this.a, objArr);
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        }
        throw new UnsupportedOperationException(name);
    }
}
