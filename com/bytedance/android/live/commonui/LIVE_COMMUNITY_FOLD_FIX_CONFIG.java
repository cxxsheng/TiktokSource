package com.bytedance.android.live.commonui;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdkapi.model.CommunityFoldFixConfig;

/* loaded from: classes16.dex */
public final class LIVE_COMMUNITY_FOLD_FIX_CONFIG extends SettingKey<CommunityFoldFixConfig> {
    public static final LIVE_COMMUNITY_FOLD_FIX_CONFIG INSTANCE = new LIVE_COMMUNITY_FOLD_FIX_CONFIG();

    public LIVE_COMMUNITY_FOLD_FIX_CONFIG() {
        super("live_community_fold_fix_config", "折叠屏修复适配社区配置", new CommunityFoldFixConfig(), new CommunityFoldFixConfig());
    }
}
