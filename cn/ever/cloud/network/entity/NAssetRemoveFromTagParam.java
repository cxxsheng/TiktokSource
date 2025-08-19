package cn.ever.cloud.network.entity;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class NAssetRemoveFromTagParam {

    @SerializedName("asset_ids")
    public final List<Long> assetIds;

    @SerializedName("tag_id")
    public final long tagId;

    public final List<Long> getAssetIds() {
        return this.assetIds;
    }

    public final long getTagId() {
        return this.tagId;
    }

    public NAssetRemoveFromTagParam(long j, List<Long> assetIds) {
        Intrinsics.checkNotNullParameter(assetIds, "assetIds");
        this.tagId = j;
        this.assetIds = assetIds;
    }
}
