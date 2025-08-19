package com.bd.im.model.group.tag;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class TagBanner implements Serializable {

    @SerializedName("image")
    public TagImage image;

    @SerializedName("schema")
    public String schema;

    @SerializedName("sub_title")
    public String subTitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public final TagBanner copy(String str, String str2, TagImage tagImage, String str3) {
        return new TagBanner(str, str2, tagImage, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TagBanner)) {
            return false;
        }
        TagBanner tagBanner = (TagBanner) obj;
        return Intrinsics.areEqual(this.title, tagBanner.title) && Intrinsics.areEqual(this.subTitle, tagBanner.subTitle) && Intrinsics.areEqual(this.image, tagBanner.image) && Intrinsics.areEqual(this.schema, tagBanner.schema);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subTitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        TagImage tagImage = this.image;
        int iHashCode3 = (iHashCode2 + (tagImage == null ? 0 : tagImage.hashCode())) * 31;
        String str3 = this.schema;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TagBanner(title=");
        sb.append(this.title);
        sb.append(", subTitle=");
        sb.append(this.subTitle);
        sb.append(", image=");
        sb.append(this.image);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final TagImage getImage() {
        return this.image;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public TagBanner() {
        this(null, null, null, null);
    }

    public final void setImage(TagImage tagImage) {
        this.image = tagImage;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setSubTitle(String str) {
        this.subTitle = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public TagBanner(String str, String str2, TagImage tagImage, String str3) {
        this.title = str;
        this.subTitle = str2;
        this.image = tagImage;
        this.schema = str3;
    }
}
