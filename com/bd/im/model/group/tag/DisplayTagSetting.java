package com.bd.im.model.group.tag;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class DisplayTagSetting implements Serializable {

    @SerializedName("choose")
    public String choose;

    @SerializedName("customized_id")
    public String customizedId;

    @SerializedName("customized_type")
    public Integer customizedType;

    @SerializedName("tag_category")
    public String tagCategory;

    @SerializedName("tag_switch")
    public String tagSwitch;

    public final DisplayTagSetting copy(String str, String str2, String str3, String str4, Integer num) {
        return new DisplayTagSetting(str, str2, str3, str4, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DisplayTagSetting)) {
            return false;
        }
        DisplayTagSetting displayTagSetting = (DisplayTagSetting) obj;
        return Intrinsics.areEqual(this.tagSwitch, displayTagSetting.tagSwitch) && Intrinsics.areEqual(this.choose, displayTagSetting.choose) && Intrinsics.areEqual(this.tagCategory, displayTagSetting.tagCategory) && Intrinsics.areEqual(this.customizedId, displayTagSetting.customizedId) && Intrinsics.areEqual(this.customizedType, displayTagSetting.customizedType);
    }

    public int hashCode() {
        String str = this.tagSwitch;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.choose;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.tagCategory;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.customizedId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.customizedType;
        return iHashCode4 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DisplayTagSetting(tagSwitch=");
        sb.append(this.tagSwitch);
        sb.append(", choose=");
        sb.append(this.choose);
        sb.append(", tagCategory=");
        sb.append(this.tagCategory);
        sb.append(", customizedId=");
        sb.append(this.customizedId);
        sb.append(", customizedType=");
        sb.append(this.customizedType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getChoose() {
        return this.choose;
    }

    public final String getCustomizedId() {
        return this.customizedId;
    }

    public final Integer getCustomizedType() {
        return this.customizedType;
    }

    public final String getTagCategory() {
        return this.tagCategory;
    }

    public final String getTagSwitch() {
        return this.tagSwitch;
    }

    public final boolean isTagSwitchOpen() {
        return TextUtils.equals(this.tagSwitch, DisplayTagSwitch.OPEN.getSwitch());
    }

    public DisplayTagSetting() {
        this("", "", "", "", Integer.valueOf(TagCustomizedType.DEFAULT.getType()));
    }

    public final boolean isValid() {
        if (!TextUtils.isEmpty(this.tagSwitch) && !TextUtils.isEmpty(this.choose)) {
            return true;
        }
        return false;
    }

    public final void setChoose(String str) {
        this.choose = str;
    }

    public final void setCustomizedId(String str) {
        this.customizedId = str;
    }

    public final void setCustomizedType(Integer num) {
        this.customizedType = num;
    }

    public final void setTagCategory(String str) {
        this.tagCategory = str;
    }

    public final void setTagSwitch(String str) {
        this.tagSwitch = str;
    }

    public DisplayTagSetting(String str, String str2, String str3, String str4, Integer num) {
        this.tagSwitch = str;
        this.choose = str2;
        this.tagCategory = str3;
        this.customizedId = str4;
        this.customizedType = num;
    }
}
