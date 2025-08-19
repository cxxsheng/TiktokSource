package X;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17VU, reason: invalid class name */
/* loaded from: classes39.dex */
public class C17VU implements C07VH, InterfaceC21082917Vo, InterfaceC1539505te {
    public final InterfaceC2309608uZ<C17W2> a;

    @Override // X.C07VH
    public void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1539505te
    public final void onP0WidgetLoaded() {
        Iterator<C17W2> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onP0WidgetLoaded();
        }
    }

    @Override // X.InterfaceC1539505te
    public final void onP2WidgetLoaded() {
        Iterator<C17W2> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onWidgetLoaded();
        }
    }

    @Override // X.InterfaceC1539505te
    public final void v41() {
        Iterator<C17W2> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
    }

    @Override // X.InterfaceC1539505te
    public final void vC0() {
        Iterator<C17W2> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().LJIILL();
        }
    }

    public C17VU(C1277710jFG roomStateDispatcher) {
        Intrinsics.checkNotNullParameter(roomStateDispatcher, "roomStateDispatcher");
        this.a = roomStateDispatcher;
    }
}
