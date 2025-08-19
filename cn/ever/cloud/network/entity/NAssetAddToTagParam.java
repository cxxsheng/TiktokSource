package cn.ever.cloud.network.entity;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class NAssetAddToTagParam {

    @SerializedName("added_at_utc")
    public final long addedAtUtc;

    @SerializedName("asset_ids")
    public final List<Long> assetIds;

    @SerializedName("tag_id")
    public final long tagId;

    public final long getAddedAtUtc() {
        return this.addedAtUtc;
    }

    public final List<Long> getAssetIds() {
        return this.assetIds;
    }

    public final long getTagId() {
        return this.tagId;
    }

    public NAssetAddToTagParam(long j, List<Long> assetIds, long j2) {
        Intrinsics.checkNotNullParameter(assetIds, "assetIds");
        this.tagId = j;
        this.assetIds = assetIds;
        this.addedAtUtc = j2;
    }
}
