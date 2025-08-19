package X;

import android.text.TextUtils;
import java.util.Map;

/* renamed from: X.0ckE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1027830ckE extends C0O4A {
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public Map<String, String> LJIILIIL;
    public String LJIILJJIL;
    public Map<String, ? extends Object> LJIILL;
    public String LJIILLIIL;
    public String LJIIZILJ;
    public Integer LJIJ;
    public String LJIJI;
    public String LJIJJ;
    public String LJIJJLI;

    public C1027830ckE() {
        super("product_entrance_show_with_subpid");
    }

    @Override // X.C0O4A
    public final void LJ() {
        String str = this.LJ;
        InterfaceC344160DUl.LIZ.getClass();
        C0DPF c0dpf = C344140DUj.LIZIZ;
        LIZJ("product_detail", str, c0dpf);
        LIZJ("product_title", this.LJFF, c0dpf);
        LIZJ("enter_from", this.LJI, c0dpf);
        LIZJ("commodity_id", this.LJII, c0dpf);
        LIZJ("group_id", this.LJIIIIZZ, c0dpf);
        LIZJ("product_id", this.LJIIIZ, c0dpf);
        LIZJ("ecom_entrance_form", this.LJIIJ, c0dpf);
        LIZJ("author_id", this.LJIIJJI, c0dpf);
        LIZJ("is_picture_show", this.LJIIL, c0dpf);
        Map<String, String> map = this.LJIILIIL;
        if (map != null) {
            LIZLLL(map);
        }
        LIZIZ("sub_product_id", this.LJIILJJIL);
        Map<String, ? extends Object> map2 = this.LJIILL;
        if (map2 != null) {
            for (Map.Entry<String, ? extends Object> entry : map2.entrySet()) {
                LIZIZ(entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        LIZIZ("commodity_type", this.LJIILLIIL);
        String str2 = this.LJIIZILJ;
        InterfaceC344160DUl.LIZ.getClass();
        C0DPF c0dpf2 = C344140DUj.LIZIZ;
        LIZJ("anchor_type", str2, c0dpf2);
        LIZJ("follow_status", C0O4A.LJFF(this.LJIJ, this.LJIIJJI), c0dpf2);
        LIZJ("request_id", this.LJIJI, c0dpf2);
        LIZJ("delivery_info", this.LJIJJ, c0dpf2);
        if (!TextUtils.isEmpty(this.LJIJJLI)) {
            LIZIZ("user_id", this.LJIJJLI);
        }
    }
}
