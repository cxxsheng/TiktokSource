package cn.ever.cloud.network.entity;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class NPackTag {

    @SerializedName("cover_link")
    public final Long coverLink;

    @SerializedName("cover_md5")
    public final String coverMd5;

    @SerializedName("created_at_utc")
    public final long createdAtUtc;

    @SerializedName("creator_id")
    public final long creatorId;

    @SerializedName("deleted")
    public final boolean deleted;

    @SerializedName("desc")
    public final String desc;

    @SerializedName("display_name")
    public final String displayName;

    @SerializedName("id")
    public final long id;

    @SerializedName("modified_time_utc")
    public final long modifiedTimeUtc;

    public final Long getCoverLink() {
        return this.coverLink;
    }

    public final String getCoverMd5() {
        return this.coverMd5;
    }

    public final long getCreatedAtUtc() {
        return this.createdAtUtc;
    }

    public final long getCreatorId() {
        return this.creatorId;
    }

    public final boolean getDeleted() {
        return this.deleted;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final long getId() {
        return this.id;
    }

    public final long getModifiedTimeUtc() {
        return this.modifiedTimeUtc;
    }

    public NPackTag(long j, String displayName, long j2, boolean z, long j3, long j4, String str, Long l, String str2) {
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        this.id = j;
        this.displayName = displayName;
        this.creatorId = j2;
        this.deleted = z;
        this.modifiedTimeUtc = j3;
        this.createdAtUtc = j4;
        this.coverMd5 = str;
        this.coverLink = l;
        this.desc = str2;
    }
}
