package com.bd.im.model.group.tag;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes29.dex */
public final class TagModel implements Serializable {

    @SerializedName("level_key")
    public String levelKey;

    @SerializedName("tag_display_style")
    public TagDisplayStyle tagDisplayStyle;

    @SerializedName("tag_item")
    public TagItem tagItem;

    @SerializedName("tag_key")
    public String tagKey;

    public final String getLevelKey() {
        return this.levelKey;
    }

    public final TagDisplayStyle getTagDisplayStyle() {
        return this.tagDisplayStyle;
    }

    public final TagItem getTagItem() {
        return this.tagItem;
    }

    public final String getTagKey() {
        return this.tagKey;
    }

    public final void setLevelKey(String str) {
        this.levelKey = str;
    }

    public final void setTagDisplayStyle(TagDisplayStyle tagDisplayStyle) {
        this.tagDisplayStyle = tagDisplayStyle;
    }

    public final void setTagItem(TagItem tagItem) {
        this.tagItem = tagItem;
    }

    public final void setTagKey(String str) {
        this.tagKey = str;
    }
}
