package X;

import androidx.lifecycle.LifecycleOwner;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NKo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C596390NKo {
    public static C596380NKn LIZ(Class clazz, LifecycleOwner owner, Function1 cleaner) {
        C596380NKn<?> c596380NKn;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(cleaner, "cleaner");
        ConcurrentHashMap<LifecycleOwner, Map<Class<?>, C596380NKn<?>>> concurrentHashMap = C596380NKn.LIZJ;
        Map<Class<?>, C596380NKn<?>> map = concurrentHashMap.get(owner);
        if (map != null && (c596380NKn = map.get(clazz)) != null) {
            return c596380NKn;
        }
        owner.getLifecycle().addObserver(C596380NKn.LIZLLL);
        C596380NKn<?> c596380NKn2 = new C596380NKn<>(cleaner);
        Map<Class<?>, C596380NKn<?>> linkedHashMap = concurrentHashMap.get(owner);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        boolean zIsEmpty = linkedHashMap.isEmpty();
        linkedHashMap.put(clazz, c596380NKn2);
        if (zIsEmpty) {
            concurrentHashMap.put(owner, linkedHashMap);
        }
        return c596380NKn2;
    }
}
