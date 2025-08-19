package com.bytedance.android.livesdk.config;

import com.bytedance.android.livesdk.asset.AssetIdMap;

/* loaded from: classes8.dex */
public final class ASSET_ANIM_ID_MAP extends SSettingKey<AssetIdMap> {
    public static final ASSET_ANIM_ID_MAP INSTANCE = new ASSET_ANIM_ID_MAP();

    public ASSET_ANIM_ID_MAP() {
        super("webcast_asset_anim_id_map", "动态下发的特效ID的集合", new AssetIdMap(), new AssetIdMap());
    }
}
