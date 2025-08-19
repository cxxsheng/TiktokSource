package X;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12bi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19831112bi {
    public static final C19831112bi LIZ = new C19831112bi();
    public static final Map<Class<?>, InterfaceC19830912bg> LIZIZ = new HashMap();
    public static final Map<Class<?>, InterfaceC19831212bj<?>> LIZJ = new HashMap();

    public final <T extends InterfaceC19830912bg> T LIZ(Class<T> serviceClass) {
        InterfaceC19830912bg interfaceC19831212bj;
        Intrinsics.checkNotNullParameter(serviceClass, "serviceClass");
        Map<Class<?>, InterfaceC19830912bg> map = LIZIZ;
        Object obj = ((HashMap) map).get(serviceClass);
        if (obj == null) {
            synchronized (this) {
                InterfaceC19831212bj interfaceC19831212bj2 = (InterfaceC19831212bj) ((HashMap) LIZJ).remove(serviceClass);
                if (interfaceC19831212bj2 != null && (interfaceC19831212bj = interfaceC19831212bj2.getInstance()) != null) {
                    ((HashMap) map).put(serviceClass, interfaceC19831212bj);
                    obj = interfaceC19831212bj;
                }
            }
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type T of com.bytedance.sdk.bdlynx.base.depend.AbilityManager.getAbilityCompact");
            }
        }
        return (T) obj;
    }
}
