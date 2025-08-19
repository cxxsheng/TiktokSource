package cn.ever.cloud.network.entity;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class NGetVideoPlayerRequest {
    public static final Companion Companion = new Companion();

    @SerializedName("asset_ids")
    public final List<Long> assetIds;

    public static final class Companion {
    }

    public final List<Long> getAssetIds() {
        return this.assetIds;
    }

    public NGetVideoPlayerRequest(List<Long> assetIds) {
        Intrinsics.checkNotNullParameter(assetIds, "assetIds");
        this.assetIds = assetIds;
    }
}
