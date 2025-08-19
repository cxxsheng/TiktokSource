package X;

import com.GlobalProxyLancet;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02OV, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02OV {
    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> void LIZ(C02OW<T> c02ow, Class<T> clazz) {
        Intrinsics.checkNotNullParameter(c02ow, "<this>");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (clazz.isInterface()) {
            final List listeners = c02ow.getListeners();
            c02ow.bindDelegate(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(clazz.getClassLoader(), new Class[]{clazz}, new InvocationHandler(listeners) { // from class: X.02O3
                public final List<T> a;

                {
                    Intrinsics.checkNotNullParameter(listeners, "listeners");
                    this.a = listeners;
                }

                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object p0, Method method, Object[] objArr) {
                    Integer numValueOf;
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    Intrinsics.checkNotNullParameter(method, "method");
                    Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = null;
                    for (T t2 : this.a) {
                        if (objArr != null) {
                            numValueOf = Integer.valueOf(objArr.length);
                        } else {
                            numValueOf = null;
                        }
                        if (numValueOf == null) {
                            objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, t2, new Object[0]);
                        } else if (numValueOf.intValue() == 1) {
                            objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, t2, new Object[]{objArr[0]});
                        } else {
                            objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, t2, new Object[]{objArr});
                        }
                    }
                    return objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
                }
            }));
            return;
        }
        throw new Exception("LiftCycleDelegate should delegate interface");
    }
}
