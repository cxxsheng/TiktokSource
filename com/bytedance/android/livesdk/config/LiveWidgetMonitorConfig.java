package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LiveWidgetMonitorConfig {

    @SerializedName("enable")
    public boolean enable;

    @SerializedName("enable_async_log")
    public boolean enableAsyncLog;

    @SerializedName("enable_interaction_monitor")
    public boolean enableInteractionMonitor;

    @SerializedName("enable_log")
    public boolean enableLog;

    @SerializedName("enable_metrics")
    public boolean enableMetrics;

    @SerializedName("enable_widget_lifecycle_observer")
    public boolean enableWidgetLifeCycleObserver;

    @SerializedName("enable_widget_load_state_observer")
    public boolean enableWidgetLoadStateObserver;

    @SerializedName("enable_widget_monitor")
    public boolean enableWidgetMonitor;

    @SerializedName("support_widget_metrics_list")
    public ArrayList<String> support_widget_metrics_list = new ArrayList<>();

    public final boolean getEnable() {
        return this.enable;
    }

    public final boolean getEnableAsyncLog() {
        return this.enableAsyncLog;
    }

    public final boolean getEnableInteractionMonitor() {
        return this.enableInteractionMonitor;
    }

    public final boolean getEnableLog() {
        return this.enableLog;
    }

    public final boolean getEnableMetrics() {
        return this.enableMetrics;
    }

    public final boolean getEnableWidgetLifeCycleObserver() {
        return this.enableWidgetLifeCycleObserver;
    }

    public final boolean getEnableWidgetLoadStateObserver() {
        return this.enableWidgetLoadStateObserver;
    }

    public final boolean getEnableWidgetMonitor() {
        return this.enableWidgetMonitor;
    }

    public final ArrayList<String> getSupport_widget_metrics_list() {
        return this.support_widget_metrics_list;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setEnableAsyncLog(boolean z) {
        this.enableAsyncLog = z;
    }

    public final void setEnableInteractionMonitor(boolean z) {
        this.enableInteractionMonitor = z;
    }

    public final void setEnableLog(boolean z) {
        this.enableLog = z;
    }

    public final void setEnableMetrics(boolean z) {
        this.enableMetrics = z;
    }

    public final void setEnableWidgetLifeCycleObserver(boolean z) {
        this.enableWidgetLifeCycleObserver = z;
    }

    public final void setEnableWidgetLoadStateObserver(boolean z) {
        this.enableWidgetLoadStateObserver = z;
    }

    public final void setEnableWidgetMonitor(boolean z) {
        this.enableWidgetMonitor = z;
    }

    public final void setSupport_widget_metrics_list(ArrayList<String> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.support_widget_metrics_list = arrayList;
    }
}
