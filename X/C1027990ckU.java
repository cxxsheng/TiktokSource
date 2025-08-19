package X;

import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0ckU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1027990ckU extends C0O4A {
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;

    static {
        new Object() { // from class: X.0NCP
        };
    }

    public C1027990ckU() {
        super("feed_anchor_shopping_cart_show");
    }

    @Override // X.C0O4A
    public final void LJ() {
        String str = this.LJFF;
        InterfaceC344160DUl.LIZ.getClass();
        C0DPF c0dpf = C344140DUj.LIZIZ;
        LIZJ(MiPushMessage.KEY_EXTRA, str, c0dpf);
        LIZJ("item_id", this.LJ, c0dpf);
        LIZJ("shopping_disable", this.LJI, c0dpf);
        LIZJ("with_fusion_goods", this.LJII, c0dpf);
        LIZJ("has_goods", this.LJIIIIZZ, c0dpf);
        LIZJ("anchor_type", this.LJIIJ, c0dpf);
        LIZJ("real_show", this.LJIIIZ, c0dpf);
        LIZJ("is_title_empty", this.LJIIJJI, c0dpf);
    }
}
