package X;

import com.bytedance.android.live.base.abtest.ClientABTestKey;

/* renamed from: X.0nuA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public interface InterfaceC1456830nuA {
    public static final ClientABTestKey<Boolean> LIZ;
    public static final ClientABTestKey<Boolean> LIZIZ;
    public static final ClientABTestKey<Boolean> LIZJ;
    public static final ClientABTestKey<Boolean> LIZLLL;
    public static final ClientABTestKey<Boolean> LJ;
    public static final ClientABTestKey<Boolean> LJFF;
    public static final ClientABTestKey<Boolean> LJI;
    public static final ClientABTestKey<Boolean> LJII;

    static {
        Boolean bool = Boolean.FALSE;
        LIZ = new ClientABTestKey<>("ttlive_rev_link_feed_multi_enable", Boolean.class, bool, true, 1);
        LIZIZ = new ClientABTestKey<>("ttlive_rev_link_enter_opt", Boolean.class, bool, true, 1);
        new ClientABTestKey("ttlive_rev_link_hub_reuse_opt", Boolean.class, bool, true, 1);
        LIZJ = new ClientABTestKey<>("ttlive_rev_link_multi_enter_opt", Boolean.class, bool, true, 1);
        LIZLLL = new ClientABTestKey<>("ttlive_rev_link_feed_half_screen_expose", Boolean.class, bool, true, 1);
        LJ = new ClientABTestKey<>("ttlive_rev_link_feed_opt", Boolean.class, bool, true, 1);
        LJFF = new ClientABTestKey<>("live_pre_request_other_anchors_profile", Boolean.class, bool, false, 1);
        LJI = new ClientABTestKey<>("live_default_select_recharge_preview_gift", Boolean.class, bool, false, 1);
        LJII = new ClientABTestKey<>("live_big_gift_combo_click_opt", Boolean.class, bool, false, 1);
    }
}
