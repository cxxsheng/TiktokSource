package com.bytedance.android.ec.model.playback;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes36.dex */
public final class ExplainReplaySubTitle implements Serializable {

    @SerializedName("format")
    public final String format;

    @SerializedName("id")
    public final long id;

    @SerializedName("language_code")
    public final String languageCode;

    @SerializedName("language_id")
    public final String languageId;

    @SerializedName("url")
    public final String url;

    @SerializedName("url_expire")
    public final long urlExpire;

    @SerializedName("video_subtitle_id")
    public final int videoSubTitleId;

    public final String getFormat() {
        return this.format;
    }

    public final long getId() {
        return this.id;
    }

    public final String getLanguageCode() {
        return this.languageCode;
    }

    public final String getLanguageId() {
        return this.languageId;
    }

    public final String getUrl() {
        return this.url;
    }

    public final long getUrlExpire() {
        return this.urlExpire;
    }

    public final int getVideoSubTitleId() {
        return this.videoSubTitleId;
    }
}
