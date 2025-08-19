package cn.ever.cloud.network.entity;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes6.dex */
public final class NGetAssetEncRequest {
    public static final Companion Companion = new Companion();

    @SerializedName("asset_id")
    public final long assetId;

    public static final class Companion {
    }

    public final long getAssetId() {
        return this.assetId;
    }

    public NGetAssetEncRequest(long j) {
        this.assetId = j;
    }
}
