package X;

import com.bytedance.common.profilesdk.ProfileManager;

/* renamed from: X.1AyD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2200901AyD extends C0O4A {
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public boolean LJIIIIZZ;
    public Integer LJIIIZ;

    public C2200901AyD() {
        super("click_order_entrance");
    }

    @Override // X.C0O4A
    public final void LJ() {
        String str;
        String str2 = this.LJ;
        InterfaceC344160DUl.LIZ.getClass();
        C0DPF c0dpf = C344140DUj.LIZIZ;
        LIZJ("enter_from", str2, c0dpf);
        LIZJ("notice_name", this.LJFF, c0dpf);
        LIZJ("title_name", this.LJI, c0dpf);
        LIZJ("entrance_type", this.LJII, c0dpf);
        if (this.LJIIIIZZ) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        LIZJ("notice_dot", str, c0dpf);
        LIZJ("order", String.valueOf(this.LJIIIZ), c0dpf);
    }
}
