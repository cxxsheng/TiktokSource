package com.bytedance.android.ec.hybrid.data.entity;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes7.dex */
public final class ECImageDTO implements Serializable {

    @SerializedName("biz_tag")
    public String bizTag;

    @SerializedName("scene_tag")
    public String sceneTag;

    @SerializedName("specified_disk_cache")
    public String specifiedDiskCache;

    @SerializedName("url")
    public String url;

    @SerializedName("urls")
    public List<String> urls;

    public final String getBizTag() {
        return this.bizTag;
    }

    public final String getSceneTag() {
        return this.sceneTag;
    }

    public final String getSpecifiedDiskCache() {
        return this.specifiedDiskCache;
    }

    public final String getUrl() {
        return this.url;
    }

    public final List<String> getUrls() {
        return this.urls;
    }

    public final void setBizTag(String str) {
        this.bizTag = str;
    }

    public final void setSceneTag(String str) {
        this.sceneTag = str;
    }

    public final void setSpecifiedDiskCache(String str) {
        this.specifiedDiskCache = str;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public final void setUrls(List<String> list) {
        this.urls = list;
    }
}
