package com.bytedance.android.livesdk.config;

import com.google.gson.reflect.TypeToken;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;

/* loaded from: classes.dex */
public final class LIVE_INTERACT_PLAY_TOOLBAR_ICON_CONFIG extends SSettingKey<Map<String, ? extends Map<String, ? extends String>>> {
    public static final LIVE_INTERACT_PLAY_TOOLBAR_ICON_CONFIG INSTANCE = new LIVE_INTERACT_PLAY_TOOLBAR_ICON_CONFIG();

    public LIVE_INTERACT_PLAY_TOOLBAR_ICON_CONFIG() {
        super("live_interact_play_toolbar_icon", new TypeToken<Map<String, ? extends Map<String, ? extends String>>>() { // from class: X.01kg
        }.getType(), MapsKt__MapsKt.emptyMap());
    }
}
