package com.bytedance.android.livesdk.config;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class VS_DRAWER_SOURCE_KEY extends SSettingKey<List<? extends String>> {
    public static final VS_DRAWER_SOURCE_KEY INSTANCE = new VS_DRAWER_SOURCE_KEY();

    public VS_DRAWER_SOURCE_KEY() {
        super("vs_drawer_source_key", "vs抽屉入口source_key配置", new ArrayList(), new ArrayList());
    }
}
