package com.byted.cast.common.bean;

import com.byted.cast.common.source.ServiceInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.coremedia.iso.boxes.FreeSpaceBox;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes43.dex */
public class MediaInfo {

    @SerializedName("danmaku")
    public DanmakuBean danmaku;

    @SerializedName("dramaBeans")
    public List<DramaBean> dramaBeans;

    @SerializedName("dramaId")
    public String dramaId;
    public HashMap<String, String> extraParam;

    @SerializedName("loopMode")
    public int loopMode;

    @SerializedName("resolution")
    public String resolution;

    @SerializedName("resolutionMode")
    public int resolutionMode;
    public ServiceInfo serviceInfo;

    @SerializedName("shuffle")
    public int shuffle;

    @SerializedName(FreeSpaceBox.TYPE)
    public int skip;

    @SerializedName("speed")
    public float speed = 1.0f;

    @SerializedName("speeds")
    public List<Float> speeds;

    @SerializedName("stretch")
    public int stretch;

    @SerializedName("subtitle")
    public Subtitle subtitle;

    @SerializedName("vid")
    public String vid;

    public DanmakuBean getDanmaku() {
        return this.danmaku;
    }

    public List<DramaBean> getDramaBeans() {
        return this.dramaBeans;
    }

    public String getDramaId() {
        return this.dramaId;
    }

    public HashMap<String, String> getExtraParam() {
        return this.extraParam;
    }

    public int getLoopMode() {
        return this.loopMode;
    }

    public String getResolution() {
        return this.resolution;
    }

    public int getResolutionMode() {
        return this.resolutionMode;
    }

    public ServiceInfo getServiceInfo() {
        return this.serviceInfo;
    }

    public int getShuffle() {
        return this.shuffle;
    }

    public int getSkip() {
        return this.skip;
    }

    public float getSpeed() {
        return this.speed;
    }

    public List<Float> getSpeeds() {
        return this.speeds;
    }

    public int getStretch() {
        return this.stretch;
    }

    public Subtitle getSubtitle() {
        return this.subtitle;
    }

    public String getVid() {
        return this.vid;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MediaInfo{vid=");
        sb.append(this.vid);
        sb.append(", dramaId='");
        sb.append(this.dramaId);
        sb.append('\'');
        sb.append(", loopMode='");
        sb.append(this.loopMode);
        sb.append('\'');
        sb.append(", shuffle='");
        sb.append(this.shuffle);
        sb.append('\'');
        sb.append(", speed='");
        sb.append(this.speed);
        sb.append('\'');
        sb.append(", danmaku='");
        sb.append(this.danmaku);
        sb.append('\'');
        sb.append(", resolution='");
        sb.append(this.resolution);
        sb.append('\'');
        sb.append(", stretch='");
        sb.append(this.stretch);
        sb.append('\'');
        sb.append(", dramaBeans=");
        sb.append(this.dramaBeans);
        sb.append(", skip=");
        sb.append(this.skip);
        sb.append(", speeds=");
        sb.append(this.speeds);
        sb.append(", subtitle=");
        sb.append(this.subtitle);
        sb.append(", serviceInfo=");
        sb.append(this.serviceInfo);
        sb.append(", extraParam=");
        sb.append(this.extraParam);
        sb.append(", resolutionMode=");
        sb.append(this.resolutionMode);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setDanmaku(DanmakuBean danmakuBean) {
        this.danmaku = danmakuBean;
    }

    public void setDramaBeans(List<DramaBean> list) {
        this.dramaBeans = list;
    }

    public void setDramaId(String str) {
        this.dramaId = str;
    }

    public void setExtraParam(HashMap<String, String> map) {
        this.extraParam = map;
    }

    public void setLoopMode(int i) {
        this.loopMode = i;
    }

    public void setResolution(String str) {
        this.resolution = str;
    }

    public void setResolutionMode(int i) {
        this.resolutionMode = i;
    }

    public void setServiceInfo(ServiceInfo serviceInfo) {
        this.serviceInfo = serviceInfo;
    }

    public void setShuffle(int i) {
        this.shuffle = i;
    }

    public void setSkip(int i) {
        this.skip = i;
    }

    public void setSpeed(float f) {
        this.speed = f;
    }

    public void setSpeeds(List<Float> list) {
        this.speeds = list;
    }

    public void setStretch(int i) {
        this.stretch = i;
    }

    public void setSubtitle(Subtitle subtitle) {
        this.subtitle = subtitle;
    }

    public void setVid(String str) {
        this.vid = str;
    }
}
