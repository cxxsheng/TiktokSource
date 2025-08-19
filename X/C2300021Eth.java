package X;

import io.noties.markwon.AbstractMarkwonPlugin;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1Eth, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2300021Eth extends AbstractMarkwonPlugin {
    public final InterfaceC2299501Esr LIZ;

    public C2300021Eth(C2300011Etg c2300011Etg) {
        this.LIZ = c2300011Etg;
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public final void configureParser(C2300031Eti c2300031Eti) {
        C2300011Etg c2300011Etg = (C2300011Etg) this.LIZ;
        c2300011Etg.getClass();
        final boolean z = c2300011Etg.LIZJ;
        final boolean z2 = c2300011Etg.LIZLLL;
        final List<AbstractC2328191Fy2> list = c2300011Etg.LIZ;
        final List<InterfaceC2328361FyJ> list2 = c2300011Etg.LIZIZ;
        c2300031Eti.LJ = new InterfaceC2328421FyP(z, z2, list, list2) { // from class: X.1FyB
            public final boolean LIZ;
            public final boolean LIZIZ;
            public final List<AbstractC2328191Fy2> LIZJ;
            public final List<InterfaceC2328361FyJ> LIZLLL;

            @Override // X.InterfaceC2328421FyP
            public final InterfaceC2328651Fym LIZ(C2328351FyI c2328351FyI) {
                List<InterfaceC2328361FyJ> list3;
                int size;
                List<InterfaceC2328361FyJ> list4 = c2328351FyI.LIZ;
                if (list4 != null && (size = list4.size()) > 0) {
                    ArrayList arrayList = new ArrayList(size + this.LIZLLL.size());
                    arrayList.addAll(this.LIZLLL);
                    arrayList.addAll(list4);
                    list3 = arrayList;
                } else {
                    list3 = this.LIZLLL;
                }
                return new C2328221Fy5(c2328351FyI, this.LIZ, this.LIZIZ, this.LIZJ, list3);
            }

            {
                this.LIZ = z;
                this.LIZIZ = z2;
                this.LIZJ = list;
                this.LIZLLL = list2;
            }
        };
    }
}
