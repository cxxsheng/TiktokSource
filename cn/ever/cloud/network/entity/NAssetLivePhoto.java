package cn.ever.cloud.network.entity;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes6.dex */
public final class NAssetLivePhoto {

    @SerializedName("size")
    public final long size;

    public final long getSize() {
        return this.size;
    }

    public NAssetLivePhoto(long j) {
        this.size = j;
    }
}
