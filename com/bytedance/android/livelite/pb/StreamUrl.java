package com.bytedance.android.livelite.pb;

import android.text.TextUtils;
import com.bytedance.android.livelite.pb.LiveCoreSDKData;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes51.dex */
public class StreamUrl implements Serializable {

    @SerializedName("candidate_resolution")
    public List<String> candidateResolution;

    @SerializedName("rtmp_pull_url_params")
    public String defaultPullSdkParams;

    @SerializedName("default_resolution")
    public String defaultResolution;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public StreamUrlExtra extra;

    @SerializedName("flv_pull_url")
    public Map<String, String> flvPullUrl;

    @SerializedName("id")
    public long id;

    @SerializedName("id_str")
    public String idStr;

    @SerializedName("live_core_sdk_data")
    public LiveCoreSDKData liveCoreSDKData;

    @SerializedName("play")
    public PlaySetting play;

    @SerializedName("pull_datas")
    public Map<String, LiveCoreSDKData.PullData> pullDatas;

    @SerializedName("flv_pull_url_params")
    public Map<String, String> pullSdkParams;

    @SerializedName("rtmp_push_url_params")
    public String pushSdkParams;

    @SerializedName("push_urls")
    public List<String> pushUrlList;

    @SerializedName("resolution_name")
    public Map<String, String> resolutionName;

    @SerializedName("rtmp_pull_url")
    public String rtmpPullUrl;

    @SerializedName("rtmp_push_url")
    public String rtmpPushUrl;

    @SerializedName("stream_control_type")
    public int streamControlType;

    @SerializedName("stream_orientation")
    public int streamOrientation;

    @SerializedName("vr_type")
    public int vrType;
    public final LinkedHashMap<String, String> qualityMap = new LinkedHashMap<>();
    public final LinkedHashMap<String, String> sdkParamsMap = new LinkedHashMap<>();
    public final LinkedList<LiveCoreSDKData.Quality> qualityList = new LinkedList<>();
    public String defaultQualityName = null;
    public String lowestQualityName = null;
    public LiveCoreSDKData.Quality multiDefaultQuality = null;
    public LiveCoreSDKData.Quality multiLowestQuality = null;

    public static class PlaySetting implements Serializable {

        @SerializedName("horizontal")
        public String horizontal;

        @SerializedName("vertical")
        public String vertical;

        public String getHorizontal() {
            return this.horizontal;
        }

        public String getVertical() {
            return this.vertical;
        }

        public void setHorizontal(String str) {
            this.horizontal = str;
        }

        public void setVertical(String str) {
            this.vertical = str;
        }
    }

    public StreamUrlExtra getExtra() {
        return this.extra;
    }

    public LiveCoreSDKData getLiveCoreSDKData() {
        return this.liveCoreSDKData;
    }

    public String getMultiStreamData() {
        LiveCoreSDKData liveCoreSDKData = this.liveCoreSDKData;
        if (liveCoreSDKData != null && liveCoreSDKData.getPullData() != null) {
            return this.liveCoreSDKData.getPullData().getStreamData();
        }
        return null;
    }

    public String getMultiStreamDefaultQualitySdkKey() {
        LiveCoreSDKData liveCoreSDKData = this.liveCoreSDKData;
        if (liveCoreSDKData != null && liveCoreSDKData.getDefaultQuality() != null) {
            return this.liveCoreSDKData.getDefaultQuality().sdkKey;
        }
        return null;
    }

    public void validateMultiPullData() {
        this.multiDefaultQuality = null;
        this.multiLowestQuality = null;
        this.qualityList.clear();
        LiveCoreSDKData liveCoreSDKData = this.liveCoreSDKData;
        if (liveCoreSDKData == null) {
            return;
        }
        if (liveCoreSDKData.getQualityList() != null && this.liveCoreSDKData.getQualityList().size() >= 0) {
            for (LiveCoreSDKData.Quality quality : this.liveCoreSDKData.getQualityList()) {
                this.qualityList.add(quality);
                if (this.multiLowestQuality == null) {
                    this.multiLowestQuality = quality;
                }
            }
        }
        this.multiDefaultQuality = this.liveCoreSDKData.getDefaultQuality();
        if (this.qualityList.isEmpty()) {
            LiveCoreSDKData.Quality quality2 = this.multiDefaultQuality;
            this.multiLowestQuality = quality2;
            this.qualityList.add(quality2);
        }
    }

    public void validatePullUrl() {
        String str;
        String str2;
        this.qualityMap.clear();
        this.sdkParamsMap.clear();
        this.defaultQualityName = null;
        this.lowestQualityName = null;
        List<String> list = this.candidateResolution;
        if (list != null && this.resolutionName != null && this.flvPullUrl != null) {
            for (String str3 : list) {
                String str4 = this.resolutionName.get(str3);
                if (str4 != null && (str = this.flvPullUrl.get(str3)) != null) {
                    Map<String, String> map = this.pullSdkParams;
                    if (map == null) {
                        str2 = null;
                    } else {
                        str2 = map.get(str3);
                    }
                    this.qualityMap.put(str4, str);
                    this.sdkParamsMap.put(str4, str2);
                    if (str3.equals(this.defaultResolution) || this.defaultQualityName == null) {
                        this.defaultQualityName = str4;
                    }
                    if (this.lowestQualityName == null) {
                        this.lowestQualityName = str4;
                    }
                }
            }
        }
        Map<String, String> map2 = this.resolutionName;
        if (map2 != null && map2.size() > 0 && !TextUtils.isEmpty(this.defaultResolution)) {
            String str5 = this.resolutionName.get(this.defaultResolution);
            this.defaultQualityName = str5;
            if (!TextUtils.isEmpty(str5) && !TextUtils.isEmpty(this.rtmpPullUrl)) {
                if (this.qualityMap.isEmpty()) {
                    this.lowestQualityName = this.defaultQualityName;
                }
                this.qualityMap.put(this.defaultQualityName, this.rtmpPullUrl);
                this.sdkParamsMap.put(this.defaultQualityName, this.defaultPullSdkParams);
            }
        }
        if (this.qualityMap.isEmpty() && !TextUtils.isEmpty(this.rtmpPullUrl)) {
            this.defaultQualityName = "default";
            this.lowestQualityName = "default";
            this.qualityMap.put("default", this.rtmpPullUrl);
            this.sdkParamsMap.put(this.defaultQualityName, this.defaultPullSdkParams);
        }
    }
}
