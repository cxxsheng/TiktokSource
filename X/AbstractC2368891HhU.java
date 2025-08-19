package X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1HhU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public abstract class AbstractC2368891HhU extends AbstractC2369081Hhn implements InterfaceC2369061Hhl {
    public List<C2369071Hhm> LJII = new ArrayList();

    @Override // X.InterfaceC2369061Hhl
    public final List<C2369071Hhm> getChildren() {
        return this.LJII;
    }

    @Override // X.InterfaceC2369061Hhl
    public final void LIZIZ(AbstractC2368961Hhb abstractC2368961Hhb) {
        this.LJII.add(abstractC2368961Hhb);
    }
}
