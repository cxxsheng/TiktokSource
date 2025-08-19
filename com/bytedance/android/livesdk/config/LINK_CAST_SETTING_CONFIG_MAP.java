package com.bytedance.android.livesdk.config;

import com.google.gson.reflect.TypeToken;
import java.util.Map;

/* loaded from: classes2.dex */
public final class LINK_CAST_SETTING_CONFIG_MAP extends SSettingKey<Map<String, ? extends Map<String, ? extends LinkCastSettingConfig>>> {
    public static final LINK_CAST_SETTING_CONFIG_MAP INSTANCE = new LINK_CAST_SETTING_CONFIG_MAP();

    public LINK_CAST_SETTING_CONFIG_MAP() {
        super("interact_open_container_cast_config", new TypeToken<Map<String, ? extends Map<String, ? extends LinkCastSettingConfig>>>() { // from class: X.0G4O
        }.getType(), (Object) null);
    }
}
