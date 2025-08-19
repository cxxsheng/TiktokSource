package X;

import com.GlobalProxyLancet;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.0Ha7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC447600Ha7 implements InvocationHandler {
    public Object b;
    public boolean d;
    public final String a = LIZJ();
    public final Set<InterfaceC447640HaB> c = new HashSet();

    public abstract boolean LIZIZ();

    public abstract String LIZJ();

    public final synchronized void LIZ(InterfaceC447640HaB interfaceC447640HaB) {
        if (interfaceC447640HaB == null) {
            return;
        }
        if (!this.d) {
            C463080Hz5.LIZ(this.a, "not hook success,star hook");
            this.d = LIZIZ();
        } else {
            C463080Hz5.LIZ(this.a, "has hook success,needn't hook");
        }
        if (this.d) {
            synchronized (this.c) {
                ((HashSet) this.c).add(interfaceC447640HaB);
            }
        }
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        Object[] array;
        synchronized (this.c) {
            array = this.c.toArray();
        }
        for (Object obj2 : array) {
            C447660HaD c447660HaDLJIIIZ = ((InterfaceC447640HaB) obj2).LJIIIZ(this.b, method, objArr);
            if (c447660HaDLJIIIZ != null && c447660HaDLJIIIZ.LIZ) {
                return c447660HaDLJIIIZ.LIZIZ;
            }
        }
        Object obj3 = this.b;
        if (obj3 != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj3, objArr);
        }
        return null;
    }
}
