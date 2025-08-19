package com.bytedance.android.ec.model.inflowfeed;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes53.dex */
public final class VideoModelStruct {

    @SerializedName("backup_url")
    public final String backupUrl;

    @SerializedName("duration")
    public final Integer duration;

    @SerializedName("height")
    public final Integer height;

    @SerializedName("main_url")
    public final String mainUrl;

    @SerializedName("url_expire")
    public final Integer urlExpire;

    @SerializedName("vid")
    public final String vid;

    @SerializedName("width")
    public final Integer width;

    public final String getBackupUrl() {
        return this.backupUrl;
    }

    public final Integer getDuration() {
        return this.duration;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final String getMainUrl() {
        return this.mainUrl;
    }

    public final Integer getUrlExpire() {
        return this.urlExpire;
    }

    public final String getVid() {
        return this.vid;
    }

    public final Integer getWidth() {
        return this.width;
    }
}
