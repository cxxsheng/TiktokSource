package com.bytedance.android.live.commonui;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes13.dex */
public final class LIVE_DISPLAY_TEXT_VIEW_INVALIDATE extends SettingKey<Boolean> {
    public static final LIVE_DISPLAY_TEXT_VIEW_INVALIDATE INSTANCE = new LIVE_DISPLAY_TEXT_VIEW_INVALIDATE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_DISPLAY_TEXT_VIEW_INVALIDATE() {
        Boolean bool = Boolean.TRUE;
        super("live_display_text_view_invalidate", "高级消息是否开启刷新", bool, bool, false);
    }
}
