package com.bytedance.android.live.feature.config;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* loaded from: classes16.dex */
public final class LiveFeatureEventFilterConfig {

    @SerializedName("live_append_params_map")
    public Map<String, ? extends List<String>> liveAppendParamsMap;

    @SerializedName("live_append_realtime_params_map")
    public Map<String, ? extends List<String>> liveAppendRealtimeParamsMap;

    @SerializedName("live_features_collection")
    public List<String> liveFeaturesCollection;

    @SerializedName("live_features_collection_event_list")
    public List<String> liveFeaturesCollectionEventList;

    public final Map<String, List<String>> getLiveAppendParamsMap() {
        return this.liveAppendParamsMap;
    }

    public final Map<String, List<String>> getLiveAppendRealtimeParamsMap() {
        return this.liveAppendRealtimeParamsMap;
    }

    public final List<String> getLiveFeaturesCollection() {
        return this.liveFeaturesCollection;
    }

    public final List<String> getLiveFeaturesCollectionEventList() {
        return this.liveFeaturesCollectionEventList;
    }

    public final void setLiveAppendParamsMap(Map<String, ? extends List<String>> map) {
        this.liveAppendParamsMap = map;
    }

    public final void setLiveAppendRealtimeParamsMap(Map<String, ? extends List<String>> map) {
        this.liveAppendRealtimeParamsMap = map;
    }

    public final void setLiveFeaturesCollection(List<String> list) {
        this.liveFeaturesCollection = list;
    }

    public final void setLiveFeaturesCollectionEventList(List<String> list) {
        this.liveFeaturesCollectionEventList = list;
    }
}
