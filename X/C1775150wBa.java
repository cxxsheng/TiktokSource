package X;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.0wBa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1775150wBa implements InterfaceC1775190wBe {
    public final /* synthetic */ C1775120wBX LIZ;

    @Override // X.InterfaceC1775190wBe
    public final void LIZ() {
        Iterator it = ((ArrayList) this.LIZ.j).iterator();
        while (it.hasNext()) {
            ((InterfaceC1775190wBe) it.next()).LIZ();
        }
    }

    @Override // X.InterfaceC1775190wBe
    public final void LIZIZ() {
        Iterator it = ((ArrayList) this.LIZ.j).iterator();
        while (it.hasNext()) {
            ((InterfaceC1775190wBe) it.next()).LIZIZ();
        }
    }

    @Override // X.InterfaceC1775190wBe
    public final void LIZLLL() {
        Iterator it = ((ArrayList) this.LIZ.j).iterator();
        while (it.hasNext()) {
            ((InterfaceC1775190wBe) it.next()).LIZLLL();
        }
    }

    public C1775150wBa(C1775120wBX c1775120wBX) {
        this.LIZ = c1775120wBX;
    }

    @Override // X.InterfaceC1775190wBe
    public final void LIZJ(Exception exc) {
        Iterator it = ((ArrayList) this.LIZ.j).iterator();
        while (it.hasNext()) {
            ((InterfaceC1775190wBe) it.next()).LIZJ(exc);
        }
    }
}
