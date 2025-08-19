package com.byted.cast.common.bean;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes17.dex */
public class Subtitle {
    public String language;
    public String startTime;
    public int switchStatus;
    public String url;

    public String getLanguage() {
        return this.language;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public int getSwitchStatus() {
        return this.switchStatus;
    }

    public String getUrl() {
        return this.url;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Subtitle{switchStatus=");
        sb.append(this.switchStatus);
        sb.append(", language='");
        sb.append(this.language);
        sb.append('\'');
        sb.append(", startTime='");
        sb.append(this.startTime);
        sb.append('\'');
        sb.append(", url='");
        sb.append(this.url);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setLanguage(String str) {
        this.language = str;
    }

    public void setStartTime(String str) {
        this.startTime = str;
    }

    public void setSwitchStatus(int i) {
        this.switchStatus = i;
    }

    public void setUrl(String str) {
        this.url = str;
    }
}
