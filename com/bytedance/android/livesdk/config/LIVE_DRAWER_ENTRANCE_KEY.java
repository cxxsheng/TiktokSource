package com.bytedance.android.livesdk.config;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes52.dex */
public final class LIVE_DRAWER_ENTRANCE_KEY extends SSettingKey<List<? extends String>> {
    public static final LIVE_DRAWER_ENTRANCE_KEY INSTANCE = new LIVE_DRAWER_ENTRANCE_KEY();

    public LIVE_DRAWER_ENTRANCE_KEY() {
        super("live_drawer_entrance_key", "抽屉入口", new ArrayList(), new ArrayList());
    }
}
