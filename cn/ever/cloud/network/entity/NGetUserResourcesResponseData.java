package cn.ever.cloud.network.entity;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class NGetUserResourcesResponseData {

    @SerializedName("asset_list")
    public final List<NAsset> assetList;

    @SerializedName("tag_list")
    public final List<NPackTag> tagList;

    @SerializedName("user_profile")
    public final NUserProfile userProfile;

    public final List<NAsset> getAssetList() {
        return this.assetList;
    }

    public final List<NPackTag> getTagList() {
        return this.tagList;
    }

    public final NUserProfile getUserProfile() {
        return this.userProfile;
    }

    public NGetUserResourcesResponseData(List<NAsset> assetList, List<NPackTag> tagList, NUserProfile nUserProfile) {
        Intrinsics.checkNotNullParameter(assetList, "assetList");
        Intrinsics.checkNotNullParameter(tagList, "tagList");
        this.assetList = assetList;
        this.tagList = tagList;
        this.userProfile = nUserProfile;
    }
}
