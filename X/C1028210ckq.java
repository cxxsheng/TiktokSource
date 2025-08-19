package X;

/* renamed from: X.0ckq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1028210ckq extends C0O4A {
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public Long LJIIIIZZ;
    public String LJIIIZ;

    public C1028210ckq() {
        super("close_card");
    }

    @Override // X.C0O4A
    public final void LJ() {
        String string;
        String str = this.LJFF;
        InterfaceC344160DUl.LIZ.getClass();
        C0DPF c0dpf = C344140DUj.LIZIZ;
        LIZJ("group_id", str, c0dpf);
        LIZJ("author_id", this.LJI, c0dpf);
        LIZJ("commodity_id", this.LJII, c0dpf);
        Long l = this.LJIIIIZZ;
        if (l != null) {
            string = l.toString();
        } else {
            string = null;
        }
        LIZJ("commodity_type", string, c0dpf);
        LIZJ("enter_from", this.LJIIIZ, c0dpf);
        LIZJ("card_type", this.LJ, c0dpf);
    }
}
