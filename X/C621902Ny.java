package X;

import com.GlobalProxyLancet;
import java.lang.reflect.InvocationHandler;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;

/* renamed from: X.02Ny, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C621902Ny {
    public static void LIZIZ(Class<?> cls, HashSet<Class<?>> hashSet) {
        while (cls != null) {
            for (Class<?> cls2 : cls.getInterfaces()) {
                if (hashSet.add(cls2)) {
                    LIZIZ(cls2, hashSet);
                }
            }
            cls = cls.getSuperclass();
        }
    }

    public static Object LIZ(Object obj, InvocationHandler invocationHandler) {
        Class[] clsArr;
        Class<?> cls = obj.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LIZIZ(cls, linkedHashSet);
        ArrayList arrayList = new ArrayList(linkedHashSet);
        if (arrayList.size() > 0) {
            clsArr = (Class[]) arrayList.toArray(new Class[arrayList.size()]);
        } else {
            clsArr = new Class[0];
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(obj.getClass().getClassLoader(), clsArr, invocationHandler);
    }
}
