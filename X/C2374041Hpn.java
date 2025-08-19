package X;

import java.util.Collection;
import java.util.Iterator;
import java.util.TreeMap;

/* renamed from: X.1Hpn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2374041Hpn extends AbstractC2374021Hpl {
    public final TreeMap<C2373481Hot, C2374631Hqk> LJFF;

    @Override // X.AbstractC2373941Hpd
    public final Collection<? extends AbstractC2374541Hqb> LIZJ() {
        return this.LJFF.values();
    }

    @Override // X.AbstractC2374021Hpl
    public final void LJIIJ() {
        Iterator<C2374631Hqk> it = this.LJFF.values().iterator();
        int i = 0;
        while (it.hasNext()) {
            it.next().LJII(i);
            i++;
        }
    }

    public C2374041Hpn(C2373841HpT c2373841HpT) {
        super("call_site_ids", c2373841HpT, 4);
        this.LJFF = new TreeMap<>();
        new TreeMap();
    }
}
