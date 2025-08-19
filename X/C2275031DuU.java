package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1DuU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2275031DuU extends C2275201Dul {
    public final List<C2275201Dul> LIZLLL = new ArrayList();

    public final C2275201Dul LIZJ() {
        C2275201Dul c2275201Dul = new C2275201Dul();
        C20342614c1.LIZ();
        ((ArrayList) this.LIZLLL).add(c2275201Dul);
        return c2275201Dul;
    }

    @Override // X.C2275201Dul
    public final void LIZ() {
        Iterator it = ((ArrayList) this.LIZLLL).iterator();
        while (it.hasNext()) {
            ((C2275201Dul) it.next()).LIZ();
        }
        super.LIZ();
    }
}
