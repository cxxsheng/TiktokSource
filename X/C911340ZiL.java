package X;

import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZiL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C911340ZiL implements InterfaceC2359281HGx {
    public static final C911340ZiL a = new C911340ZiL();
    public static final CopyOnWriteArraySet<InterfaceC595702Dw> b = new CopyOnWriteArraySet<>();
    public static final CopyOnWriteArraySet<InterfaceC911620Zin> c = new CopyOnWriteArraySet<>();

    @Override // X.InterfaceC2359281HGx
    public final void A1() {
    }

    @Override // X.InterfaceC2359281HGx
    public final void LJJJLIIL() {
    }

    public static void LIZ(InterfaceC595702Dw interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        CopyOnWriteArraySet<InterfaceC595702Dw> copyOnWriteArraySet = b;
        if (!copyOnWriteArraySet.contains(interceptor)) {
            copyOnWriteArraySet.add(interceptor);
        }
    }

    @Override // X.InterfaceC2359281HGx
    public final void f9(String eventName, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Iterator<InterfaceC911620Zin> it = c.iterator();
        while (it.hasNext()) {
            InterfaceC911620Zin next = it.next();
            if (next != null) {
                next.onEvent(eventName);
            }
        }
        Iterator<InterfaceC595702Dw> it2 = b.iterator();
        while (it2.hasNext()) {
            InterfaceC595702Dw next2 = it2.next();
            if (next2 != null) {
                next2.onEvent(eventName, params);
            }
        }
    }
}
