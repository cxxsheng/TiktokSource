package com.bytedance.android.livesdk.config;

/* loaded from: classes52.dex */
public final class LIVE_PK_SINGLE_VIEW_OVERLAP_CHECK extends SSettingKey<Boolean> {
    public static final LIVE_PK_SINGLE_VIEW_OVERLAP_CHECK INSTANCE = new LIVE_PK_SINGLE_VIEW_OVERLAP_CHECK();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_PK_SINGLE_VIEW_OVERLAP_CHECK() {
        Boolean bool = Boolean.TRUE;
        super("live_pk_single_view_overlap_check", "PK单View重叠区域检查", bool, bool);
    }
}
