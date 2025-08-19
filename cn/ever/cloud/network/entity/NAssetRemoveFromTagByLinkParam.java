package cn.ever.cloud.network.entity;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class NAssetRemoveFromTagByLinkParam {

    @SerializedName("links")
    public final List<NTagAssetLink> links;

    @SerializedName("tag_id")
    public final long tagId;

    public final List<NTagAssetLink> getLinks() {
        return this.links;
    }

    public final long getTagId() {
        return this.tagId;
    }

    public NAssetRemoveFromTagByLinkParam(long j, List<NTagAssetLink> links) {
        Intrinsics.checkNotNullParameter(links, "links");
        this.tagId = j;
        this.links = links;
    }
}
