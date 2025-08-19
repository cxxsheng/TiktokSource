package X;

import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.Cert;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iOk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1245150iOk {
    public static Cert LIZ() {
        Object objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(Cert.class.getClassLoader(), new Class[]{Cert.class}, new InvocationHandler() { // from class: X.0iOl
            @Override // java.lang.reflect.InvocationHandler
            public final Object invoke(Object obj, Method method, Object[] objArr) {
                String name;
                if (method != null) {
                    name = method.getName();
                } else {
                    name = null;
                }
                if (!Intrinsics.areEqual(name, "certToken")) {
                    return null;
                }
                return "bpea-pasteboard_empty_cert";
            }
        });
        if (objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance != null) {
            return (Cert) objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.bpea.basics.Cert");
    }
}
