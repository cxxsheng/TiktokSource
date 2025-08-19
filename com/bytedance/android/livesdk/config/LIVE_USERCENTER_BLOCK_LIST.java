package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class LIVE_USERCENTER_BLOCK_LIST extends SettingKey<List<? extends String>> {
    public static final LIVE_USERCENTER_BLOCK_LIST INSTANCE = new LIVE_USERCENTER_BLOCK_LIST();

    public LIVE_USERCENTER_BLOCK_LIST() {
        super("live_usercenter_block_list", "UserCenter trace上报黑名单", new ArrayList(), new ArrayList());
    }
}
