package com.bd.im.model.group.tag;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class TagImage implements Serializable {

    @SerializedName("height")
    public Integer height;

    @SerializedName("image_url_dark")
    public String imageUrlDark;

    @SerializedName("image_url_light")
    public String imageUrlLight;

    @SerializedName("width")
    public Integer width;

    public final TagImage copy(String str, String str2, Integer num, Integer num2) {
        return new TagImage(str, str2, num, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TagImage)) {
            return false;
        }
        TagImage tagImage = (TagImage) obj;
        return Intrinsics.areEqual(this.imageUrlLight, tagImage.imageUrlLight) && Intrinsics.areEqual(this.imageUrlDark, tagImage.imageUrlDark) && Intrinsics.areEqual(this.width, tagImage.width) && Intrinsics.areEqual(this.height, tagImage.height);
    }

    public int hashCode() {
        String str = this.imageUrlLight;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.imageUrlDark;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.width;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.height;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TagImage(imageUrlLight=");
        sb.append(this.imageUrlLight);
        sb.append(", imageUrlDark=");
        sb.append(this.imageUrlDark);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final String getImageUrlDark() {
        return this.imageUrlDark;
    }

    public final String getImageUrlLight() {
        return this.imageUrlLight;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public TagImage() {
        this(null, null, 0, 0);
    }

    public final void setHeight(Integer num) {
        this.height = num;
    }

    public final void setImageUrlDark(String str) {
        this.imageUrlDark = str;
    }

    public final void setImageUrlLight(String str) {
        this.imageUrlLight = str;
    }

    public final void setWidth(Integer num) {
        this.width = num;
    }

    public TagImage(String str, String str2, Integer num, Integer num2) {
        this.imageUrlLight = str;
        this.imageUrlDark = str2;
        this.width = num;
        this.height = num2;
    }
}
