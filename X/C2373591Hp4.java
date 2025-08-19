package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Hp4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2373591Hp4 extends AbstractC2373681HpD {
    public final InterfaceC2373251HoW f;

    @Override // X.AbstractC2373601Hp5
    public final InterfaceC2373251HoW LIZJ() {
        return this.f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC2373681HpD, X.AbstractC2373601Hp5
    public final String LIZLLL() {
        AbstractC2372861Hnt abstractC2372861Hnt = this.e;
        String human = abstractC2372861Hnt.toHuman();
        if (abstractC2372861Hnt instanceof C2372681Hnb) {
            human = ((C2372681Hnb) abstractC2372861Hnt).LJFF();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(human);
        sb.append(" ");
        InterfaceC2373251HoW interfaceC2373251HoW = this.f;
        StringBuilder sb2 = new StringBuilder(100);
        sb2.append("catch");
        int length = ((C2372961Ho3) interfaceC2373251HoW).b.length;
        for (int i = 0; i < length; i++) {
            sb2.append(" ");
            sb2.append(interfaceC2373251HoW.getType(i).toHuman());
        }
        sb.append(sb2.toString());
        return StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC2373601Hp5
    public final void LIZ(InterfaceC2373711HpG interfaceC2373711HpG) {
        interfaceC2373711HpG.LIZ(this);
    }

    public C2373591Hp4(C2374471HqU c2374471HqU, C2373121HoJ c2373121HoJ, C2373401Hol c2373401Hol, C2374481HqV c2374481HqV, AbstractC2372851Hns abstractC2372851Hns) {
        super(c2374471HqU, c2373121HoJ, null, c2373401Hol, abstractC2372851Hns);
        if (c2374471HqU.LJ == 6) {
            if (c2374481HqV != null) {
                this.f = c2374481HqV;
                return;
            }
            throw new NullPointerException("catches == null");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("opcode with invalid branchingness: ");
        sb.append(c2374471HqU.LJ);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
