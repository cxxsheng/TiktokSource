package com.bytedance.android.live.ai.config;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveDetectionConfig {

    @SerializedName("enable")
    public boolean enable;

    @SerializedName("enable_anchor_detect")
    public boolean enableAnchorDetect;

    @SerializedName("enable_custom_event")
    public boolean enableCustomEvent;

    @SerializedName("show_toast_enable")
    public boolean showToastEnable;

    @SerializedName("custom_event_ignore_list")
    public List<String> customEventIgnoreList = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("detect_interval")
    public int detectInterval = 30;

    @SerializedName("report_level")
    public int reportLevel = 3;

    @SerializedName("required_audience_count")
    public int requiredAudienceCount = 1000;

    @SerializedName("enable_sync")
    public boolean enableSync = true;

    public final List<String> getCustomEventIgnoreList() {
        return this.customEventIgnoreList;
    }

    public final int getDetectInterval() {
        return this.detectInterval;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final boolean getEnableAnchorDetect() {
        return this.enableAnchorDetect;
    }

    public final boolean getEnableCustomEvent() {
        return this.enableCustomEvent;
    }

    public final boolean getEnableSync() {
        return this.enableSync;
    }

    public final int getReportLevel() {
        return this.reportLevel;
    }

    public final int getRequiredAudienceCount() {
        return this.requiredAudienceCount;
    }

    public final boolean getShowToastEnable() {
        return this.showToastEnable;
    }

    public final boolean isAnchorDetectEnable() {
        if (this.enable && this.enableAnchorDetect) {
            return true;
        }
        return false;
    }

    public final boolean isCustomEventEnable() {
        if (this.enable && this.enableCustomEvent) {
            return true;
        }
        return false;
    }

    public final void setDetectInterval(int i) {
        this.detectInterval = i;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setEnableAnchorDetect(boolean z) {
        this.enableAnchorDetect = z;
    }

    public final void setEnableCustomEvent(boolean z) {
        this.enableCustomEvent = z;
    }

    public final void setEnableSync(boolean z) {
        this.enableSync = z;
    }

    public final void setReportLevel(int i) {
        this.reportLevel = i;
    }

    public final void setRequiredAudienceCount(int i) {
        this.requiredAudienceCount = i;
    }

    public final void setShowToastEnable(boolean z) {
        this.showToastEnable = z;
    }

    public final void setCustomEventIgnoreList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.customEventIgnoreList = list;
    }

    public final boolean ignoreCustomEvent(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (isCustomEventEnable() && !this.customEventIgnoreList.contains(eventName)) {
            return false;
        }
        return true;
    }
}
