package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d9q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1043710d9q {
    public static final Map<Class<?>, Map<String, InterfaceC1043720d9r<?>>> LIZ = new LinkedHashMap();
    public static final Map<Class<?>, InterfaceC1043720d9r<?>> LIZIZ = new LinkedHashMap();

    public static InterfaceC1043720d9r LIZ(InterfaceC1043740d9t syncable) {
        InterfaceC1043720d9r interfaceC1043720d9r;
        Intrinsics.checkNotNullParameter(syncable, "syncable");
        Map map = (Map) ((LinkedHashMap) LIZ).get(syncable.getClass());
        if (map == null || (interfaceC1043720d9r = (InterfaceC1043720d9r) map.get(syncable.key())) == null) {
            interfaceC1043720d9r = C1043730d9s.LIZ;
        }
        Intrinsics.checkNotNull(interfaceC1043720d9r, "null cannot be cast to non-null type com.ss.android.ugc.aweme.arch.observex.RxObservable<T of com.ss.android.ugc.aweme.arch.observex.ObservableManager.getRxObservable>");
        return interfaceC1043720d9r;
    }
}
