package com.byted.cast.common.bean;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes43.dex */
public class UrlBean {
    public int bitrate;
    public String extra;
    public int height;
    public boolean isDefault;
    public String resolution;
    public String url;
    public String urlType;
    public int width;

    public int getBitrate() {
        return this.bitrate;
    }

    public boolean getDefault() {
        return this.isDefault;
    }

    public String getExtra() {
        return this.extra;
    }

    public int getHeight() {
        return this.height;
    }

    public String getResolution() {
        return this.resolution;
    }

    public String getUrl() {
        return this.url;
    }

    public String getUrlType() {
        return this.urlType;
    }

    public int getWidth() {
        return this.width;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UrlBean{url='");
        sb.append(this.url);
        sb.append('\'');
        sb.append(", resolution='");
        sb.append(this.resolution);
        sb.append('\'');
        sb.append(", bitrate=");
        sb.append(this.bitrate);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", isDefault=");
        sb.append(this.isDefault);
        sb.append(", urlType=");
        sb.append(this.urlType);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setBitrate(int i) {
        this.bitrate = i;
    }

    public void setDefault(boolean z) {
        this.isDefault = z;
    }

    public void setExtra(String str) {
        this.extra = str;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public void setResolution(String str) {
        this.resolution = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void setUrlType(String str) {
        this.urlType = str;
    }

    public void setWidth(int i) {
        this.width = i;
    }
}
