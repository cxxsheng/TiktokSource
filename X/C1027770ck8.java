package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ck8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1027770ck8 extends C0O4A {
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
    public Boolean LJIILL;
    public Boolean LJIILLIIL;

    @Override // X.C0O4A
    public final void LJ() {
        String str = this.LJI;
        InterfaceC344160DUl.LIZ.getClass();
        C0DPF c0dpf = C344140DUj.LIZIZ;
        LIZJ("anchor_type", str, c0dpf);
        LIZJ("ad_type", this.LJIIIIZZ, c0dpf);
        LIZJ("author_id", this.LJIIJ, c0dpf);
        LIZJ("enter_from", this.LJFF, c0dpf);
        LIZJ("product_id", this.LJIIJJI, c0dpf);
        if (C1027390cjW.LIZ(this.LJIIIZ)) {
            LIZJ("cid", this.LJIIIZ, c0dpf);
        }
        LIZJ("ecom_entrance_form", this.LJII, c0dpf);
        LIZJ("group_id", this.LJ, c0dpf);
        LIZJ("shop_anchor_libra_tag", this.LJIIL, c0dpf);
        LIZJ("shop_anchor_upload_from", this.LJIILIIL, c0dpf);
        LIZJ("shop_anchor_hide_reason", this.LJIILJJIL, c0dpf);
        if (C1027020civ.LIZ()) {
            LIZJ("anchor_info_extra_empty", String.valueOf(this.LJIILLIIL), c0dpf);
            LIZJ("common_anchor_extra_empty", String.valueOf(this.LJIILL), c0dpf);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1027770ck8(String event) {
        super(event);
        Intrinsics.checkNotNullParameter(event, "event");
    }
}
