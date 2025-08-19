package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NxZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C615020NxZ {
    public static final ConcurrentHashMap<Class<? extends InterfaceC583340MnZ>, Map<String, C615040Nxb<? extends InterfaceC583340MnZ>>> LIZ = new ConcurrentHashMap<>();

    public static InterfaceC583340MnZ LIZIZ(Class clazz, Fragment lifecycleOwner) {
        InterfaceC583340MnZ interfaceC583340MnZ;
        C615040Nxb<? extends InterfaceC583340MnZ> c615040Nxb;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        String strValueOf = String.valueOf(lifecycleOwner.hashCode());
        Map<String, C615040Nxb<? extends InterfaceC583340MnZ>> map = LIZ.get(clazz);
        if (map != null && (c615040Nxb = map.get(strValueOf)) != null) {
            interfaceC583340MnZ = c615040Nxb.LIZ;
        } else {
            interfaceC583340MnZ = null;
        }
        if (!(interfaceC583340MnZ instanceof InterfaceC583340MnZ)) {
            return null;
        }
        return interfaceC583340MnZ;
    }

    public static void LIZ(Class clazz, InterfaceC583340MnZ ability, Fragment lifecycleOwner) {
        C615040Nxb<? extends InterfaceC583340MnZ> c615040Nxb;
        C615030Nxa<T> c615030Nxa;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        String strValueOf = String.valueOf(lifecycleOwner.hashCode());
        if (lifecycleOwner.getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED) {
            ConcurrentHashMap<Class<? extends InterfaceC583340MnZ>, Map<String, C615040Nxb<? extends InterfaceC583340MnZ>>> concurrentHashMap = LIZ;
            if (concurrentHashMap.get(clazz) == null) {
                concurrentHashMap.put(clazz, new LinkedHashMap());
            }
            Map<String, C615040Nxb<? extends InterfaceC583340MnZ>> map = concurrentHashMap.get(clazz);
            if (map != null) {
                c615040Nxb = map.get(strValueOf);
            } else {
                c615040Nxb = null;
            }
            C615030Nxa c615030Nxa2 = new C615030Nxa(clazz, ability, strValueOf, lifecycleOwner);
            lifecycleOwner.getLifecycle().addObserver(c615030Nxa2);
            Map<String, C615040Nxb<? extends InterfaceC583340MnZ>> map2 = concurrentHashMap.get(clazz);
            if (map2 != null) {
                map2.put(strValueOf, new C615040Nxb<>(ability, c615030Nxa2));
            }
            if (c615040Nxb != null && (c615030Nxa = c615040Nxb.LIZIZ) != 0) {
                c615030Nxa.d.getLifecycle().removeObserver(c615030Nxa);
            }
        }
    }
}
