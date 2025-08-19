package X;

/* renamed from: X.1Hnp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2372821Hnp extends AbstractC2372801Hnn {
    @Override // X.AbstractC2372861Hnt
    public final String LJ() {
        return "field";
    }

    @Override // X.InterfaceC2372871Hnu
    public final C2372761Hnj getType() {
        return C2372761Hnj.LJ(this.b.b.a);
    }

    @Override // X.AbstractC2372801Hnn, X.AbstractC2372861Hnt
    public final int LIZLLL(AbstractC2372861Hnt abstractC2372861Hnt) {
        int iLIZLLL = super.LIZLLL(abstractC2372861Hnt);
        if (iLIZLLL != 0) {
            return iLIZLLL;
        }
        return this.b.b.compareTo(((AbstractC2372801Hnn) abstractC2372861Hnt).b.b);
    }

    public C2372821Hnp(C2372771Hnk c2372771Hnk, C2372811Hno c2372811Hno) {
        super(c2372771Hnk, c2372811Hno);
    }
}
