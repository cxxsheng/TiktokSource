package X;

import com.GlobalProxyLancet;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* renamed from: X.1GW8, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GW8 implements InvocationHandler {
    public Class<?> a;
    public Object b;

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        C1GXE.LJII.getClass();
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.b, objArr);
    }
}
