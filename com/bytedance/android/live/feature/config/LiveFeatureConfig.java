package com.bytedance.android.live.feature.config;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveFeatureConfig {

    @SerializedName("feature_applog_listener_events")
    public List<String> featureApplogListenerEvents;

    @SerializedName("feature_test_enable")
    public boolean featureTestEnable;

    @SerializedName("test_feature_map")
    public Map<String, ? extends Object> featureTestMap;

    @SerializedName("live_fuzzy_comment_string_list")
    public List<String> liveFuzzyCommentStringList;

    @SerializedName("live_not_fuzzy_comment_string_list")
    public List<String> liveNotFuzzyCommentStringList;

    @SerializedName("log_enable")
    public boolean logEnable;

    @SerializedName("mock_feature_enable")
    public boolean mockFeatureEnable;

    @SerializedName("mock_feature_map")
    public Map<String, ? extends Object> mockFeatureMap;

    @SerializedName("portrait_center_setup_enable")
    public boolean portraitCenterSetupEnable;

    @SerializedName("preview_stay_duration_report_list")
    public List<Integer> previewStayDurationReportList;

    @SerializedName("preview_stay_duration_update_period")
    public long previewStayDurationUpdatePeriod;

    @SerializedName("publish_point_list")
    public String[] publishPointList;

    @SerializedName("reacquire_feature_list")
    public List<String> reacquireFeatureList;

    @SerializedName("room_stay_duration_report_list")
    public List<Integer> roomStayDurationReportList;

    @SerializedName("room_stay_duration_update_period")
    public long roomStayDurationUpdatePeriod;

    @SerializedName("timer_update_feature_map")
    public Map<String, ? extends Object> timerUpdateFeatureMap;

    @SerializedName("enable")
    public boolean enable = true;

    @SerializedName("init_type")
    public int initType = 2;

    @SerializedName("keva_opt_enable")
    public boolean kevaOptEnable = true;

    @SerializedName("live_feature_producer_enable")
    public boolean liveFeatureProducerEnable = true;

    @SerializedName("feature_interceptor_enable")
    public boolean featureInterceptorEnable = true;

    @SerializedName("feature_applog_listener_enable")
    public boolean featureApplogListenerEnable = true;

    @SerializedName("log_logic_feature_provider_enable")
    public boolean featureLogLogicFeatureProviderEnable = true;

    @SerializedName("recent_frequency_value")
    public int recentFrequencyValue = 5;

    @SerializedName("recent_session_value")
    public float recentSessionValue = 30.0f;

    @SerializedName("watch_session_threshold")
    public float watchSessionThreshold = 5.0f;

    @SerializedName("deadline_value")
    public int deadlineValue = 7;

    @SerializedName("portrait_center_enable")
    public boolean portraitCenterEnable = true;

    @SerializedName("portrait_center_get_type_list")
    public List<Integer> portraitCenterGetTypeList = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 2});

    @SerializedName("portrait_center_update_interval")
    public long portraitCenterUpdateInterval = 5000;

    @SerializedName("feature_test_frequency")
    public long featureTestFrequency = ImSdkSlowDbOpCostLimitSettings.DEFAULT;

    @SerializedName("reacquire_feature_when_getFeatureMap_enable")
    public boolean reacquireFeatureEnable = true;

    @SerializedName("reacquire_feature_interval")
    public long reacquireFeatureInterval = ImSdkSlowDbOpCostLimitSettings.DEFAULT;

    @SerializedName("feed_feature_producer_list")
    public List<String> feedFeatureProducerList = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"common", "portrait", "commercialize", "feed_aweme", "pitaya"});

    @SerializedName("timer_update_preview_performance_data_enable")
    public boolean timerUpdatePreviewPerformanceDataEnable = true;

    @SerializedName("time_opt_enable")
    public boolean timeOptEnable = true;

    @SerializedName("feature_update_frequency")
    public long timerUpdateFrequency = 1000;

    @SerializedName("room_stay_duration_update_Interval_in_sec")
    public int roomStayDurationUpdateInterval = 5;

    @SerializedName("preview_stay_duration_update_Interval_in_sec")
    public int previewStayDurationUpdateInterval = 5;

    public final int getDeadlineValue() {
        return this.deadlineValue;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final boolean getFeatureApplogListenerEnable() {
        return this.featureApplogListenerEnable;
    }

    public final List<String> getFeatureApplogListenerEvents() {
        return this.featureApplogListenerEvents;
    }

    public final boolean getFeatureInterceptorEnable() {
        return this.featureInterceptorEnable;
    }

    public final boolean getFeatureLogLogicFeatureProviderEnable() {
        return this.featureLogLogicFeatureProviderEnable;
    }

    public final boolean getFeatureTestEnable() {
        return this.featureTestEnable;
    }

    public final long getFeatureTestFrequency() {
        return this.featureTestFrequency;
    }

    public final Map<String, Object> getFeatureTestMap() {
        return this.featureTestMap;
    }

    public final List<String> getFeedFeatureProducerList() {
        return this.feedFeatureProducerList;
    }

    public final int getInitType() {
        return this.initType;
    }

    public final boolean getKevaOptEnable() {
        return this.kevaOptEnable;
    }

    public final boolean getLiveFeatureProducerEnable() {
        return this.liveFeatureProducerEnable;
    }

    public final List<String> getLiveFuzzyCommentStringList() {
        return this.liveFuzzyCommentStringList;
    }

    public final List<String> getLiveNotFuzzyCommentStringList() {
        return this.liveNotFuzzyCommentStringList;
    }

    public final boolean getLogEnable() {
        return this.logEnable;
    }

    public final boolean getMockFeatureEnable() {
        return this.mockFeatureEnable;
    }

    public final Map<String, Object> getMockFeatureMap() {
        return this.mockFeatureMap;
    }

    public final boolean getPortraitCenterEnable() {
        return this.portraitCenterEnable;
    }

    public final List<Integer> getPortraitCenterGetTypeList() {
        return this.portraitCenterGetTypeList;
    }

    public final boolean getPortraitCenterSetupEnable() {
        return this.portraitCenterSetupEnable;
    }

    public final long getPortraitCenterUpdateInterval() {
        return this.portraitCenterUpdateInterval;
    }

    public final List<Integer> getPreviewStayDurationReportList() {
        return this.previewStayDurationReportList;
    }

    public final int getPreviewStayDurationUpdateInterval() {
        return this.previewStayDurationUpdateInterval;
    }

    public final long getPreviewStayDurationUpdatePeriod() {
        return this.previewStayDurationUpdatePeriod;
    }

    public final boolean getReacquireFeatureEnable() {
        return this.reacquireFeatureEnable;
    }

    public final long getReacquireFeatureInterval() {
        return this.reacquireFeatureInterval;
    }

    public final int getRecentFrequencyValue() {
        return this.recentFrequencyValue;
    }

    public final float getRecentSessionValue() {
        return this.recentSessionValue;
    }

    public final List<Integer> getRoomStayDurationReportList() {
        return this.roomStayDurationReportList;
    }

    public final int getRoomStayDurationUpdateInterval() {
        return this.roomStayDurationUpdateInterval;
    }

    public final long getRoomStayDurationUpdatePeriod() {
        return this.roomStayDurationUpdatePeriod;
    }

    public final boolean getTimeOptEnable() {
        return this.timeOptEnable;
    }

    public final Map<String, Object> getTimerUpdateFeatureMap() {
        return this.timerUpdateFeatureMap;
    }

    public final long getTimerUpdateFrequency() {
        return this.timerUpdateFrequency;
    }

    public final boolean getTimerUpdatePreviewPerformanceDataEnable() {
        return this.timerUpdatePreviewPerformanceDataEnable;
    }

    public final float getWatchSessionThreshold() {
        return this.watchSessionThreshold;
    }

    public final String[] getPublishPointList() {
        String[] strArr = this.publishPointList;
        if (strArr != null && strArr.length != 0) {
            Intrinsics.checkNotNull(strArr);
            return strArr;
        }
        return new String[]{"vrthird2d", "vrthird", "vrfantasy", "thirdgame", "stage", "third", "media", "game", "fantasy", "radio", "format", "encryption"};
    }

    public final List<String> getReacquireFeatureList() {
        List<String> list = this.reacquireFeatureList;
        if (list != null && !list.isEmpty()) {
            List<String> list2 = this.reacquireFeatureList;
            Intrinsics.checkNotNull(list2);
            return list2;
        }
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"memory_available_rate", "ui_stall_rate", "avg_stall_ui_rate_per_week", "avg_stall_ui_video_rate_per_week", "avg_enter_room_duration_per_week", "performance_monitor_ready", "net_quality", "downstream_throughput_kbps", "screen_brightness", "cur_environment_brightness", "auto_brightness_enable", "current_media_volume_percent", "live_watch_duration", "audience_change_definition", "cur_day_of_week", "cur_hour", "live_brightness", "is_enable_personal_recommend", "stay_live_duration", "live_quit_dialog_show_interval", "current_resolution", "current_resolution_level", "last_play_resolution_key", "cur_minute", "cur_minute_in_day", "anchor_fans_count", "anchor_follow_count", "follow_status", "anchor_gender", "live_duration", "drawer_preload_interval", "drawer_preload_interval_app", "drawer_open_interval", "drawer_open_interval_app", "enter_inner_live_scene", "app_stay_duration", "non_live_stay_duration", "preview_stay_duration"});
    }

    public final void setDeadlineValue(int i) {
        this.deadlineValue = i;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setFeatureApplogListenerEnable(boolean z) {
        this.featureApplogListenerEnable = z;
    }

    public final void setFeatureApplogListenerEvents(List<String> list) {
        this.featureApplogListenerEvents = list;
    }

    public final void setFeatureInterceptorEnable(boolean z) {
        this.featureInterceptorEnable = z;
    }

    public final void setFeatureLogLogicFeatureProviderEnable(boolean z) {
        this.featureLogLogicFeatureProviderEnable = z;
    }

    public final void setFeatureTestEnable(boolean z) {
        this.featureTestEnable = z;
    }

    public final void setFeatureTestFrequency(long j) {
        this.featureTestFrequency = j;
    }

    public final void setFeatureTestMap(Map<String, ? extends Object> map) {
        this.featureTestMap = map;
    }

    public final void setFeedFeatureProducerList(List<String> list) {
        this.feedFeatureProducerList = list;
    }

    public final void setInitType(int i) {
        this.initType = i;
    }

    public final void setKevaOptEnable(boolean z) {
        this.kevaOptEnable = z;
    }

    public final void setLiveFeatureProducerEnable(boolean z) {
        this.liveFeatureProducerEnable = z;
    }

    public final void setLiveFuzzyCommentStringList(List<String> list) {
        this.liveFuzzyCommentStringList = list;
    }

    public final void setLiveNotFuzzyCommentStringList(List<String> list) {
        this.liveNotFuzzyCommentStringList = list;
    }

    public final void setLogEnable(boolean z) {
        this.logEnable = z;
    }

    public final void setMockFeatureEnable(boolean z) {
        this.mockFeatureEnable = z;
    }

    public final void setMockFeatureMap(Map<String, ? extends Object> map) {
        this.mockFeatureMap = map;
    }

    public final void setPortraitCenterEnable(boolean z) {
        this.portraitCenterEnable = z;
    }

    public final void setPortraitCenterGetTypeList(List<Integer> list) {
        this.portraitCenterGetTypeList = list;
    }

    public final void setPortraitCenterSetupEnable(boolean z) {
        this.portraitCenterSetupEnable = z;
    }

    public final void setPortraitCenterUpdateInterval(long j) {
        this.portraitCenterUpdateInterval = j;
    }

    public final void setPreviewStayDurationReportList(List<Integer> list) {
        this.previewStayDurationReportList = list;
    }

    public final void setPreviewStayDurationUpdateInterval(int i) {
        this.previewStayDurationUpdateInterval = i;
    }

    public final void setPreviewStayDurationUpdatePeriod(long j) {
        this.previewStayDurationUpdatePeriod = j;
    }

    public final void setReacquireFeatureEnable(boolean z) {
        this.reacquireFeatureEnable = z;
    }

    public final void setReacquireFeatureInterval(long j) {
        this.reacquireFeatureInterval = j;
    }

    public final void setRecentFrequencyValue(int i) {
        this.recentFrequencyValue = i;
    }

    public final void setRecentSessionValue(float f) {
        this.recentSessionValue = f;
    }

    public final void setRoomStayDurationReportList(List<Integer> list) {
        this.roomStayDurationReportList = list;
    }

    public final void setRoomStayDurationUpdateInterval(int i) {
        this.roomStayDurationUpdateInterval = i;
    }

    public final void setRoomStayDurationUpdatePeriod(long j) {
        this.roomStayDurationUpdatePeriod = j;
    }

    public final void setTimeOptEnable(boolean z) {
        this.timeOptEnable = z;
    }

    public final void setTimerUpdateFeatureMap(Map<String, ? extends Object> map) {
        this.timerUpdateFeatureMap = map;
    }

    public final void setTimerUpdateFrequency(long j) {
        this.timerUpdateFrequency = j;
    }

    public final void setTimerUpdatePreviewPerformanceDataEnable(boolean z) {
        this.timerUpdatePreviewPerformanceDataEnable = z;
    }

    public final void setWatchSessionThreshold(float f) {
        this.watchSessionThreshold = f;
    }
}
