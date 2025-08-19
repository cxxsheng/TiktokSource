package com.bytedance.android.ec.model.response.anchorv3;

import X.C0CS5;
import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class PromotionDiscountLabel implements Serializable {
    public static final C0CS5 Companion = new Object() { // from class: X.0CS5
    };

    @SerializedName("header_bg_color")
    public final String headerBgColor;

    @SerializedName("id")
    public final String id;

    @SerializedName("image")
    public final ECUrlModel imageIcon;

    @SerializedName("is_show")
    public final int isShow;

    @SerializedName("kol_user_tag")
    public final long kolUserTag;

    @SerializedName("label_id")
    public final String labelId;

    @SerializedName("line_type")
    public final Integer lineType;

    @SerializedName("sub_type")
    public final String subType;

    @SerializedName("tag")
    public String tag;

    @SerializedName("tag_header")
    public final String tagHeader;

    @SerializedName("tag_icon")
    public final String tagIcon;

    @SerializedName("type")
    public final int type;

    @SerializedName("ui_type")
    public final int uiType;

    public final PromotionDiscountLabel copy(String str, String str2, int i, String str3, long j, int i2, String str4, int i3, String str5, String str6, String str7, ECUrlModel eCUrlModel, Integer num) {
        return new PromotionDiscountLabel(str, str2, i, str3, j, i2, str4, i3, str5, str6, str7, eCUrlModel, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PromotionDiscountLabel)) {
            return false;
        }
        PromotionDiscountLabel promotionDiscountLabel = (PromotionDiscountLabel) obj;
        return Intrinsics.areEqual(this.tag, promotionDiscountLabel.tag) && Intrinsics.areEqual(this.tagHeader, promotionDiscountLabel.tagHeader) && this.type == promotionDiscountLabel.type && Intrinsics.areEqual(this.id, promotionDiscountLabel.id) && this.kolUserTag == promotionDiscountLabel.kolUserTag && this.isShow == promotionDiscountLabel.isShow && Intrinsics.areEqual(this.tagIcon, promotionDiscountLabel.tagIcon) && this.uiType == promotionDiscountLabel.uiType && Intrinsics.areEqual(this.headerBgColor, promotionDiscountLabel.headerBgColor) && Intrinsics.areEqual(this.subType, promotionDiscountLabel.subType) && Intrinsics.areEqual(this.labelId, promotionDiscountLabel.labelId) && Intrinsics.areEqual(this.imageIcon, promotionDiscountLabel.imageIcon) && Intrinsics.areEqual(this.lineType, promotionDiscountLabel.lineType);
    }

    public int hashCode() {
        String str = this.tag;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.tagHeader;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.type) * 31;
        String str3 = this.id;
        int iHashCode3 = str3 == null ? 0 : str3.hashCode();
        long j = this.kolUserTag;
        int i = (((((iHashCode2 + iHashCode3) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.isShow) * 31;
        String str4 = this.tagIcon;
        int iHashCode4 = (((i + (str4 == null ? 0 : str4.hashCode())) * 31) + this.uiType) * 31;
        String str5 = this.headerBgColor;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.subType;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.labelId;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        ECUrlModel eCUrlModel = this.imageIcon;
        int iHashCode8 = (iHashCode7 + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31;
        Integer num = this.lineType;
        return iHashCode8 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "PromotionDiscountLabel(tag=" + this.tag + ", tagHeader=" + this.tagHeader + ", type=" + this.type + ", id=" + this.id + ", kolUserTag=" + this.kolUserTag + ", isShow=" + this.isShow + ", tagIcon=" + this.tagIcon + ", uiType=" + this.uiType + ", headerBgColor=" + this.headerBgColor + ", subType=" + this.subType + ", labelId=" + this.labelId + ", imageIcon=" + this.imageIcon + ", lineType=" + this.lineType + ')';
    }

    public final String getHeaderBgColor() {
        return this.headerBgColor;
    }

    public final String getId() {
        return this.id;
    }

    public final ECUrlModel getImageIcon() {
        return this.imageIcon;
    }

    public final long getKolUserTag() {
        return this.kolUserTag;
    }

    public final String getLabelId() {
        return this.labelId;
    }

    public final Integer getLineType() {
        return this.lineType;
    }

    public final String getSubType() {
        return this.subType;
    }

    public final String getTag() {
        return this.tag;
    }

    public final String getTagHeader() {
        return this.tagHeader;
    }

    public final String getTagIcon() {
        return this.tagIcon;
    }

    public final int getType() {
        return this.type;
    }

    public final int getUiType() {
        return this.uiType;
    }

    public final int isShow() {
        return this.isShow;
    }

    public PromotionDiscountLabel() {
        this("", "", 1, "", 0L, 0, null, 0, null, null, null, null, null);
    }

    public final void setTag(String str) {
        this.tag = str;
    }

    public PromotionDiscountLabel(String str, String str2, int i, String str3, long j, int i2, String str4, int i3, String str5, String str6, String str7, ECUrlModel eCUrlModel, Integer num) {
        this.tag = str;
        this.tagHeader = str2;
        this.type = i;
        this.id = str3;
        this.kolUserTag = j;
        this.isShow = i2;
        this.tagIcon = str4;
        this.uiType = i3;
        this.headerBgColor = str5;
        this.subType = str6;
        this.labelId = str7;
        this.imageIcon = eCUrlModel;
        this.lineType = num;
    }
}
