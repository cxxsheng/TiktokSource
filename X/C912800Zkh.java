package X;

import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zkh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C912800Zkh implements InterfaceC2359281HGx {
    public static final C912800Zkh a = new C912800Zkh();
    public static final CopyOnWriteArraySet<InterfaceC912790Zkg> b = new CopyOnWriteArraySet<>();

    @Override // X.InterfaceC2359281HGx
    public final void A1() {
    }

    @Override // X.InterfaceC2359281HGx
    public final void LJJJLIIL() {
    }

    public static void LIZ(InterfaceC912790Zkg interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        CopyOnWriteArraySet<InterfaceC912790Zkg> copyOnWriteArraySet = b;
        if (!copyOnWriteArraySet.contains(interceptor)) {
            copyOnWriteArraySet.add(interceptor);
        }
    }

    @Override // X.InterfaceC2359281HGx
    public final void f9(String eventName, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Iterator<InterfaceC912790Zkg> it = b.iterator();
        while (it.hasNext()) {
            InterfaceC912790Zkg next = it.next();
            if (next != null) {
                next.onEvent(eventName, params);
            }
        }
    }
}
