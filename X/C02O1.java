package X;

import com.GlobalProxyLancet;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02O1, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02O1 implements InvocationHandler {
    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        Object objValueOf;
        if (method == null) {
            return null;
        }
        if (Intrinsics.areEqual(method.getDeclaringClass(), Object.class)) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this, new Object[]{objArr});
        }
        Class<?> returnType = method.getReturnType();
        if (returnType.isPrimitive()) {
            Intrinsics.checkNotNull(returnType);
            if (Intrinsics.areEqual(returnType, Boolean.TYPE)) {
                objValueOf = Boolean.FALSE;
            } else if (Intrinsics.areEqual(returnType, Character.TYPE)) {
                objValueOf = (char) 0;
            } else if (Intrinsics.areEqual(returnType, Byte.TYPE)) {
                objValueOf = 0;
            } else if (Intrinsics.areEqual(returnType, Short.TYPE)) {
                objValueOf = (short) 0;
            } else if (Intrinsics.areEqual(returnType, Integer.TYPE)) {
                objValueOf = 0;
            } else if (Intrinsics.areEqual(returnType, Long.TYPE)) {
                objValueOf = 0L;
            } else if (Intrinsics.areEqual(returnType, Float.TYPE)) {
                objValueOf = Float.valueOf(0.0f);
            } else {
                if (!Intrinsics.areEqual(returnType, Double.TYPE)) {
                    return null;
                }
                objValueOf = Double.valueOf(0.0d);
            }
            if (objValueOf == null) {
                return null;
            }
            return objValueOf;
        }
        return method.getDefaultValue();
    }
}
