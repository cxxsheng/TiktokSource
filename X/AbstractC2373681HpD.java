package X;

/* renamed from: X.1HpD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public abstract class AbstractC2373681HpD extends AbstractC2373601Hp5 {
    public final AbstractC2372861Hnt e;

    @Override // X.AbstractC2373601Hp5
    public String LIZLLL() {
        return this.e.toHuman();
    }

    public AbstractC2373681HpD(C2374471HqU c2374471HqU, C2373121HoJ c2373121HoJ, C2372881Hnv c2372881Hnv, C2373401Hol c2373401Hol, AbstractC2372851Hns abstractC2372851Hns) {
        super(c2374471HqU, c2373121HoJ, c2372881Hnv, c2373401Hol);
        if (abstractC2372851Hns != null) {
            this.e = abstractC2372851Hns;
            return;
        }
        throw new NullPointerException("cst == null");
    }
}
