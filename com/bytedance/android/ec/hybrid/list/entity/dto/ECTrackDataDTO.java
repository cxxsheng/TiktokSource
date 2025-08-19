package com.bytedance.android.ec.hybrid.list.entity.dto;

import X.C588950Mwc;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class ECTrackDataDTO implements Serializable {
    public static final C588950Mwc Companion = new C588950Mwc();

    @SerializedName("ad_action_data")
    public Map<String, ? extends Object> adActionData;

    @SerializedName("click_data")
    public List<ECExposureDataDTO> clickData;

    @SerializedName("real_common_data")
    public final HashMap<String, Object> commonData;

    @SerializedName("condition_data")
    public List<ECExposureDataDTO> conditionData;

    @SerializedName("exposure_data")
    public List<ECExposureDataDTO> exposureData;

    @SerializedName("feedback_common_data")
    public Map<String, ? extends Object> feedbackCommonData;

    @SerializedName("track_common_data")
    public HashMap<String, Object> trackCommonData;

    @SerializedName("track_data_key")
    public String trackDataKey;

    public final Map<String, Object> getAdActionData() {
        return this.adActionData;
    }

    public final List<ECExposureDataDTO> getClickData() {
        return this.clickData;
    }

    public final HashMap<String, Object> getCommonData() {
        return this.commonData;
    }

    public final List<ECExposureDataDTO> getConditionData() {
        return this.conditionData;
    }

    public final List<ECExposureDataDTO> getExposureData() {
        return this.exposureData;
    }

    public final Map<String, Object> getFeedbackCommonData() {
        return this.feedbackCommonData;
    }

    public final HashMap<String, Object> getTrackCommonData() {
        return this.trackCommonData;
    }

    public final String getTrackDataKey() {
        return this.trackDataKey;
    }

    public final void setAdActionData(Map<String, ? extends Object> map) {
        this.adActionData = map;
    }

    public final void setClickData(List<ECExposureDataDTO> list) {
        this.clickData = list;
    }

    public final void setConditionData(List<ECExposureDataDTO> list) {
        this.conditionData = list;
    }

    public final void setExposureData(List<ECExposureDataDTO> list) {
        this.exposureData = list;
    }

    public final void setFeedbackCommonData(Map<String, ? extends Object> map) {
        this.feedbackCommonData = map;
    }

    public final void setTrackCommonData(HashMap<String, Object> map) {
        this.trackCommonData = map;
    }

    public final void setTrackDataKey(String str) {
        this.trackDataKey = str;
    }
}
