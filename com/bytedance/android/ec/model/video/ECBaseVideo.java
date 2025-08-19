package com.bytedance.android.ec.model.video;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes53.dex */
public class ECBaseVideo implements Serializable {

    @SerializedName("bit_rate")
    public List<BitRate> bitRate;

    @SerializedName("cdn_url_expired")
    public long cdnUrlExpired;

    @SerializedName("cover")
    public UrlModel cover;

    @SerializedName("duration")
    public long duration;

    @SerializedName("play_addr_h264")
    public UrlModel h264PlayAddr;

    @SerializedName("play_addr_h265")
    public UrlModel h265PlayAddr;

    @SerializedName("height")
    public int height;

    @SerializedName("play_addr")
    public UrlModel playAddr;

    @SerializedName("play_addr_lowbr")
    public UrlModel playAddrLowbr;

    @SerializedName("ratio")
    public String ratio;

    @SerializedName("tag")
    public String tags;

    @SerializedName("big_thumbs")
    public List<? extends JsonElement> videoThumbs;

    @SerializedName("width")
    public int width;

    public final List<BitRate> getBitRate() {
        return this.bitRate;
    }

    public final long getCdnUrlExpired() {
        return this.cdnUrlExpired;
    }

    public final UrlModel getCover() {
        return this.cover;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final UrlModel getH264PlayAddr() {
        return this.h264PlayAddr;
    }

    public final UrlModel getH265PlayAddr() {
        return this.h265PlayAddr;
    }

    public final int getHeight() {
        return this.height;
    }

    public final UrlModel getPlayAddr() {
        return this.playAddr;
    }

    public final UrlModel getPlayAddrLowbr() {
        return this.playAddrLowbr;
    }

    public final String getRatio() {
        return this.ratio;
    }

    public final String getTags() {
        return this.tags;
    }

    public final List<JsonElement> getVideoThumbs() {
        return this.videoThumbs;
    }

    public final int getWidth() {
        return this.width;
    }

    public final String getVideoId() {
        String uri;
        UrlModel urlModel = this.playAddr;
        boolean z = false;
        if (urlModel != null && (uri = urlModel.getUri()) != null && uri.length() > 0) {
            z = true;
        }
        if (z) {
            UrlModel urlModel2 = this.playAddr;
            if (urlModel2 == null) {
                return null;
            }
            return urlModel2.getUri();
        }
        UrlModel urlModel3 = this.h265PlayAddr;
        if (urlModel3 == null) {
            return null;
        }
        return urlModel3.getUri();
    }

    public final void setBitRate(List<BitRate> list) {
        this.bitRate = list;
    }

    public final void setCdnUrlExpired(long j) {
        this.cdnUrlExpired = j;
    }

    public final void setCover(UrlModel urlModel) {
        this.cover = urlModel;
    }

    public final void setDuration(long j) {
        this.duration = j;
    }

    public final void setH264PlayAddr(UrlModel urlModel) {
        this.h264PlayAddr = urlModel;
    }

    public final void setH265PlayAddr(UrlModel urlModel) {
        this.h265PlayAddr = urlModel;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setPlayAddr(UrlModel urlModel) {
        this.playAddr = urlModel;
    }

    public final void setPlayAddrLowbr(UrlModel urlModel) {
        this.playAddrLowbr = urlModel;
    }

    public final void setRatio(String str) {
        this.ratio = str;
    }

    public final void setTags(String str) {
        this.tags = str;
    }

    public final void setVideoThumbs(List<? extends JsonElement> list) {
        this.videoThumbs = list;
    }

    public final void setWidth(int i) {
        this.width = i;
    }
}
