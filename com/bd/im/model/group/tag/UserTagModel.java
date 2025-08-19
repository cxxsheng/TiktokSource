package com.bd.im.model.group.tag;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes29.dex */
public final class UserTagModel implements Serializable {

    @SerializedName("tag_key")
    public String tagKey;

    @SerializedName("user_tag_level")
    public UserTagLevel userTagLevel;

    public final String getTagKey() {
        return this.tagKey;
    }

    public final UserTagLevel getUserTagLevel() {
        return this.userTagLevel;
    }

    public final void setTagKey(String str) {
        this.tagKey = str;
    }

    public final void setUserTagLevel(UserTagLevel userTagLevel) {
        this.userTagLevel = userTagLevel;
    }
}
