package X;

/* renamed from: X.1Hqa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2374531Hqa extends AbstractC2374641Hql {
    public static final C2374531Hqa b = new C2374531Hqa(false);
    public static final C2374531Hqa c = new C2374531Hqa(true);

    @Override // X.AbstractC2372861Hnt
    public final String LJ() {
        return "boolean";
    }

    @Override // X.InterfaceC2372871Hnu
    public final C2372761Hnj getType() {
        return C2372761Hnj.g;
    }

    @Override // X.InterfaceC2372911Hny
    public final String toHuman() {
        if (this.a == 0) {
            return "false";
        }
        return "true";
    }

    public final String toString() {
        if (this.a == 0) {
            return "boolean{false}";
        }
        return "boolean{true}";
    }

    public C2374531Hqa(boolean z) {
        super(z ? 1 : 0);
    }
}
