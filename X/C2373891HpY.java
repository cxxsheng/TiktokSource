package X;

import com.android.dx.dex.file.ItemType;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1HpY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2373891HpY extends AbstractC2373921Hpb {
    public final InterfaceC2373251HoW e;

    @Override // X.AbstractC2374541Hqb
    public final ItemType LIZJ() {
        return ItemType.TYPE_TYPE_LIST;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        InterfaceC2373251HoW interfaceC2373251HoW = this.e;
        C2374481HqV c2374481HqV = C2374481HqV.c;
        int length = ((C2372961Ho3) interfaceC2373251HoW).b.length;
        int iHashCode = 0;
        for (int i = 0; i < length; i++) {
            iHashCode = (iHashCode * 31) + interfaceC2373251HoW.getType(i).hashCode();
        }
        return iHashCode;
    }

    public C2373891HpY(C2374481HqV c2374481HqV) {
        super(4, (c2374481HqV.b.length * 2) + 4);
        this.e = c2374481HqV;
    }

    @Override // X.AbstractC2374541Hqb
    public final void LIZIZ(C2373841HpT c2373841HpT) {
        C2373871HpW c2373871HpW = c2373841HpT.LJI;
        int length = ((C2372961Ho3) this.e).b.length;
        for (int i = 0; i < length; i++) {
            c2373871HpW.LJIILJJIL(this.e.getType(i));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC2373921Hpb
    public final int LJFF(AbstractC2373921Hpb abstractC2373921Hpb) {
        InterfaceC2373251HoW interfaceC2373251HoW = this.e;
        InterfaceC2373251HoW interfaceC2373251HoW2 = ((C2373891HpY) abstractC2373921Hpb).e;
        C2374481HqV c2374481HqV = C2374481HqV.c;
        int length = ((C2372961Ho3) interfaceC2373251HoW).b.length;
        int length2 = ((C2372961Ho3) interfaceC2373251HoW2).b.length;
        int iMin = Math.min(length, length2);
        for (int i = 0; i < iMin; i++) {
            int iCompareTo = interfaceC2373251HoW.getType(i).a.compareTo(interfaceC2373251HoW2.getType(i).a);
            if (iCompareTo != 0) {
                return iCompareTo;
            }
        }
        if (length == length2) {
            return 0;
        }
        if (length < length2) {
            return -1;
        }
        return 1;
    }

    @Override // X.AbstractC2373921Hpb
    public final void LJIIJJI(C2373841HpT c2373841HpT, C2373391Hok c2373391Hok) {
        C2373871HpW c2373871HpW = c2373841HpT.LJI;
        int length = ((C2372961Ho3) this.e).b.length;
        if (c2373391Hok.LIZLLL()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LJII());
            sb.append(" type_list");
            c2373391Hok.LIZIZ(0, StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("  size: ");
            sb2.append(C2374501HqX.LJ(length));
            c2373391Hok.LIZIZ(4, StringBuilderCache.release(sb2));
            for (int i = 0; i < length; i++) {
                C2372761Hnj type = this.e.getType(i);
                int iLJIIL = c2373871HpW.LJIIL(type);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("  ");
                sb3.append(C2374501HqX.LIZJ(iLJIIL));
                sb3.append(" // ");
                sb3.append(type.toHuman());
                c2373391Hok.LIZIZ(2, StringBuilderCache.release(sb3));
            }
        }
        c2373391Hok.LJIIJ(length);
        for (int i2 = 0; i2 < length; i2++) {
            c2373391Hok.LJIIJJI(c2373871HpW.LJIIL(this.e.getType(i2)));
        }
    }
}
