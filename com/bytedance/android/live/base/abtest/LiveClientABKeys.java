package com.bytedance.android.live.base.abtest;

/* loaded from: classes25.dex */
public interface LiveClientABKeys {
    public static final ClientABTestKey<Boolean> LIVE_REV_LINK_ENTER_OPT;
    public static final ClientABTestKey<Boolean> LIVE_REV_LINK_FEED_MINI_ENABLE;
    public static final ClientABTestKey<String> LIZ;
    public static final ClientABTestKey<Boolean> LIZIZ;
    public static final ClientABTestKey<Integer> LIZJ;
    public static final ClientABTestKey<Integer> LIZLLL;

    static {
        new ClientABTestKey("live_background_download_live_resource_plugin", Boolean.class, Boolean.TRUE);
        LIZ = new ClientABTestKey<>("live_certification_setting_face_identify", String.class, "ali_cloud");
        Boolean bool = Boolean.FALSE;
        LIVE_REV_LINK_FEED_MINI_ENABLE = new ClientABTestKey<>("ttlive_rev_link_feed_mini_enable", Boolean.class, bool, true, 1);
        LIZIZ = new ClientABTestKey<>("live_schema_enter_live_opt", Boolean.class, bool, true, 1);
        LIZJ = new ClientABTestKey<>("live_search_enter_live_opt", Integer.class, 0, true, 1);
        LIVE_REV_LINK_ENTER_OPT = new ClientABTestKey<>("ttlive_rev_link_enter_opt", Boolean.class, bool, true, 1);
        LIZLLL = new ClientABTestKey<>("live_real_name_opt", Integer.class, 0, true, 1);
    }
}
