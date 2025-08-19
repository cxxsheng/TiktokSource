package X;

import java.util.HashMap;
import java.util.Iterator;

/* renamed from: X.1GIC, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GIC extends C1GIA {
    public final String LIZJ;
    public final HashMap<Object, C1GIA> LIZLLL = new HashMap<>();
    public boolean LJ = false;
    public boolean LJFF = false;

    public C1GIC(String str) {
        this.LIZJ = str;
    }

    @Override // X.C1GIA
    public final Object LIZLLL(C1GI8 c1gi8) {
        if (this.LJFF) {
            return c1gi8.LJFF.getValue(this.LIZJ);
        }
        return c1gi8.LIZ.get(this.LIZJ);
    }

    @Override // X.C1GIA
    public final void LIZJ(C1GI8 c1gi8) {
        if (!LIZIZ(c1gi8)) {
            return;
        }
        Object objLIZLLL = LIZLLL(c1gi8);
        if (this.LJ) {
            if (objLIZLLL instanceof Iterable) {
                Iterator it = ((Iterable) objLIZLLL).iterator();
                while (it.hasNext()) {
                    C1GIA c1gia = this.LIZLLL.get(it.next());
                    if (c1gia != null) {
                        c1gia.LJ(c1gi8, this);
                        c1gia.LIZJ(c1gi8);
                    }
                }
            } else if (objLIZLLL instanceof Object[]) {
                for (Object obj : (Object[]) objLIZLLL) {
                    C1GIA c1gia2 = this.LIZLLL.get(obj);
                    if (c1gia2 != null) {
                        c1gia2.LJ(c1gi8, this);
                        c1gia2.LIZJ(c1gi8);
                    }
                }
            }
        } else {
            C1GIA c1gia3 = this.LIZLLL.get(objLIZLLL);
            if (c1gia3 != null) {
                c1gia3.LJ(c1gi8, this);
                c1gia3.LIZJ(c1gi8);
            }
        }
        if (objLIZLLL instanceof Boolean) {
            if (((Boolean) objLIZLLL).booleanValue()) {
                super.LIZJ(c1gi8);
                return;
            }
            return;
        }
        super.LIZJ(c1gi8);
    }

    public final void LJI(Object obj, C1GIA c1gia) {
        this.LIZLLL.put(obj, c1gia);
    }
}
