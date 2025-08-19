package com.bytedance.android.ec.model.sku;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class TradeModeSelection implements Serializable {

    @SerializedName("benefit_type")
    public final Integer benefitType;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    @SerializedName("corner_text")
    public final String cornerText;

    @SerializedName("trade_button")
    public final List<SkuBottomButtons> skuBottomButtons;

    @SerializedName("sub_content")
    public final String subContent;

    @SerializedName("type")
    public final Integer type;

    public final TradeModeSelection copy(Integer num, String str, String str2, String str3, Integer num2, List<SkuBottomButtons> list) {
        return new TradeModeSelection(num, str, str2, str3, num2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TradeModeSelection)) {
            return false;
        }
        TradeModeSelection tradeModeSelection = (TradeModeSelection) obj;
        return Intrinsics.areEqual(this.type, tradeModeSelection.type) && Intrinsics.areEqual(this.content, tradeModeSelection.content) && Intrinsics.areEqual(this.subContent, tradeModeSelection.subContent) && Intrinsics.areEqual(this.cornerText, tradeModeSelection.cornerText) && Intrinsics.areEqual(this.benefitType, tradeModeSelection.benefitType) && Intrinsics.areEqual(this.skuBottomButtons, tradeModeSelection.skuBottomButtons);
    }

    public int hashCode() {
        Integer num = this.type;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.content;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.subContent;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.cornerText;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num2 = this.benefitType;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        List<SkuBottomButtons> list = this.skuBottomButtons;
        return iHashCode5 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TradeModeSelection(type=");
        sb.append(this.type);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(", subContent=");
        sb.append(this.subContent);
        sb.append(", cornerText=");
        sb.append(this.cornerText);
        sb.append(", benefitType=");
        sb.append(this.benefitType);
        sb.append(", skuBottomButtons=");
        sb.append(this.skuBottomButtons);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getBenefitType() {
        return this.benefitType;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getCornerText() {
        return this.cornerText;
    }

    public final List<SkuBottomButtons> getSkuBottomButtons() {
        return this.skuBottomButtons;
    }

    public final String getSubContent() {
        return this.subContent;
    }

    public final Integer getType() {
        return this.type;
    }

    public TradeModeSelection() {
        this(null, null, null, null, null, null);
    }

    public TradeModeSelection(Integer num, String str, String str2, String str3, Integer num2, List<SkuBottomButtons> list) {
        this.type = num;
        this.content = str;
        this.subContent = str2;
        this.cornerText = str3;
        this.benefitType = num2;
        this.skuBottomButtons = list;
    }
}
