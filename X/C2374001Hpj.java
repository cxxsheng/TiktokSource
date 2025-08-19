package X;

import com.android.dx.dex.file.ItemType;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Hpj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2374001Hpj extends AbstractC2374561Hqd {
    @Override // X.AbstractC2374541Hqb
    public final int LIZLLL() {
        return 4;
    }

    @Override // X.AbstractC2374541Hqb
    public final ItemType LIZJ() {
        return ItemType.TYPE_TYPE_ID_ITEM;
    }

    public C2374001Hpj(C2372771Hnk c2372771Hnk) {
        super(c2372771Hnk);
    }

    @Override // X.AbstractC2374541Hqb
    public final void LIZIZ(C2373841HpT c2373841HpT) {
        c2373841HpT.LJFF.LJIIL(this.b.LJFF());
    }

    @Override // X.AbstractC2374541Hqb
    public final void LJ(C2373841HpT c2373841HpT, C2373391Hok c2373391Hok) {
        C2372681Hnb c2372681HnbLJFF = this.b.LJFF();
        int iLJIIJJI = c2373841HpT.LJFF.LJIIJJI(c2372681HnbLJFF);
        if (c2373391Hok.LIZLLL()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LJI());
            sb.append(' ');
            sb.append(c2372681HnbLJFF.toHuman());
            c2373391Hok.LIZIZ(0, StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("  descriptor_idx: ");
            sb2.append(C2374501HqX.LJ(iLJIIJJI));
            c2373391Hok.LIZIZ(4, StringBuilderCache.release(sb2));
        }
        c2373391Hok.LJIIJ(iLJIIJJI);
    }
}
