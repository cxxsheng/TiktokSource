package com.bd.im.model.group.tag;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class TagItem implements Serializable {

    @SerializedName("auth_status")
    public Integer authStatus;

    @SerializedName("auth_type")
    public Integer authType;

    @SerializedName("background_image")
    public TagImage backgroundImg;

    @SerializedName("banner")
    public TagBanner banner;

    @SerializedName("customized_id")
    public String customizedId;

    @SerializedName("customized_type")
    public Integer customizedType;

    @SerializedName("default_level")
    public UserTagLevel defaultLevel;

    @SerializedName("expire")
    public Long expire;

    @SerializedName("extra_tag")
    public TagDisplayStyle extraTag;

    @SerializedName("level_rule_introduction")
    public List<TagLevelItem> levelRuleIntroduction;

    @SerializedName("levels")
    public List<TagLevelItem> levels;

    @SerializedName("name")
    public String name;

    @SerializedName("prefix")
    public String prefix;

    @SerializedName("tag_category")
    public String tagCategory;

    @SerializedName("tag_key")
    public String tagKey;

    @SerializedName("tips")
    public String tips;

    public final TagItem copy(String str, String str2, Long l, List<TagLevelItem> list, TagBanner tagBanner, TagImage tagImage, TagDisplayStyle tagDisplayStyle, String str3, List<TagLevelItem> list2, UserTagLevel userTagLevel, Integer num, Integer num2, String str4, Integer num3, String str5, String str6) {
        return new TagItem(str, str2, l, list, tagBanner, tagImage, tagDisplayStyle, str3, list2, userTagLevel, num, num2, str4, num3, str5, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TagItem)) {
            return false;
        }
        TagItem tagItem = (TagItem) obj;
        return Intrinsics.areEqual(this.tagKey, tagItem.tagKey) && Intrinsics.areEqual(this.name, tagItem.name) && Intrinsics.areEqual(this.expire, tagItem.expire) && Intrinsics.areEqual(this.levels, tagItem.levels) && Intrinsics.areEqual(this.banner, tagItem.banner) && Intrinsics.areEqual(this.backgroundImg, tagItem.backgroundImg) && Intrinsics.areEqual(this.extraTag, tagItem.extraTag) && Intrinsics.areEqual(this.tips, tagItem.tips) && Intrinsics.areEqual(this.levelRuleIntroduction, tagItem.levelRuleIntroduction) && Intrinsics.areEqual(this.defaultLevel, tagItem.defaultLevel) && Intrinsics.areEqual(this.authType, tagItem.authType) && Intrinsics.areEqual(this.authStatus, tagItem.authStatus) && Intrinsics.areEqual(this.tagCategory, tagItem.tagCategory) && Intrinsics.areEqual(this.customizedType, tagItem.customizedType) && Intrinsics.areEqual(this.customizedId, tagItem.customizedId) && Intrinsics.areEqual(this.prefix, tagItem.prefix);
    }

    public int hashCode() {
        String str = this.tagKey;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.expire;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        List<TagLevelItem> list = this.levels;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        TagBanner tagBanner = this.banner;
        int iHashCode5 = (iHashCode4 + (tagBanner == null ? 0 : tagBanner.hashCode())) * 31;
        TagImage tagImage = this.backgroundImg;
        int iHashCode6 = (iHashCode5 + (tagImage == null ? 0 : tagImage.hashCode())) * 31;
        TagDisplayStyle tagDisplayStyle = this.extraTag;
        int iHashCode7 = (iHashCode6 + (tagDisplayStyle == null ? 0 : tagDisplayStyle.hashCode())) * 31;
        String str3 = this.tips;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<TagLevelItem> list2 = this.levelRuleIntroduction;
        int iHashCode9 = (iHashCode8 + (list2 == null ? 0 : list2.hashCode())) * 31;
        UserTagLevel userTagLevel = this.defaultLevel;
        int iHashCode10 = (iHashCode9 + (userTagLevel == null ? 0 : userTagLevel.hashCode())) * 31;
        Integer num = this.authType;
        int iHashCode11 = (iHashCode10 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.authStatus;
        int iHashCode12 = (iHashCode11 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str4 = this.tagCategory;
        int iHashCode13 = (iHashCode12 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num3 = this.customizedType;
        int iHashCode14 = (iHashCode13 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str5 = this.customizedId;
        int iHashCode15 = (iHashCode14 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.prefix;
        return iHashCode15 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        return "TagItem(tagKey=" + this.tagKey + ", name=" + this.name + ", expire=" + this.expire + ", levels=" + this.levels + ", banner=" + this.banner + ", backgroundImg=" + this.backgroundImg + ", extraTag=" + this.extraTag + ", tips=" + this.tips + ", levelRuleIntroduction=" + this.levelRuleIntroduction + ", defaultLevel=" + this.defaultLevel + ", authType=" + this.authType + ", authStatus=" + this.authStatus + ", tagCategory=" + this.tagCategory + ", customizedType=" + this.customizedType + ", customizedId=" + this.customizedId + ", prefix=" + this.prefix + ')';
    }

    public final Integer getAuthStatus() {
        return this.authStatus;
    }

    public final Integer getAuthType() {
        return this.authType;
    }

    public final TagImage getBackgroundImg() {
        return this.backgroundImg;
    }

    public final TagBanner getBanner() {
        return this.banner;
    }

    public final String getCustomizedId() {
        return this.customizedId;
    }

    public final Integer getCustomizedType() {
        return this.customizedType;
    }

    public final UserTagLevel getDefaultLevel() {
        return this.defaultLevel;
    }

    public final Long getExpire() {
        return this.expire;
    }

    public final TagDisplayStyle getExtraTag() {
        return this.extraTag;
    }

    public final List<TagLevelItem> getLevelRuleIntroduction() {
        return this.levelRuleIntroduction;
    }

    public final List<TagLevelItem> getLevels() {
        return this.levels;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPrefix() {
        return this.prefix;
    }

    public final String getTagCategory() {
        return this.tagCategory;
    }

    public final String getTagKey() {
        return this.tagKey;
    }

    public final String getTips() {
        return this.tips;
    }

    public final String getNameWithPrefix() {
        String str = this.prefix;
        if (str != null && str.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.prefix);
            sb.append(" · ");
            sb.append(this.name);
            return StringBuilderCache.release(sb);
        }
        String str2 = this.name;
        if (str2 != null) {
            return str2;
        }
        return "";
    }

    public final boolean needApplyAuth() {
        Integer num = this.authType;
        int type = TagAuthType.NEED_AUTH.getType();
        if (num != null && num.intValue() == type) {
            Integer num2 = this.authStatus;
            int status = TagAuthStatus.NO_AUTH.getStatus();
            if (num2 != null && num2.intValue() == status) {
                return true;
            }
            return false;
        }
        return false;
    }

    public TagItem() {
        this(null, null, 0L, null, null, null, null, null, null, null, Integer.valueOf(TagAuthType.NO_NEED_AUTH.getType()), Integer.valueOf(TagAuthStatus.NO_AUTH.getStatus()), null, Integer.valueOf(TagCustomizedType.DEFAULT.getType()), null, null);
    }

    public final void setAuthStatus(Integer num) {
        this.authStatus = num;
    }

    public final void setAuthType(Integer num) {
        this.authType = num;
    }

    public final void setBackgroundImg(TagImage tagImage) {
        this.backgroundImg = tagImage;
    }

    public final void setBanner(TagBanner tagBanner) {
        this.banner = tagBanner;
    }

    public final void setCustomizedId(String str) {
        this.customizedId = str;
    }

    public final void setCustomizedType(Integer num) {
        this.customizedType = num;
    }

    public final void setDefaultLevel(UserTagLevel userTagLevel) {
        this.defaultLevel = userTagLevel;
    }

    public final void setExpire(Long l) {
        this.expire = l;
    }

    public final void setExtraTag(TagDisplayStyle tagDisplayStyle) {
        this.extraTag = tagDisplayStyle;
    }

    public final void setLevelRuleIntroduction(List<TagLevelItem> list) {
        this.levelRuleIntroduction = list;
    }

    public final void setLevels(List<TagLevelItem> list) {
        this.levels = list;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setPrefix(String str) {
        this.prefix = str;
    }

    public final void setTagCategory(String str) {
        this.tagCategory = str;
    }

    public final void setTagKey(String str) {
        this.tagKey = str;
    }

    public final void setTips(String str) {
        this.tips = str;
    }

    public TagItem(String str, String str2, Long l, List<TagLevelItem> list, TagBanner tagBanner, TagImage tagImage, TagDisplayStyle tagDisplayStyle, String str3, List<TagLevelItem> list2, UserTagLevel userTagLevel, Integer num, Integer num2, String str4, Integer num3, String str5, String str6) {
        this.tagKey = str;
        this.name = str2;
        this.expire = l;
        this.levels = list;
        this.banner = tagBanner;
        this.backgroundImg = tagImage;
        this.extraTag = tagDisplayStyle;
        this.tips = str3;
        this.levelRuleIntroduction = list2;
        this.defaultLevel = userTagLevel;
        this.authType = num;
        this.authStatus = num2;
        this.tagCategory = str4;
        this.customizedType = num3;
        this.customizedId = str5;
        this.prefix = str6;
    }
}
