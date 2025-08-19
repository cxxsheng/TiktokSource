package X;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: X.0bGp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C971160bGp implements InterfaceC971200bGt {
    public final Set<InterfaceC971200bGt> LIZ = new LinkedHashSet();

    @Override // X.InterfaceC971200bGt
    public final void LIZIZ() {
        Iterator<InterfaceC971200bGt> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ();
        }
    }

    @Override // X.InterfaceC971200bGt
    public final void LIZJ() {
        Iterator<InterfaceC971200bGt> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZJ();
        }
    }

    @Override // X.InterfaceC971200bGt
    public final void LIZLLL() {
        Iterator<InterfaceC971200bGt> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZLLL();
        }
    }
}
