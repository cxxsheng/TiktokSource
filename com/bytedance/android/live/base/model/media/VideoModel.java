package com.bytedance.android.live.base.model.media;

import android.text.TextUtils;
import com.bytedance.android.live.api.IImageModel;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes17.dex */
public class VideoModel {
    public static final CoverType DEFAULT_COVER_TYPE = CoverType.LARGE;

    @SerializedName("allow_cache")
    public boolean allowCache;

    @SerializedName("avg_color")
    public int avgColor;

    @SerializedName("cover_medium")
    public IImageModel coverMediumModel;

    @SerializedName("cover")
    public IImageModel coverModel;

    @SerializedName("cover_thumb")
    public IImageModel coverThumbModel;

    @SerializedName("download_url")
    public List<String> downloadList;

    @SerializedName("duration")
    public double duration;

    @SerializedName(alternate = {"dynamic_cover"}, value = "cover_animated")
    public IImageModel dynamicCoverModel;

    @SerializedName("first_frame")
    public IImageModel firstFrame;

    @SerializedName("gif_type")
    public int gifType;

    @SerializedName("gif_url_list")
    public List<String> gifUrlList;

    @SerializedName("height")
    public int height;

    @SerializedName("long_duration")
    public float longDuration;

    @SerializedName("long_uri")
    public String longUri;

    @SerializedName("long_url")
    public List<String> longUrls;

    @SerializedName("quality_info")
    public List<Object> qualityInfo;

    @SerializedName("uri")
    public String uri;

    @SerializedName("url_list")
    public List<String> urlList;

    @SerializedName("videoLocalPath")
    public String videoLocalPath;

    @SerializedName("watermark")
    public boolean waterMark;

    @SerializedName("width")
    public int width;

    @SerializedName("preload_size")
    public int preloadSize = 512000;
    public CoverType mCoverType = DEFAULT_COVER_TYPE;

    /* loaded from: classes13.dex */
    public enum CoverType {
        LARGE,
        MEDIUM,
        THUMB
    }

    public List<Object> getBitRate() {
        return this.qualityInfo;
    }

    public IImageModel getCoverMediumModel() {
        return this.coverMediumModel;
    }

    public IImageModel getCoverModel() {
        return this.coverModel;
    }

    public IImageModel getCoverThumbModel() {
        return this.coverThumbModel;
    }

    public CoverType getCoverType() {
        return this.mCoverType;
    }

    public List<String> getDownloadList() {
        return this.downloadList;
    }

    public double getDuration() {
        return this.duration;
    }

    public IImageModel getDynamicCoverModel() {
        return this.dynamicCoverModel;
    }

    public IImageModel getFirstFrame() {
        return this.firstFrame;
    }

    public int getGifType() {
        return this.gifType;
    }

    public List<String> getGifUrlList() {
        return this.gifUrlList;
    }

    public int getHeight() {
        return this.height;
    }

    public float getLongDuration() {
        return this.longDuration;
    }

    public String getLongUri() {
        return this.longUri;
    }

    public List<String> getLongUrls() {
        return this.longUrls;
    }

    public int getPreloadSize() {
        return this.preloadSize;
    }

    public List<Object> getQualityInfo() {
        return this.qualityInfo;
    }

    public String getUri() {
        return this.uri;
    }

    public List<String> getUrlList() {
        return this.urlList;
    }

    public String getVideoLocalPath() {
        return this.videoLocalPath;
    }

    public int getWidth() {
        return this.width;
    }

    public boolean isAllowCache() {
        return this.allowCache;
    }

    public boolean isWaterMark() {
        return this.waterMark;
    }

    public String getUnbitratedUri() {
        if (TextUtils.isEmpty(getUri())) {
            return "";
        }
        return getUri();
    }

    public void setAllowCache(boolean z) {
        this.allowCache = z;
    }

    public void setCoverMediumModel(IImageModel iImageModel) {
        this.coverMediumModel = iImageModel;
    }

    public void setCoverModel(IImageModel iImageModel) {
        this.coverModel = iImageModel;
    }

    public void setCoverThumbModel(IImageModel iImageModel) {
        this.coverThumbModel = iImageModel;
    }

    public void setCoverType(CoverType coverType) {
        this.mCoverType = coverType;
    }

    public void setDownloadList(List<String> list) {
        this.downloadList = list;
    }

    public void setDuration(double d) {
        this.duration = d;
    }

    public void setDynamicCoverModel(IImageModel iImageModel) {
        this.dynamicCoverModel = iImageModel;
    }

    public void setFirstFrame(IImageModel iImageModel) {
        this.firstFrame = iImageModel;
    }

    public void setGifType(int i) {
        this.gifType = i;
    }

    public void setGifUrlList(List<String> list) {
        this.gifUrlList = list;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public void setLongDuration(float f) {
        this.longDuration = f;
    }

    public void setLongUri(String str) {
        this.longUri = str;
    }

    public void setLongUrls(List<String> list) {
        this.longUrls = list;
    }

    public void setPreloadSize(int i) {
        this.preloadSize = i;
    }

    public void setQualityInfo(List<Object> list) {
        this.qualityInfo = list;
    }

    public void setUri(String str) {
        this.uri = str;
    }

    public void setUrlList(List<String> list) {
        this.urlList = list;
    }

    public void setVideoLocalPath(String str) {
        this.videoLocalPath = str;
    }

    public void setWaterMark(boolean z) {
        this.waterMark = z;
    }

    public void setWidth(int i) {
        this.width = i;
    }
}
