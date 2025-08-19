package com.bytedance.android.live.commonui;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes35.dex */
public final class LIVE_FOLLOW_ANCHORSELF_ENABLE extends SettingKey<Boolean> {
    public static final LIVE_FOLLOW_ANCHORSELF_ENABLE INSTANCE = new LIVE_FOLLOW_ANCHORSELF_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_FOLLOW_ANCHORSELF_ENABLE() {
        Boolean bool = Boolean.FALSE;
        super("live_follow_anchorself_enable", "主播观看自己直播间，不展示关注按钮", bool, bool);
    }
}
