package cn.ever.cloud.network.entity;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes6.dex */
public final class NVideoStatus {

    @SerializedName("asset_id")
    public final long assetId;

    @SerializedName("status")
    public final long status;

    public final long getAssetId() {
        return this.assetId;
    }

    public final long getStatus() {
        return this.status;
    }

    public NVideoStatus(long j, long j2) {
        this.assetId = j;
        this.status = j2;
    }
}
