package X;

import com.android.dx.dex.file.ItemType;
import com.android.dx.dex.file.MixedItemSection;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Hph, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2373981Hph extends AbstractC2373921Hpb {
    public C2373511How e;

    @Override // X.AbstractC2374541Hqb
    public final ItemType LIZJ() {
        return ItemType.TYPE_ANNOTATIONS_DIRECTORY_ITEM;
    }

    public C2373981Hph() {
        super(4, -1);
    }

    public final int hashCode() {
        C2373511How c2373511How = this.e;
        if (c2373511How == null) {
            return 0;
        }
        c2373511How.getClass();
        throw null;
    }

    @Override // X.AbstractC2374541Hqb
    public final void LIZIZ(C2373841HpT c2373841HpT) {
        MixedItemSection mixedItemSection = c2373841HpT.LIZIZ;
        C2373511How c2373511How = this.e;
        if (c2373511How != null) {
            this.e = (C2373511How) mixedItemSection.LJIIJJI(c2373511How);
        }
    }

    @Override // X.AbstractC2373921Hpb
    public final int LJFF(AbstractC2373921Hpb abstractC2373921Hpb) {
        C2373511How c2373511How = this.e;
        if (c2373511How != null) {
            C2373511How c2373511How2 = ((C2373981Hph) abstractC2373921Hpb).e;
            if (c2373511How == c2373511How2) {
                c2373511How.getClass();
                return 0;
            }
            ItemType itemTypeLIZJ = c2373511How.LIZJ();
            ItemType itemTypeLIZJ2 = c2373511How2.LIZJ();
            if (itemTypeLIZJ != itemTypeLIZJ2) {
                return itemTypeLIZJ.compareTo(itemTypeLIZJ2);
            }
            c2373511How.LJFF(c2373511How2);
            throw null;
        }
        throw new UnsupportedOperationException("uninternable instance");
    }

    @Override // X.AbstractC2373921Hpb
    public final void LJIIIZ(AbstractC2373941Hpd abstractC2373941Hpd, int i) {
        LJIIJ(16);
    }

    @Override // X.AbstractC2373921Hpb
    public final void LJIIJJI(C2373841HpT c2373841HpT, C2373391Hok c2373391Hok) {
        int iLJI;
        boolean zLIZLLL = c2373391Hok.LIZLLL();
        C2373511How c2373511How = this.e;
        if (c2373511How == null) {
            iLJI = 0;
        } else {
            iLJI = c2373511How.LJI();
        }
        if (zLIZLLL) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LJII());
            sb.append(" annotations directory");
            c2373391Hok.LIZIZ(0, StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("  class_annotations_off: ");
            sb2.append(C2374501HqX.LJ(iLJI));
            c2373391Hok.LIZIZ(4, StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("  fields_size:           ");
            sb3.append(C2374501HqX.LJ(0));
            c2373391Hok.LIZIZ(4, StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("  methods_size:          ");
            sb4.append(C2374501HqX.LJ(0));
            c2373391Hok.LIZIZ(4, StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("  parameters_size:       ");
            sb5.append(C2374501HqX.LJ(0));
            c2373391Hok.LIZIZ(4, StringBuilderCache.release(sb5));
        }
        c2373391Hok.LJIIJ(iLJI);
        c2373391Hok.LJIIJ(0);
        c2373391Hok.LJIIJ(0);
        c2373391Hok.LJIIJ(0);
    }
}
