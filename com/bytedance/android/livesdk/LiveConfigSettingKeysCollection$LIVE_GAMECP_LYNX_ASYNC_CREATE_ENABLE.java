package com.bytedance.android.livesdk;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes.dex */
public final class LiveConfigSettingKeysCollection$LIVE_GAMECP_LYNX_ASYNC_CREATE_ENABLE extends SettingKey<Boolean> {
    public static final LiveConfigSettingKeysCollection$LIVE_GAMECP_LYNX_ASYNC_CREATE_ENABLE INSTANCE = new LiveConfigSettingKeysCollection$LIVE_GAMECP_LYNX_ASYNC_CREATE_ENABLE();

    public LiveConfigSettingKeysCollection$LIVE_GAMECP_LYNX_ASYNC_CREATE_ENABLE() {
        super("live_gamecp_lynx_async_create", "游戏LynxView是否异步创建", Boolean.FALSE, Boolean.TRUE);
    }
}
