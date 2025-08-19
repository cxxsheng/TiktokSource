package X;

import com.android.dx.dex.file.ItemType;
import java.util.Collection;
import java.util.TreeMap;

/* renamed from: X.1Hpg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2373971Hpg extends AbstractC2373881HpX {
    public final TreeMap<C2372821Hnp, C2374391HqM> LJFF;

    @Override // X.AbstractC2373941Hpd
    public final Collection<? extends AbstractC2374541Hqb> LIZJ() {
        return this.LJFF.values();
    }

    public C2373971Hpg(C2373841HpT c2373841HpT) {
        super("field_ids", c2373841HpT);
        this.LJFF = new TreeMap<>();
    }

    public final int LJIIJJI(C2372821Hnp c2372821Hnp) {
        if (c2372821Hnp != null) {
            LJFF();
            C2374391HqM c2374391HqM = this.LJFF.get(c2372821Hnp);
            if (c2374391HqM != null) {
                return c2374391HqM.LJFF();
            }
            throw new IllegalArgumentException("not found");
        }
        throw new NullPointerException("ref == null");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [X.1HqM, java.lang.Object] */
    public final synchronized C2374391HqM LJIIL(final C2372821Hnp c2372821Hnp) {
        C2374391HqM c2374391HqM;
        if (c2372821Hnp != null) {
            LJI();
            C2374391HqM c2374391HqM2 = this.LJFF.get(c2372821Hnp);
            c2374391HqM = c2374391HqM2;
            if (c2374391HqM2 == null) {
                ?? r1 = new AbstractC2373961Hpf(c2372821Hnp) { // from class: X.1HqM
                    @Override // X.AbstractC2373961Hpf
                    public final String LJIIIZ() {
                        return "type_idx";
                    }

                    @Override // X.AbstractC2374541Hqb
                    public final ItemType LIZJ() {
                        return ItemType.TYPE_FIELD_ID_ITEM;
                    }

                    @Override // X.AbstractC2373961Hpf
                    public final int LJIIIIZZ(C2373841HpT c2373841HpT) {
                        return c2373841HpT.LJI.LJIIL(((C2372821Hnp) this.c).getType());
                    }

                    @Override // X.AbstractC2373961Hpf, X.AbstractC2374541Hqb
                    public final void LIZIZ(C2373841HpT c2373841HpT) {
                        super.LIZIZ(c2373841HpT);
                        c2373841HpT.LJI.LJIILJJIL(((C2372821Hnp) this.c).getType());
                    }
                };
                this.LJFF.put(c2372821Hnp, r1);
                c2374391HqM = r1;
            }
        } else {
            throw new NullPointerException("field == null");
        }
        return c2374391HqM;
    }
}
