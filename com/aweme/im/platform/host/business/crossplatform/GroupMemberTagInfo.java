package com.aweme.im.platform.host.business.crossplatform;

import com.bd.im.model.group.tag.TagItem;
import com.bd.im.model.group.tag.UserTagLevel;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes29.dex */
public final class GroupMemberTagInfo implements Serializable {

    @SerializedName("member_uid")
    public String memberUid;

    @SerializedName("tag_item")
    public TagItem tagItem;

    @SerializedName("tag_key")
    public String tagKey;

    @SerializedName("user_tag_level")
    public UserTagLevel userTagLevel;

    public final String getMemberUid() {
        return this.memberUid;
    }

    public final TagItem getTagItem() {
        return this.tagItem;
    }

    public final String getTagKey() {
        return this.tagKey;
    }

    public final UserTagLevel getUserTagLevel() {
        return this.userTagLevel;
    }

    public final void setMemberUid(String str) {
        this.memberUid = str;
    }

    public final void setTagItem(TagItem tagItem) {
        this.tagItem = tagItem;
    }

    public final void setTagKey(String str) {
        this.tagKey = str;
    }

    public final void setUserTagLevel(UserTagLevel userTagLevel) {
        this.userTagLevel = userTagLevel;
    }
}
