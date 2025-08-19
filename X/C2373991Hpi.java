package X;

import com.android.dx.dex.file.ItemType;
import java.util.Collection;
import java.util.TreeMap;

/* renamed from: X.1Hpi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2373991Hpi extends AbstractC2373881HpX {
    public final TreeMap<AbstractC2372791Hnm, C2374401HqN> LJFF;

    @Override // X.AbstractC2373941Hpd
    public final Collection<? extends AbstractC2374541Hqb> LIZJ() {
        return this.LJFF.values();
    }

    public C2373991Hpi(C2373841HpT c2373841HpT) {
        super("method_ids", c2373841HpT);
        this.LJFF = new TreeMap<>();
    }

    public final int LJIIJJI(AbstractC2372791Hnm abstractC2372791Hnm) {
        if (abstractC2372791Hnm != null) {
            LJFF();
            C2374401HqN c2374401HqN = this.LJFF.get(abstractC2372791Hnm);
            if (c2374401HqN != null) {
                return c2374401HqN.LJFF();
            }
            throw new IllegalArgumentException("not found");
        }
        throw new NullPointerException("ref == null");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized void LJIIL(final AbstractC2372791Hnm abstractC2372791Hnm) {
        if (abstractC2372791Hnm != null) {
            LJI();
            if (this.LJFF.get(abstractC2372791Hnm) == null) {
                this.LJFF.put(abstractC2372791Hnm, new AbstractC2373961Hpf(abstractC2372791Hnm) { // from class: X.1HqN
                    @Override // X.AbstractC2373961Hpf
                    public final String LJIIIZ() {
                        return "proto_idx";
                    }

                    @Override // X.AbstractC2374541Hqb
                    public final ItemType LIZJ() {
                        return ItemType.TYPE_METHOD_ID_ITEM;
                    }

                    @Override // X.AbstractC2373961Hpf, X.AbstractC2374541Hqb
                    public final void LIZIZ(C2373841HpT c2373841HpT) {
                        super.LIZIZ(c2373841HpT);
                        c2373841HpT.LJII.LJIIL(((AbstractC2372791Hnm) this.c).c);
                    }

                    @Override // X.AbstractC2373961Hpf
                    public final int LJIIIIZZ(C2373841HpT c2373841HpT) {
                        return c2373841HpT.LJII.LJIIJJI(((AbstractC2372791Hnm) this.c).c);
                    }
                });
            }
        } else {
            throw new NullPointerException("method == null");
        }
    }
}
