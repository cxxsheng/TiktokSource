package X;

/* renamed from: X.0cjE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1027210cjE extends C0O4A {
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public Long LJIILIIL;
    public String LJIILJJIL;
    public String LJIILL;
    public Integer LJIILLIIL;

    public C1027210cjE() {
        super("product_tag_show");
    }

    @Override // X.C0O4A
    public final void LJ() {
        String string;
        String str = this.LJ;
        InterfaceC344160DUl.LIZ.getClass();
        C0DPF c0dpf = C344140DUj.LIZIZ;
        LIZJ("group_id", str, c0dpf);
        LIZJ("author_id", this.LJFF, c0dpf);
        LIZJ("page_name", this.LJI, c0dpf);
        LIZJ("previous_page", this.LJII, c0dpf);
        LIZJ("ecom_entrance_form", this.LJIIIIZZ, c0dpf);
        LIZJ("product_id", this.LJIIIZ, c0dpf);
        LIZJ("recommend_info", this.LJIIJ, c0dpf);
        LIZJ("request_id", this.LJIIJJI, c0dpf);
        LIZJ("commodity_id", this.LJIIL, c0dpf);
        Long l = this.LJIILIIL;
        if (l != null) {
            string = l.toString();
        } else {
            string = null;
        }
        LIZJ("commodity_type", string, c0dpf);
        LIZJ("ecom_group_type", this.LJIILJJIL, c0dpf);
        LIZJ("enter_from", this.LJIILL, c0dpf);
        LIZJ("follow_status", C0O4A.LJFF(this.LJIILLIIL, this.LJFF), c0dpf);
    }
}
