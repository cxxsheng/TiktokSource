package cn.ever.cloud.network.entity;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class NCommandResultData {

    @SerializedName("asset_list")
    public final List<NAsset> assetList;

    @SerializedName("tag")
    public final NPackTag tag;

    public final List<NAsset> getAssetList() {
        return this.assetList;
    }

    public final NPackTag getTag() {
        return this.tag;
    }

    public NCommandResultData(NPackTag nPackTag, List<NAsset> assetList) {
        Intrinsics.checkNotNullParameter(assetList, "assetList");
        this.tag = nPackTag;
        this.assetList = assetList;
    }
}
