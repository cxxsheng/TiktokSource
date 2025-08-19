package com.bytedance.android.ec.model.video;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes53.dex */
public class UrlModel implements Serializable {

    @SerializedName("file_cs")
    public String fileCheckSum;

    @SerializedName("file_hash")
    public String fileHash;

    @SerializedName("height")
    public int height;

    @SerializedName("data_size")
    public long size;

    @SerializedName("uri")
    public String uri;

    @SerializedName("url_key")
    public String urlKey;

    @SerializedName("url_list")
    public List<String> urlList;

    @SerializedName("width")
    public int width;

    public final String getFileCheckSum() {
        return this.fileCheckSum;
    }

    public final String getFileHash() {
        return this.fileHash;
    }

    public final int getHeight() {
        return this.height;
    }

    public final long getSize() {
        return this.size;
    }

    public final String getUri() {
        return this.uri;
    }

    public final String getUrlKey() {
        return this.urlKey;
    }

    public final List<String> getUrlList() {
        return this.urlList;
    }

    public final int getWidth() {
        return this.width;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UrlModel {uri='");
        sb.append(this.uri);
        sb.append("', urlList=");
        sb.append(this.urlList);
        sb.append(", urlKey=");
        sb.append(this.urlKey);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void setFileCheckSum(String str) {
        this.fileCheckSum = str;
    }

    public final void setFileCheckSumValue(String str) {
        this.fileCheckSum = str;
    }

    public final void setFileHash(String str) {
        this.fileHash = str;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setSize(long j) {
        this.size = j;
    }

    public final void setUri(String str) {
        this.uri = str;
    }

    public final void setUrlKey(String str) {
        this.urlKey = str;
    }

    public final void setUrlList(List<String> list) {
        this.urlList = list;
    }

    public final void setWidth(int i) {
        this.width = i;
    }
}
