package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.1Eti, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2300031Eti {
    public InterfaceC2328421FyP LJ;
    public final List<InterfaceC2329181Fzd> LIZ = new ArrayList();
    public final List<InterfaceC2328361FyJ> LIZIZ = new ArrayList();
    public final List<InterfaceC2328771Fyy> LIZJ = new ArrayList();
    public Set<Class<? extends AbstractC2328551Fyc>> LIZLLL = C2328811Fz2.LJIILLIIL;
    public InterfaceC2328781Fyz LJFF = null;

    public final void LIZ(AbstractC2329211Fzg abstractC2329211Fzg) {
        ((ArrayList) this.LIZ).add(abstractC2329211Fzg);
    }

    public final void LIZIZ(Iterable iterable) {
        if (iterable != null) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                InterfaceC2328791Fz0 interfaceC2328791Fz0 = (InterfaceC2328791Fz0) it.next();
                if (interfaceC2328791Fz0 instanceof InterfaceC2328761Fyx) {
                    ((InterfaceC2328761Fyx) interfaceC2328791Fz0).LIZ(this);
                }
            }
            return;
        }
        throw new NullPointerException("extensions must not be null");
    }
}
