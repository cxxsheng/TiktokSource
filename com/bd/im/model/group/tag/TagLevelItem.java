package com.bd.im.model.group.tag;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class TagLevelItem implements Serializable {

    @SerializedName("expire")
    public Long expire;

    @SerializedName("level_key")
    public String levelKey;

    @SerializedName("name")
    public String name;

    @SerializedName("rule_subtitle")
    public String ruleSubtitle;

    @SerializedName("rule_title")
    public String ruleTitle;

    @SerializedName("style")
    public TagDisplayStyle tagDisplayStyle;

    public final TagLevelItem copy(String str, TagDisplayStyle tagDisplayStyle, String str2, String str3, String str4, Long l) {
        return new TagLevelItem(str, tagDisplayStyle, str2, str3, str4, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TagLevelItem)) {
            return false;
        }
        TagLevelItem tagLevelItem = (TagLevelItem) obj;
        return Intrinsics.areEqual(this.levelKey, tagLevelItem.levelKey) && Intrinsics.areEqual(this.tagDisplayStyle, tagLevelItem.tagDisplayStyle) && Intrinsics.areEqual(this.name, tagLevelItem.name) && Intrinsics.areEqual(this.ruleTitle, tagLevelItem.ruleTitle) && Intrinsics.areEqual(this.ruleSubtitle, tagLevelItem.ruleSubtitle) && Intrinsics.areEqual(this.expire, tagLevelItem.expire);
    }

    public int hashCode() {
        String str = this.levelKey;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        TagDisplayStyle tagDisplayStyle = this.tagDisplayStyle;
        int iHashCode2 = (iHashCode + (tagDisplayStyle == null ? 0 : tagDisplayStyle.hashCode())) * 31;
        String str2 = this.name;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.ruleTitle;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.ruleSubtitle;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Long l = this.expire;
        return iHashCode5 + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TagLevelItem(levelKey=");
        sb.append(this.levelKey);
        sb.append(", tagDisplayStyle=");
        sb.append(this.tagDisplayStyle);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", ruleTitle=");
        sb.append(this.ruleTitle);
        sb.append(", ruleSubtitle=");
        sb.append(this.ruleSubtitle);
        sb.append(", expire=");
        sb.append(this.expire);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getExpire() {
        return this.expire;
    }

    public final String getLevelKey() {
        return this.levelKey;
    }

    public final String getName() {
        return this.name;
    }

    public final String getRuleSubtitle() {
        return this.ruleSubtitle;
    }

    public final String getRuleTitle() {
        return this.ruleTitle;
    }

    public final TagDisplayStyle getTagDisplayStyle() {
        return this.tagDisplayStyle;
    }

    public TagLevelItem() {
        this(null, null, null, null, null, 0L);
    }

    public final void setExpire(Long l) {
        this.expire = l;
    }

    public final void setLevelKey(String str) {
        this.levelKey = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setRuleSubtitle(String str) {
        this.ruleSubtitle = str;
    }

    public final void setRuleTitle(String str) {
        this.ruleTitle = str;
    }

    public final void setTagDisplayStyle(TagDisplayStyle tagDisplayStyle) {
        this.tagDisplayStyle = tagDisplayStyle;
    }

    public TagLevelItem(String str, TagDisplayStyle tagDisplayStyle, String str2, String str3, String str4, Long l) {
        this.levelKey = str;
        this.tagDisplayStyle = tagDisplayStyle;
        this.name = str2;
        this.ruleTitle = str3;
        this.ruleSubtitle = str4;
        this.expire = l;
    }
}
