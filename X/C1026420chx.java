package X;

import com.bytedance.common.profilesdk.ProfileManager;

/* renamed from: X.0chx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1026420chx extends C0O4A {
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;

    public C1026420chx() {
        super("trending_words_click");
    }

    @Override // X.C0O4A
    public final void LJ() {
        InterfaceC344160DUl.LIZ.getClass();
        C0DPF c0dpf = C344140DUj.LIZIZ;
        LIZJ("words_source", "video_sliding_guide_like", c0dpf);
        LIZJ("words_content", this.LJ, c0dpf);
        LIZJ("enter_from", "search_order_center_video_inmall_to_mall_ecom_search", c0dpf);
        LIZJ("enter_from_second", "xtab_homepage__homepage_top_tab.video_feed_tomall_search_half", c0dpf);
        String str = ProfileManager.VERSION;
        LIZJ("words_position", ProfileManager.VERSION, c0dpf);
        LIZJ("impr_id", this.LJFF, c0dpf);
        LIZJ("video_guide_mall", this.LJI, c0dpf);
        LIZJ("enter_group_id", this.LJII, c0dpf);
        LIZJ("group_result_id", this.LJIIIIZZ, c0dpf);
        String str2 = this.LJ;
        if (str2 == null || str2.length() == 0) {
            str = "0";
        }
        LIZJ("is_show_query", str, c0dpf);
        LIZJ("group_id", this.LJIIIZ, c0dpf);
    }
}
