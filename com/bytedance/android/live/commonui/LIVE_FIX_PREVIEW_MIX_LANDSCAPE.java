package com.bytedance.android.live.commonui;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes23.dex */
public final class LIVE_FIX_PREVIEW_MIX_LANDSCAPE extends SettingKey<Boolean> {
    public static final LIVE_FIX_PREVIEW_MIX_LANDSCAPE INSTANCE = new LIVE_FIX_PREVIEW_MIX_LANDSCAPE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_FIX_PREVIEW_MIX_LANDSCAPE() {
        Boolean bool = Boolean.TRUE;
        super("live_fix_preview_mix_landsacpe", "预览流直接进房切横屏问题修复", bool, bool, true);
    }
}
