package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EEN, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EEN extends C0O4A {
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public String LJIILIIL;
    public String LJIILJJIL;
    public String LJIILL;
    public String LJIILLIIL;

    @Override // X.C0O4A
    public final void LJ() {
        String str = this.LJ;
        InterfaceC344160DUl.LIZ.getClass();
        C0DPF c0dpf = C344140DUj.LIZIZ;
        LIZJ("recommend_info", str, c0dpf);
        LIZJ("request_id", this.LJFF, c0dpf);
        LIZJ("trend_id", this.LJI, c0dpf);
        LIZJ("trend_name", this.LJII, c0dpf);
        LIZJ("vertical_category_new", this.LJIIIIZZ, c0dpf);
        LIZJ("similar_card_type", this.LJIIIZ, c0dpf);
        LIZJ("product_rank", this.LJIIJ, c0dpf);
        LIZJ("product_id", this.LJIIJJI, c0dpf);
        LIZJ("source_method", this.LJIIL, c0dpf);
        LIZJ("ecom_group_type", this.LJIILIIL, c0dpf);
        LIZJ("similar_entrance_form", this.LJIILJJIL, c0dpf);
        String str2 = this.LJIILL;
        if (str2 != null) {
            LIZJ("group_id", str2, c0dpf);
        }
        String str3 = this.LJIILLIIL;
        if (str3 != null) {
            LIZJ("author_id", str3, c0dpf);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1EEN(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }
}
