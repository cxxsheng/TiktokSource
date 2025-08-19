package com.bytedance.android.livehostapi.business.castscreen.bean;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LiveCastResolutionInfo {
    public int urlExpire;
    public String url = "";
    public String resolution = "";
    public String showResolution = "";
    public String resolutionText = "";
    public Long pixelCount = 0L;
    public Integer videoWidth = 0;
    public Integer videoHeight = 0;
    public Float ratio = Float.valueOf(0.0f);

    public final Long getPixelCount() {
        return this.pixelCount;
    }

    public final Float getRatio() {
        return this.ratio;
    }

    public final String getResolution() {
        return this.resolution;
    }

    public final String getResolutionText() {
        return this.resolutionText;
    }

    public final String getShowResolution() {
        return this.showResolution;
    }

    public final String getUrl() {
        return this.url;
    }

    public final int getUrlExpire() {
        return this.urlExpire;
    }

    public final Integer getVideoHeight() {
        return this.videoHeight;
    }

    public final Integer getVideoWidth() {
        return this.videoWidth;
    }

    public int hashCode() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.url);
        sb.append(this.resolution);
        sb.append(this.showResolution);
        return StringBuilderCache.release(sb).hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveCastResolutionInfo(url='");
        sb.append(this.url);
        sb.append("', resolution='");
        sb.append(this.resolution);
        sb.append("', showResolution='");
        sb.append(this.showResolution);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public final void setPixelCount(Long l) {
        this.pixelCount = l;
    }

    public final void setRatio(Float f) {
        this.ratio = f;
    }

    public final void setResolutionText(String str) {
        this.resolutionText = str;
    }

    public final void setUrlExpire(int i) {
        this.urlExpire = i;
    }

    public final void setVideoHeight(Integer num) {
        this.videoHeight = num;
    }

    public final void setVideoWidth(Integer num) {
        this.videoWidth = num;
    }

    public final void setResolution(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.resolution = str;
    }

    public final void setShowResolution(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.showResolution = str;
    }

    public final void setUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.url = str;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof LiveCastResolutionInfo)) {
            return false;
        }
        LiveCastResolutionInfo liveCastResolutionInfo = (LiveCastResolutionInfo) obj;
        if (!Intrinsics.areEqual(this.url, liveCastResolutionInfo.url) || !Intrinsics.areEqual(this.resolution, liveCastResolutionInfo.resolution) || !Intrinsics.areEqual(this.showResolution, liveCastResolutionInfo.showResolution)) {
            return false;
        }
        return true;
    }
}
