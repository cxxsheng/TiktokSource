package com.byted.cast.common.api;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes.dex */
public class DisPlayType {
    public String codecs;
    public Integer frameRate;
    public Integer height;
    public String mimeType;
    public Integer width;

    public String getCodecs() {
        return this.codecs;
    }

    public Integer getFrameRate() {
        return this.frameRate;
    }

    public Integer getHeight() {
        return this.height;
    }

    public String getMimeType() {
        return this.mimeType;
    }

    public Integer getWidth() {
        return this.width;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DisPlayType{mimeType='");
        sb.append(this.mimeType);
        sb.append('\'');
        sb.append(", codecs='");
        sb.append(this.codecs);
        sb.append('\'');
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", frameRate=");
        sb.append(this.frameRate);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setCodecs(String str) {
        this.codecs = str;
    }

    public void setFrameRate(Integer num) {
        this.frameRate = num;
    }

    public void setHeight(Integer num) {
        this.height = num;
    }

    public void setMimeType(String str) {
        this.mimeType = str;
    }

    public void setWidth(Integer num) {
        this.width = num;
    }
}
