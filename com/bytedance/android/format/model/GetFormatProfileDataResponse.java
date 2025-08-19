package com.bytedance.android.format.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes52.dex */
public final class GetFormatProfileDataResponse implements Serializable {

    @SerializedName("avatar_alias_name")
    public String avatarAliasName;

    @SerializedName("avatar_large")
    public UrlStruct avatarLarge;

    @SerializedName("avatar_medium")
    public UrlStruct avatarMedium;

    @SerializedName("avatar_thumb")
    public UrlStruct avatarThumb;

    @SerializedName("im_bot_id")
    public Long botId;

    @SerializedName("discussion_topic")
    public String discussionTopic;

    @SerializedName("format_digital_human_id")
    public Long formatDigitalHumanId;

    @SerializedName("format_id")
    public Long formatID;

    @SerializedName("nick_name")
    public String nickName;

    @SerializedName("skill_infos")
    public List<Object> skillInfos;

    @SerializedName("str_format_id")
    public String strFormatId;

    @SerializedName("user_count")
    public Long userCount;

    public final String getAvatarAliasName() {
        return this.avatarAliasName;
    }

    public final UrlStruct getAvatarLarge() {
        return this.avatarLarge;
    }

    public final UrlStruct getAvatarMedium() {
        return this.avatarMedium;
    }

    public final UrlStruct getAvatarThumb() {
        return this.avatarThumb;
    }

    public final Long getBotId() {
        return this.botId;
    }

    public final String getDiscussionTopic() {
        return this.discussionTopic;
    }

    public final Long getFormatDigitalHumanId() {
        return this.formatDigitalHumanId;
    }

    public final Long getFormatID() {
        return this.formatID;
    }

    public final String getNickName() {
        return this.nickName;
    }

    public final List<Object> getSkillInfos() {
        return this.skillInfos;
    }

    public final String getStrFormatId() {
        return this.strFormatId;
    }

    public final Long getUserCount() {
        return this.userCount;
    }

    public final void setAvatarAliasName(String str) {
        this.avatarAliasName = str;
    }

    public final void setAvatarLarge(UrlStruct urlStruct) {
        this.avatarLarge = urlStruct;
    }

    public final void setAvatarMedium(UrlStruct urlStruct) {
        this.avatarMedium = urlStruct;
    }

    public final void setAvatarThumb(UrlStruct urlStruct) {
        this.avatarThumb = urlStruct;
    }

    public final void setBotId(Long l) {
        this.botId = l;
    }

    public final void setDiscussionTopic(String str) {
        this.discussionTopic = str;
    }

    public final void setFormatDigitalHumanId(Long l) {
        this.formatDigitalHumanId = l;
    }

    public final void setFormatID(Long l) {
        this.formatID = l;
    }

    public final void setNickName(String str) {
        this.nickName = str;
    }

    public final void setSkillInfos(List<Object> list) {
        this.skillInfos = list;
    }

    public final void setStrFormatId(String str) {
        this.strFormatId = str;
    }

    public final void setUserCount(Long l) {
        this.userCount = l;
    }
}
