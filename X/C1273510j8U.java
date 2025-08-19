package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0j8U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1273510j8U implements InterfaceC1273530j8W {
    public final List<InterfaceC1273540j8X> LIZ = new ArrayList();
    public C1273790j8w LIZIZ;
    public final C1273520j8V LIZJ;
    public InterfaceC1276120jCh LIZLLL;

    public C1273510j8U() {
        C1273520j8V c1273520j8V;
        C1273190j7y c1273190j7y = C1272670j78.LIZ;
        if (C1272670j78.LIZJ) {
            C1273480j8R c1273480j8R = C1272670j78.LIZIZ;
            c1273480j8R.getClass();
            c1273520j8V = new C1273520j8V(c1273480j8R.LIZJ, this);
        } else {
            c1273520j8V = null;
        }
        Intrinsics.checkNotNull(c1273520j8V);
        C1273560j8Z.LIZ = c1273520j8V.LIZLLL;
        this.LIZJ = c1273520j8V;
    }

    @Override // X.InterfaceC1273530j8W
    public final void LIZIZ(C1273550j8Y acceptor) {
        Intrinsics.checkNotNullParameter(acceptor, "acceptor");
        if (!Intrinsics.areEqual(C1273560j8Z.LIZ, acceptor)) {
            C1273560j8Z.LIZ = acceptor;
        }
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC1273540j8X) it.next()).start();
        }
    }

    @Override // X.InterfaceC1273530j8W
    public final void LIZ(List<Object> container, boolean z) {
        Intrinsics.checkNotNullParameter(container, "container");
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC1273540j8X) it.next()).LIZLLL(container, z);
        }
    }
}
