package cn.ever.cloud.network.entity;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class NAssetAddToTagByLinkParam {

    @SerializedName("added_at_utc")
    public final long addedAtUtc;

    @SerializedName("links")
    public final List<NTagAssetLink> links;

    @SerializedName("predefine_album_edit")
    public final Boolean predefineAlbumEdit;

    @SerializedName("tag_id")
    public final long tagId;

    public final long getAddedAtUtc() {
        return this.addedAtUtc;
    }

    public final List<NTagAssetLink> getLinks() {
        return this.links;
    }

    public final Boolean getPredefineAlbumEdit() {
        return this.predefineAlbumEdit;
    }

    public final long getTagId() {
        return this.tagId;
    }

    public NAssetAddToTagByLinkParam(long j, List<NTagAssetLink> links, long j2, Boolean bool) {
        Intrinsics.checkNotNullParameter(links, "links");
        this.tagId = j;
        this.links = links;
        this.addedAtUtc = j2;
        this.predefineAlbumEdit = bool;
    }
}
