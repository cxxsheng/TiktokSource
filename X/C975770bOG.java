package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bOG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C975770bOG {
    public final IRetrofit LIZ;

    public C975770bOG(IRetrofit realRetrofitImp) {
        Intrinsics.checkNotNullParameter(realRetrofitImp, "realRetrofitImp");
        this.LIZ = realRetrofitImp;
    }

    public final <T> T LIZ(Class<T> service) {
        Intrinsics.checkNotNullParameter(service, "service");
        final Object objCreate = this.LIZ.create(service);
        Intrinsics.checkNotNull(objCreate, "null cannot be cast to non-null type kotlin.Any");
        return (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(service.getClassLoader(), new Class[]{service}, new InvocationHandler() { // from class: X.02O7
            @Override // java.lang.reflect.InvocationHandler
            public final Object invoke(Object obj, Method method, Object[] objArr) throws NoSuchMethodException, SecurityException {
                if (method == null) {
                    return null;
                }
                Class<?> cls = objCreate.getClass();
                String name = method.getName();
                Class<?>[] parameterTypes = method.getParameterTypes();
                Method declaredMethod = cls.getDeclaredMethod(name, (Class[]) Arrays.copyOf(parameterTypes, parameterTypes.length));
                if (objArr == null) {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, objCreate, new Object[0]);
                }
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, objCreate, Arrays.copyOf(objArr, objArr.length));
            }
        });
    }
}
