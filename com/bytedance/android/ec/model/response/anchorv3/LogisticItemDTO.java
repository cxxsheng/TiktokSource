package com.bytedance.android.ec.model.response.anchorv3;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class LogisticItemDTO implements Serializable {

    @SerializedName("font_color")
    public final String fontColor;

    @SerializedName("font_type")
    public final Integer fontType;

    @SerializedName("item_type")
    public final Integer itemType;

    @SerializedName("pic")
    public final ECUrlModel pic;

    @SerializedName("text")
    public final String text;

    public final LogisticItemDTO copy(Integer num, ECUrlModel eCUrlModel, String str, String str2, Integer num2) {
        return new LogisticItemDTO(num, eCUrlModel, str, str2, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LogisticItemDTO)) {
            return false;
        }
        LogisticItemDTO logisticItemDTO = (LogisticItemDTO) obj;
        return Intrinsics.areEqual(this.itemType, logisticItemDTO.itemType) && Intrinsics.areEqual(this.pic, logisticItemDTO.pic) && Intrinsics.areEqual(this.text, logisticItemDTO.text) && Intrinsics.areEqual(this.fontColor, logisticItemDTO.fontColor) && Intrinsics.areEqual(this.fontType, logisticItemDTO.fontType);
    }

    public int hashCode() {
        Integer num = this.itemType;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        ECUrlModel eCUrlModel = this.pic;
        int iHashCode2 = (iHashCode + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31;
        String str = this.text;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.fontColor;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.fontType;
        return iHashCode4 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LogisticItemDTO(itemType=");
        sb.append(this.itemType);
        sb.append(", pic=");
        sb.append(this.pic);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", fontColor=");
        sb.append(this.fontColor);
        sb.append(", fontType=");
        sb.append(this.fontType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getFontColor() {
        return this.fontColor;
    }

    public final Integer getFontType() {
        return this.fontType;
    }

    public final Integer getItemType() {
        return this.itemType;
    }

    public final ECUrlModel getPic() {
        return this.pic;
    }

    public final String getText() {
        return this.text;
    }

    public LogisticItemDTO() {
        this(null, null, null, null, null);
    }

    public LogisticItemDTO(Integer num, ECUrlModel eCUrlModel, String str, String str2, Integer num2) {
        this.itemType = num;
        this.pic = eCUrlModel;
        this.text = str;
        this.fontColor = str2;
        this.fontType = num2;
    }
}
