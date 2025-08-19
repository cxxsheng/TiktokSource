package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Hp8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2373631Hp8 extends AbstractC2373681HpD {
    @Override // X.AbstractC2373601Hp5
    public final InterfaceC2373251HoW LIZJ() {
        return C2374481HqV.c;
    }

    @Override // X.AbstractC2373601Hp5
    public final void LIZ(InterfaceC2373711HpG interfaceC2373711HpG) {
        interfaceC2373711HpG.LIZJ(this);
    }

    public C2373631Hp8(C2374471HqU c2374471HqU, C2373121HoJ c2373121HoJ, C2372881Hnv c2372881Hnv, C2373401Hol c2373401Hol, AbstractC2372851Hns abstractC2372851Hns) {
        super(c2374471HqU, c2373121HoJ, c2372881Hnv, c2373401Hol, abstractC2372851Hns);
        if (c2374471HqU.LJ == 1) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("opcode with invalid branchingness: ");
        sb.append(c2374471HqU.LJ);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
