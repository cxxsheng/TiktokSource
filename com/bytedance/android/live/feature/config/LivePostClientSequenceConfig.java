package com.bytedance.android.live.feature.config;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;

/* loaded from: classes16.dex */
public final class LivePostClientSequenceConfig {

    @SerializedName("cache_features_enable_type")
    public int cacheFeaturesEnableType;

    @SerializedName("enable_change_report_form")
    public boolean changeReportFormEnable;

    @SerializedName("enable_send_log_async")
    public final boolean enableSendLogAsync;

    @SerializedName("enter_anchor_id_opt_enable")
    public boolean enterAnchorIdOptEnable;

    @SerializedName("feature_manager_single_feature_map")
    public Map<String, String> featureManagerSingleFeatureMap;

    @SerializedName("feature_name_to_index_map")
    public Map<String, String> feedNameToIndexMap;

    @SerializedName("feed_single_feature_map")
    public Map<String, String> feedSingleFeatureToIndexMap;

    @SerializedName("live_play_begin_enable")
    public boolean livePlayBeginEnable;

    @SerializedName("live_recommend_info_features_map")
    public Map<String, ? extends List<Integer>> liveRecommendInfoFeatureMap;

    @SerializedName("live_single_feature_map")
    public Map<String, Boolean> liveSingleFeatureMap;

    @SerializedName("log_enable")
    public boolean logEnable;

    @SerializedName("enable_feed_feats_report")
    public boolean feedRequestEnable = true;

    @SerializedName("feed_feats_report_method")
    public int postEnable = 1;

    @SerializedName("feats_count")
    public int size = 50;

    @SerializedName("feats_time_limit")
    public int limitTimeInSec = 300;

    @SerializedName("enable_submit_feature_report")
    public boolean submitRequestEnable = true;

    @SerializedName("enable_submit_feature_report_v2")
    public boolean submitRequestEnableV2 = true;

    @SerializedName("enable_submit_feature_report_v3")
    public boolean submitRequestEnableV3 = true;

    public final int getCacheFeaturesEnableType() {
        return this.cacheFeaturesEnableType;
    }

    public final boolean getChangeReportFormEnable() {
        return this.changeReportFormEnable;
    }

    public final boolean getEnableSendLogAsync() {
        return this.enableSendLogAsync;
    }

    public final boolean getEnterAnchorIdOptEnable() {
        return this.enterAnchorIdOptEnable;
    }

    public final Map<String, String> getFeatureManagerSingleFeatureMap() {
        return this.featureManagerSingleFeatureMap;
    }

    public final Map<String, String> getFeedNameToIndexMap() {
        return this.feedNameToIndexMap;
    }

    public final boolean getFeedRequestEnable() {
        return this.feedRequestEnable;
    }

    public final Map<String, String> getFeedSingleFeatureToIndexMap() {
        return this.feedSingleFeatureToIndexMap;
    }

    public final int getLimitTimeInSec() {
        return this.limitTimeInSec;
    }

    public final boolean getLivePlayBeginEnable() {
        return this.livePlayBeginEnable;
    }

    public final Map<String, List<Integer>> getLiveRecommendInfoFeatureMap() {
        return this.liveRecommendInfoFeatureMap;
    }

    public final Map<String, Boolean> getLiveSingleFeatureMap() {
        return this.liveSingleFeatureMap;
    }

    public final boolean getLogEnable() {
        return this.logEnable;
    }

    public final int getPostEnable() {
        return this.postEnable;
    }

    public final int getSize() {
        return this.size;
    }

    public final boolean getSubmitRequestEnable() {
        return this.submitRequestEnable;
    }

    public final boolean getSubmitRequestEnableV2() {
        return this.submitRequestEnableV2;
    }

    public final boolean getSubmitRequestEnableV3() {
        return this.submitRequestEnableV3;
    }

    public final boolean feedRequestPostEnable() {
        if (this.postEnable == 1) {
            return true;
        }
        return false;
    }

    public final boolean isEnable() {
        if (!this.feedRequestEnable && !this.submitRequestEnable) {
            return false;
        }
        return true;
    }

    public LivePostClientSequenceConfig() {
        Boolean bool = Boolean.TRUE;
        this.liveSingleFeatureMap = MapsKt__MapsKt.mapOf(TuplesKt.to("draw_room_id", bool), TuplesKt.to("request_from", bool), TuplesKt.to("enter_source", bool));
        this.feedSingleFeatureToIndexMap = MapsKt__MapsKt.mapOf(TuplesKt.to("cl_ai_har_rct", "28"), TuplesKt.to("cl_ai_ohr_rct", "29"), TuplesKt.to("cl_ai_ohr_habit", "30"), TuplesKt.to("is_low_power_mode", "42"), TuplesKt.to("font_app_setting", "43"), TuplesKt.to("overall_score", "44"), TuplesKt.to("app_launch_score", "45"), TuplesKt.to("network_speed", "46"), TuplesKt.to("is_mute", "47"), TuplesKt.to("cur_volume", "48"), TuplesKt.to("headphones", "49"), TuplesKt.to("feed_index_in_session", "50"), TuplesKt.to("daily_session_index", "51"), TuplesKt.to("live_index_in_session", "52"), TuplesKt.to("refer_page", "53"));
        this.liveRecommendInfoFeatureMap = MapsKt__MapsKt.mapOf(TuplesKt.to("live_content_abslot0", CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 2})), TuplesKt.to("live_content_abslot1", CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 2})), TuplesKt.to("live_content_abslot2", CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 2})), TuplesKt.to("live_content_cluster_500", CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 2})), TuplesKt.to("live_content_cluster_2k", CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 2})), TuplesKt.to("live_content_cluster_5w", CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 2})), TuplesKt.to("live_content_his_cluster_5k", CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 2})), TuplesKt.to("live_content_his_cluster_20w", CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 2})), TuplesKt.to("feed_draw_client_targets_rec_info", CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 2})));
        this.logEnable = true;
        this.enableSendLogAsync = true;
    }

    public final void setCacheFeaturesEnableType(int i) {
        this.cacheFeaturesEnableType = i;
    }

    public final void setChangeReportFormEnable(boolean z) {
        this.changeReportFormEnable = z;
    }

    public final void setEnterAnchorIdOptEnable(boolean z) {
        this.enterAnchorIdOptEnable = z;
    }

    public final void setFeatureManagerSingleFeatureMap(Map<String, String> map) {
        this.featureManagerSingleFeatureMap = map;
    }

    public final void setFeedNameToIndexMap(Map<String, String> map) {
        this.feedNameToIndexMap = map;
    }

    public final void setFeedRequestEnable(boolean z) {
        this.feedRequestEnable = z;
    }

    public final void setFeedSingleFeatureToIndexMap(Map<String, String> map) {
        this.feedSingleFeatureToIndexMap = map;
    }

    public final void setLimitTimeInSec(int i) {
        this.limitTimeInSec = i;
    }

    public final void setLivePlayBeginEnable(boolean z) {
        this.livePlayBeginEnable = z;
    }

    public final void setLiveRecommendInfoFeatureMap(Map<String, ? extends List<Integer>> map) {
        this.liveRecommendInfoFeatureMap = map;
    }

    public final void setLiveSingleFeatureMap(Map<String, Boolean> map) {
        this.liveSingleFeatureMap = map;
    }

    public final void setLogEnable(boolean z) {
        this.logEnable = z;
    }

    public final void setPostEnable(int i) {
        this.postEnable = i;
    }

    public final void setSize(int i) {
        this.size = i;
    }

    public final void setSubmitRequestEnable(boolean z) {
        this.submitRequestEnable = z;
    }

    public final void setSubmitRequestEnableV2(boolean z) {
        this.submitRequestEnableV2 = z;
    }

    public final void setSubmitRequestEnableV3(boolean z) {
        this.submitRequestEnableV3 = z;
    }
}
