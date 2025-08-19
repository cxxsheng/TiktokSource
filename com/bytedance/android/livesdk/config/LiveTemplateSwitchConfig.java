package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;

/* loaded from: classes34.dex */
public final class LiveTemplateSwitchConfig {

    @SerializedName("template_enable")
    public boolean enable = true;

    @SerializedName("component_switch")
    public Map<String, Boolean> componentSwitch = MapsKt__MapsKt.emptyMap();

    public final Map<String, Boolean> getComponentSwitch() {
        return this.componentSwitch;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final void setComponentSwitch(Map<String, Boolean> map) {
        this.componentSwitch = map;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }
}
