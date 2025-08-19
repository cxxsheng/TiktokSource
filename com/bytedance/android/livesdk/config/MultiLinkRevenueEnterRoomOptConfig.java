package com.bytedance.android.livesdk.config;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes52.dex */
public final class MultiLinkRevenueEnterRoomOptConfig {

    @SerializedName("logic_widget_enable")
    public boolean logicWidgetEnable;

    @SerializedName("pre_load_dynamic_container_on_feedview")
    public boolean preLoadDynamicContainerOnFeedView;

    @SerializedName("pre_load_dynamic_container_when_idle")
    public boolean preLoadDynamicContainerWhenIdle;

    @SerializedName("total_enable")
    public boolean totalEnable;

    @SerializedName("jsb_trans_opt")
    public boolean jsbTansOpt = true;

    @SerializedName("async_load_lynx")
    public boolean asyncLoadLynx = true;

    @SerializedName("adjust_layer_delay")
    public long adjustLayerDelay = 1000;

    @SerializedName("advance_load_lynx")
    public boolean advanceLoadLynx = true;

    @SerializedName("slow_function_opt")
    public boolean slowFunctionOpt = true;

    @SerializedName("pre_load_idle_delay")
    public long preloadIdleDelay = ImSdkSlowDbOpCostLimitSettings.DEFAULT;

    @SerializedName("pre_load_root_widget_size")
    public int preLoadRootWidgetSize = 1;

    @SerializedName("pre_load_render_widget_size")
    public int preLoadRenderWidgetSize = 3;

    @SerializedName("memory_leak_fix")
    public boolean memoryLeakFix = true;

    @SerializedName("memory_leak_opt")
    public boolean memoryLeakOpt = true;

    @SerializedName("ktv_memory_leak_opt")
    public boolean ktvMemoryLeakOpt = true;

    @SerializedName("flymic_effect_fix")
    public boolean flymicEffectFix = true;

    @SerializedName("reload_when_failed")
    public boolean reloadWhenFailed = true;

    @SerializedName("reload_count")
    public int reloadCount = 3;

    @SerializedName("live_multilink_dynamic_code_cache")
    public boolean liveMultiLinkDynamicCodeCache = true;

    public final long adjustLayerDelay() {
        return this.adjustLayerDelay;
    }

    public final boolean advanceLoadLynx() {
        return this.advanceLoadLynx;
    }

    public final boolean asyncLoadLynx() {
        return this.asyncLoadLynx;
    }

    public final boolean enableFlymicEffectFix() {
        return this.flymicEffectFix;
    }

    public final boolean enableJsbTransferOpt() {
        return this.jsbTansOpt;
    }

    public final boolean enableKTVMemoryLeakOpt() {
        return this.ktvMemoryLeakOpt;
    }

    public final boolean enableMemoryLeakFix() {
        return this.memoryLeakFix;
    }

    public final boolean enableMemoryLeakOpt() {
        return this.memoryLeakOpt;
    }

    public final boolean enableMultiLinkDynamicCodeCache() {
        return this.liveMultiLinkDynamicCodeCache;
    }

    public final boolean enablePreLoadDynamicContainerOnFeedView() {
        return this.preLoadDynamicContainerOnFeedView;
    }

    public final boolean enablePreLoadDynamicContainerWhenIdle() {
        return this.preLoadDynamicContainerWhenIdle;
    }

    public final boolean enableReloadWhenFailed() {
        return this.reloadWhenFailed;
    }

    public final int getPreLoadRenderWidgetSize() {
        return this.preLoadRenderWidgetSize;
    }

    public final int getPreLoadRootWidgetSize() {
        return this.preLoadRootWidgetSize;
    }

    public final long getPreloadIdleDelay() {
        return this.preloadIdleDelay;
    }

    public final boolean isTotalEnable() {
        return this.totalEnable;
    }

    public final boolean logicWidgetEnable() {
        return this.logicWidgetEnable;
    }

    public final int reloadCount() {
        return this.reloadCount;
    }

    public final boolean slowFunctionOpt() {
        return this.slowFunctionOpt;
    }
}
