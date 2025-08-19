package cn.ever.cloud.network.entity;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class NCreateTagParam {

    @SerializedName("cover_link")
    public final Long coverLink;

    @SerializedName("cover_md5")
    public final String coverMd5;

    @SerializedName("created_at_utc")
    public final Long createdAtUtc;

    @SerializedName("tag_name")
    public final String tagName;

    public final Long getCoverLink() {
        return this.coverLink;
    }

    public final String getCoverMd5() {
        return this.coverMd5;
    }

    public final Long getCreatedAtUtc() {
        return this.createdAtUtc;
    }

    public final String getTagName() {
        return this.tagName;
    }

    public NCreateTagParam(String tagName, String str, Long l, Long l2) {
        Intrinsics.checkNotNullParameter(tagName, "tagName");
        this.tagName = tagName;
        this.coverMd5 = str;
        this.coverLink = l;
        this.createdAtUtc = l2;
    }
}
