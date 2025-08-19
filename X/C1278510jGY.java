package X;

import com.GlobalProxyLancet;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jGY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1278510jGY implements InvocationHandler {
    public static final Map<Class<?>, Object> b = new LinkedHashMap();
    public final Map<Method, Function1<Object[], Object>> a;

    public C1278510jGY(Map<Method, Function1<Object[], Object>> interceptors) {
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        this.a = interceptors;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object proxy, Method method, Object[] objArr) {
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        Intrinsics.checkNotNullParameter(method, "method");
        Function1<Object[], Object> function1 = this.a.get(method);
        if (function1 != null) {
            return function1.invoke(objArr);
        }
        Class<?> returnType = method.getReturnType();
        if (returnType.isAssignableFrom(Void.class) || Intrinsics.areEqual(returnType.getName(), "void")) {
            return null;
        }
        Class<?> cls = Integer.TYPE;
        if (!returnType.isAssignableFrom(cls) && !returnType.isAssignableFrom(cls)) {
            if (!returnType.isAssignableFrom(Boolean.class) && !Intrinsics.areEqual(returnType.getName(), "java.lang.Boolean") && !returnType.isAssignableFrom(Boolean.TYPE)) {
                if (!returnType.isAssignableFrom(String.class) && !Intrinsics.areEqual(returnType.getName(), "java.lang.String")) {
                    Class<?> cls2 = Float.TYPE;
                    if (!returnType.isAssignableFrom(cls2) && !returnType.isAssignableFrom(cls2) && !Intrinsics.areEqual(returnType.getName(), "java.lang.Float")) {
                        Class<?> cls3 = Long.TYPE;
                        if (!returnType.isAssignableFrom(cls3) && !returnType.isAssignableFrom(cls3) && !Intrinsics.areEqual(returnType.getName(), "java.lang.Long")) {
                            if (!returnType.isInterface()) {
                                return null;
                            }
                            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(returnType.getClassLoader(), new Class[]{returnType}, this);
                        }
                        return 0L;
                    }
                    return Float.valueOf(0.0f);
                }
                return "";
            }
            return Boolean.FALSE;
        }
        return 0;
    }
}
