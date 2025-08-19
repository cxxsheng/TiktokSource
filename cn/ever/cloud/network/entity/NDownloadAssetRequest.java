package cn.ever.cloud.network.entity;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes49.dex */
public final class NDownloadAssetRequest {
    public static final Companion Companion = new Companion();

    @SerializedName("asset_id")
    public final long assetId;

    @SerializedName("livephoto_video")
    public final Boolean livephotoVideo;

    public static final class Companion {
    }

    public final long getAssetId() {
        return this.assetId;
    }

    public final Boolean getLivephotoVideo() {
        return this.livephotoVideo;
    }

    public NDownloadAssetRequest(long j, Boolean bool) {
        this.assetId = j;
        this.livephotoVideo = bool;
    }
}
