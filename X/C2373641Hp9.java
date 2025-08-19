package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Hp9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2373641Hp9 extends AbstractC2373601Hp5 {
    @Override // X.AbstractC2373601Hp5
    public final InterfaceC2373251HoW LIZJ() {
        return C2374481HqV.c;
    }

    @Override // X.AbstractC2373601Hp5
    public final void LIZ(InterfaceC2373711HpG interfaceC2373711HpG) {
        interfaceC2373711HpG.LIZIZ(this);
    }

    public C2373641Hp9(C2374471HqU c2374471HqU, C2373121HoJ c2373121HoJ, C2372881Hnv c2372881Hnv, C2373401Hol c2373401Hol) {
        super(c2374471HqU, c2373121HoJ, c2372881Hnv, c2373401Hol);
        int i = c2374471HqU.LJ;
        if (i != 5 && i != 6) {
            if (c2372881Hnv != null && i != 1) {
                throw new IllegalArgumentException("can't mix branchingness with result");
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("opcode with invalid branchingness: ");
            sb.append(c2374471HqU.LJ);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
    }
}
