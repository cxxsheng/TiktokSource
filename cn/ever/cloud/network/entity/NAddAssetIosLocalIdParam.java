package cn.ever.cloud.network.entity;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class NAddAssetIosLocalIdParam {

    @SerializedName("asset_id")
    public final long assetId;

    @SerializedName("ios_local_ids")
    public final List<String> iosLocalIds;

    public final long getAssetId() {
        return this.assetId;
    }

    public final List<String> getIosLocalIds() {
        return this.iosLocalIds;
    }

    public NAddAssetIosLocalIdParam(long j, List<String> iosLocalIds) {
        Intrinsics.checkNotNullParameter(iosLocalIds, "iosLocalIds");
        this.assetId = j;
        this.iosLocalIds = iosLocalIds;
    }
}
