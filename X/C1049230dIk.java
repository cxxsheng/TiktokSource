package X;

import androidx.lifecycle.Lifecycle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dIk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1049230dIk implements InterfaceC1048000dGl, InterfaceC1068180dnJ {
    public final List<InterfaceC1049220dIj> LIZ = new ArrayList();

    @Override // X.InterfaceC1068180dnJ
    public final void LIZ() {
        Iterator<InterfaceC1049220dIj> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().Yi();
        }
    }

    public final void LIZLLL() {
        Iterator<InterfaceC1049220dIj> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().Vi();
        }
    }

    @Override // X.InterfaceC1048000dGl
    public final void LIZIZ(Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Iterator<InterfaceC1049220dIj> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().onInnerFlowLifeCycleEvent(event);
        }
    }

    public final void LIZJ(String closeType) {
        Intrinsics.checkNotNullParameter(closeType, "closeType");
        Iterator<InterfaceC1049220dIj> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().Wi(closeType);
        }
    }

    public final void LJ(InterfaceC1049220dIj observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (((ArrayList) this.LIZ).contains(observer)) {
            return;
        }
        ((ArrayList) this.LIZ).add(observer);
    }
}
