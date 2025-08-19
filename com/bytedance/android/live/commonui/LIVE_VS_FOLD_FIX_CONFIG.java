package com.bytedance.android.live.commonui;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdkapi.model.VSFoldFixConfig;

/* loaded from: classes23.dex */
public final class LIVE_VS_FOLD_FIX_CONFIG extends SettingKey<VSFoldFixConfig> {
    public static final LIVE_VS_FOLD_FIX_CONFIG INSTANCE = new LIVE_VS_FOLD_FIX_CONFIG();

    public LIVE_VS_FOLD_FIX_CONFIG() {
        super("live_vs_fold_fix_config", "折叠屏修复适配节目配置", new VSFoldFixConfig(), new VSFoldFixConfig());
    }
}
