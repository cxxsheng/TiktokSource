package com.bytedance.android.ec.model.response.anchorv3.matchpurchase;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class AllCombinationStruct implements Serializable {

    @SerializedName("arrow_icon")
    public final ECUrlModel arrowIcon;

    @SerializedName("text")
    public final String text;

    @SerializedName("url")
    public final String url;

    public final AllCombinationStruct copy(ECUrlModel eCUrlModel, String str, String str2) {
        return new AllCombinationStruct(eCUrlModel, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AllCombinationStruct)) {
            return false;
        }
        AllCombinationStruct allCombinationStruct = (AllCombinationStruct) obj;
        return Intrinsics.areEqual(this.arrowIcon, allCombinationStruct.arrowIcon) && Intrinsics.areEqual(this.text, allCombinationStruct.text) && Intrinsics.areEqual(this.url, allCombinationStruct.url);
    }

    public int hashCode() {
        ECUrlModel eCUrlModel = this.arrowIcon;
        int iHashCode = (eCUrlModel == null ? 0 : eCUrlModel.hashCode()) * 31;
        String str = this.text;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.url;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AllCombinationStruct(arrowIcon=");
        sb.append(this.arrowIcon);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", url=");
        sb.append(this.url);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ECUrlModel getArrowIcon() {
        return this.arrowIcon;
    }

    public final String getText() {
        return this.text;
    }

    public final String getUrl() {
        return this.url;
    }

    public AllCombinationStruct() {
        this(null, null, null);
    }

    public AllCombinationStruct(ECUrlModel eCUrlModel, String str, String str2) {
        this.arrowIcon = eCUrlModel;
        this.text = str;
        this.url = str2;
    }
}
