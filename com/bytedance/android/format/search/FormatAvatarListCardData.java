package com.bytedance.android.format.search;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes52.dex */
public final class FormatAvatarListCardData implements Serializable {

    @SerializedName("avatar_alias_name")
    public final String avatarAliasName;

    @SerializedName("avatar_large")
    public final ImageModel avatarLarge;

    @SerializedName("avatar_medium")
    public final ImageModel avatarMedium;

    @SerializedName("avatar_thumb")
    public final ImageModel avatarThumb;

    @SerializedName("cid")
    public final Long cid;

    @SerializedName("discussion_topic")
    public final String discussionTopic;
    public boolean firstClick = true;

    @SerializedName("format_id")
    public final String formatId;

    @SerializedName("format_schema")
    public final String formatSchema;

    @SerializedName("im_bot_id")
    public final Long imBotId;

    @SerializedName("uid")
    public final Long uid;

    public final String getAvatarAliasName() {
        return this.avatarAliasName;
    }

    public final ImageModel getAvatarLarge() {
        return this.avatarLarge;
    }

    public final ImageModel getAvatarMedium() {
        return this.avatarMedium;
    }

    public final ImageModel getAvatarThumb() {
        return this.avatarThumb;
    }

    public final Long getCid() {
        return this.cid;
    }

    public final String getDiscussionTopic() {
        return this.discussionTopic;
    }

    public final boolean getFirstClick() {
        return this.firstClick;
    }

    public final String getFormatId() {
        return this.formatId;
    }

    public final String getFormatSchema() {
        return this.formatSchema;
    }

    public final Long getImBotId() {
        return this.imBotId;
    }

    public final Long getUid() {
        return this.uid;
    }

    public final void setFirstClick(boolean z) {
        this.firstClick = z;
    }
}
