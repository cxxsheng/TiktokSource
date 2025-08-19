package com.bytedance.android.live.commonui;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdkapi.model.LiveUnifyBoxConfig;

/* loaded from: classes16.dex */
public final class LIVE_UNIFY_BOX_CONFIG extends SettingKey<LiveUnifyBoxConfig> {
    public static final LIVE_UNIFY_BOX_CONFIG INSTANCE = new LIVE_UNIFY_BOX_CONFIG();

    public LIVE_UNIFY_BOX_CONFIG() {
        super("live_unify_box_setting", "集装箱配置", new LiveUnifyBoxConfig(), new LiveUnifyBoxConfig());
    }
}
