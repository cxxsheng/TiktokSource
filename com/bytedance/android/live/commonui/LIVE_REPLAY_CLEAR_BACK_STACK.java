package com.bytedance.android.live.commonui;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes45.dex */
public final class LIVE_REPLAY_CLEAR_BACK_STACK extends SettingKey<Boolean> {
    public static final LIVE_REPLAY_CLEAR_BACK_STACK INSTANCE = new LIVE_REPLAY_CLEAR_BACK_STACK();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_REPLAY_CLEAR_BACK_STACK() {
        Boolean bool = Boolean.TRUE;
        super("live_replay_clear_back_stack", "跳转回放清除直播套娃返回逻辑", bool, bool);
    }
}
