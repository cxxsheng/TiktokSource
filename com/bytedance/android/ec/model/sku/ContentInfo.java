package com.bytedance.android.ec.model.sku;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ContentInfo implements Serializable {

    @SerializedName("blank_obj")
    public final BlankObject blankObject;

    @SerializedName("image_obj")
    public final ImageObject imageObject;

    @SerializedName("show_event_track")
    public final Map<String, String> showEventTrack;

    @SerializedName("text_obj")
    public final TextObject textObject;

    public final ContentInfo copy(ImageObject imageObject, TextObject textObject, BlankObject blankObject, Map<String, String> map) {
        return new ContentInfo(imageObject, textObject, blankObject, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ContentInfo)) {
            return false;
        }
        ContentInfo contentInfo = (ContentInfo) obj;
        return Intrinsics.areEqual(this.imageObject, contentInfo.imageObject) && Intrinsics.areEqual(this.textObject, contentInfo.textObject) && Intrinsics.areEqual(this.blankObject, contentInfo.blankObject) && Intrinsics.areEqual(this.showEventTrack, contentInfo.showEventTrack);
    }

    public int hashCode() {
        ImageObject imageObject = this.imageObject;
        int iHashCode = (imageObject == null ? 0 : imageObject.hashCode()) * 31;
        TextObject textObject = this.textObject;
        int iHashCode2 = (iHashCode + (textObject == null ? 0 : textObject.hashCode())) * 31;
        BlankObject blankObject = this.blankObject;
        int iHashCode3 = (iHashCode2 + (blankObject == null ? 0 : blankObject.hashCode())) * 31;
        Map<String, String> map = this.showEventTrack;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ContentInfo(imageObject=");
        sb.append(this.imageObject);
        sb.append(", textObject=");
        sb.append(this.textObject);
        sb.append(", blankObject=");
        sb.append(this.blankObject);
        sb.append(", showEventTrack=");
        sb.append(this.showEventTrack);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final BlankObject getBlankObject() {
        return this.blankObject;
    }

    public final ImageObject getImageObject() {
        return this.imageObject;
    }

    public final Map<String, String> getShowEventTrack() {
        return this.showEventTrack;
    }

    public final TextObject getTextObject() {
        return this.textObject;
    }

    public ContentInfo() {
        this(null, null, null, null);
    }

    public ContentInfo(ImageObject imageObject, TextObject textObject, BlankObject blankObject, Map<String, String> map) {
        this.imageObject = imageObject;
        this.textObject = textObject;
        this.blankObject = blankObject;
        this.showEventTrack = map;
    }
}
