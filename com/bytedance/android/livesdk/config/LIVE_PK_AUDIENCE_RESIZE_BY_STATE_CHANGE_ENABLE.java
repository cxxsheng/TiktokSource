package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_PK_AUDIENCE_RESIZE_BY_STATE_CHANGE_ENABLE extends SSettingKey<Boolean> {
    public static final LIVE_PK_AUDIENCE_RESIZE_BY_STATE_CHANGE_ENABLE INSTANCE = new LIVE_PK_AUDIENCE_RESIZE_BY_STATE_CHANGE_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_PK_AUDIENCE_RESIZE_BY_STATE_CHANGE_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("live_pk_audience_reset_by_pull_state_enable", "观众端依赖拉流时机触发状态重置", bool, bool);
    }
}
