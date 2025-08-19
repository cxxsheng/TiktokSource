package com.bytedance.android.livesdk.config.ai;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveAIConfig {

    @SerializedName("enable")
    public boolean enable;

    @SerializedName("enable_init_pitaya")
    public final boolean enableInitPitaya;

    @SerializedName("engine_version")
    public int engineVersion;

    @SerializedName("recharge_select_enable")
    public boolean rechargeSelectEnable;

    @SerializedName("show_test_debug_view_enable")
    public final boolean showTestDebugViewEnable;

    @SerializedName("show_toast_enable")
    public boolean showToastEnable;

    @SerializedName("update_feature_map_enable")
    public boolean updateFeatureMapEnable;

    @SerializedName("enable_broadcast_preview_listener")
    public boolean enableBroadcastPreviewListener = true;

    @SerializedName("log_enable")
    public boolean logEnable = true;

    @SerializedName("init_type")
    public int initType = 2;

    @SerializedName("log_filter_enable")
    public boolean logFilterEnable = true;

    @SerializedName("applog_run_event_enable")
    public boolean appLogRunEventEnable = true;

    @SerializedName("live_aid")
    public String aid = "359495";

    @SerializedName("put_feature_map_enable")
    public boolean putFeatureMapEnable = true;

    @SerializedName("disable_monitor_infer_business_list")
    public List<String> disableMonitorInferBusinessList = CollectionsKt__CollectionsJVMKt.listOf("aweme_live_feature_manager");

    public final String getAid() {
        return this.aid;
    }

    public final boolean getAppLogRunEventEnable() {
        return this.appLogRunEventEnable;
    }

    public final List<String> getDisableMonitorInferBusinessList() {
        return this.disableMonitorInferBusinessList;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final boolean getEnableBroadcastPreviewListener() {
        return this.enableBroadcastPreviewListener;
    }

    public final boolean getEnableInitPitaya() {
        return this.enableInitPitaya;
    }

    public final int getEngineVersion() {
        return this.engineVersion;
    }

    public final int getInitType() {
        return this.initType;
    }

    public final boolean getLogEnable() {
        return this.logEnable;
    }

    public final boolean getLogFilterEnable() {
        return this.logFilterEnable;
    }

    public final boolean getPutFeatureMapEnable() {
        return this.putFeatureMapEnable;
    }

    public final boolean getRechargeSelectEnable() {
        return this.rechargeSelectEnable;
    }

    public final boolean getShowTestDebugViewEnable() {
        return this.showTestDebugViewEnable;
    }

    public final boolean getShowToastEnable() {
        return this.showToastEnable;
    }

    public final boolean getUpdateFeatureMapEnable() {
        return this.updateFeatureMapEnable;
    }

    public final boolean isMiniEngineEnable() {
        if (this.engineVersion == 0) {
            return true;
        }
        return false;
    }

    public final void setAppLogRunEventEnable(boolean z) {
        this.appLogRunEventEnable = z;
    }

    public final void setDisableMonitorInferBusinessList(List<String> list) {
        this.disableMonitorInferBusinessList = list;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setEnableBroadcastPreviewListener(boolean z) {
        this.enableBroadcastPreviewListener = z;
    }

    public final void setEngineVersion(int i) {
        this.engineVersion = i;
    }

    public final void setInitType(int i) {
        this.initType = i;
    }

    public final void setLogEnable(boolean z) {
        this.logEnable = z;
    }

    public final void setLogFilterEnable(boolean z) {
        this.logFilterEnable = z;
    }

    public final void setPutFeatureMapEnable(boolean z) {
        this.putFeatureMapEnable = z;
    }

    public final void setRechargeSelectEnable(boolean z) {
        this.rechargeSelectEnable = z;
    }

    public final void setShowToastEnable(boolean z) {
        this.showToastEnable = z;
    }

    public final void setUpdateFeatureMapEnable(boolean z) {
        this.updateFeatureMapEnable = z;
    }

    public final void setAid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.aid = str;
    }
}
