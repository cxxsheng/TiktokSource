package com.bytedance.android.ec.common.impl.sku.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ClothesSizeAssistantStruct implements Serializable {

    @SerializedName("ab_test")
    public final Integer abTest;

    @SerializedName("has_size_component")
    public final Boolean hasSizeComponent;

    @SerializedName("is_fill_user_clothes_size")
    public final Boolean isFillUserClothesSize;

    @SerializedName("is_support_clothes_size_recommend")
    public final Boolean isSupportClothesSizeRecommend;

    @SerializedName("link_schema")
    public final String linkSchema;

    @SerializedName("recommend_clothes_size")
    public final String recommendClothesSize;

    @SerializedName("recommend_text")
    public final String recommendText;

    @SerializedName("size_component")
    public final SpecChartStruct sizeComponent;

    @SerializedName("spec_location")
    public final Integer specLocation;

    public final ClothesSizeAssistantStruct copy(Integer num, SpecChartStruct specChartStruct, Boolean bool, Boolean bool2, Boolean bool3, String str, String str2, Integer num2, String str3) {
        return new ClothesSizeAssistantStruct(num, specChartStruct, bool, bool2, bool3, str, str2, num2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClothesSizeAssistantStruct)) {
            return false;
        }
        ClothesSizeAssistantStruct clothesSizeAssistantStruct = (ClothesSizeAssistantStruct) obj;
        return Intrinsics.areEqual(this.specLocation, clothesSizeAssistantStruct.specLocation) && Intrinsics.areEqual(this.sizeComponent, clothesSizeAssistantStruct.sizeComponent) && Intrinsics.areEqual(this.hasSizeComponent, clothesSizeAssistantStruct.hasSizeComponent) && Intrinsics.areEqual(this.isFillUserClothesSize, clothesSizeAssistantStruct.isFillUserClothesSize) && Intrinsics.areEqual(this.isSupportClothesSizeRecommend, clothesSizeAssistantStruct.isSupportClothesSizeRecommend) && Intrinsics.areEqual(this.recommendClothesSize, clothesSizeAssistantStruct.recommendClothesSize) && Intrinsics.areEqual(this.linkSchema, clothesSizeAssistantStruct.linkSchema) && Intrinsics.areEqual(this.abTest, clothesSizeAssistantStruct.abTest) && Intrinsics.areEqual(this.recommendText, clothesSizeAssistantStruct.recommendText);
    }

    public int hashCode() {
        Integer num = this.specLocation;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        SpecChartStruct specChartStruct = this.sizeComponent;
        int iHashCode2 = (iHashCode + (specChartStruct == null ? 0 : specChartStruct.hashCode())) * 31;
        Boolean bool = this.hasSizeComponent;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isFillUserClothesSize;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.isSupportClothesSizeRecommend;
        int iHashCode5 = (iHashCode4 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str = this.recommendClothesSize;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.linkSchema;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.abTest;
        int iHashCode8 = (iHashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.recommendText;
        return iHashCode8 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ClothesSizeAssistantStruct(specLocation=");
        sb.append(this.specLocation);
        sb.append(", sizeComponent=");
        sb.append(this.sizeComponent);
        sb.append(", hasSizeComponent=");
        sb.append(this.hasSizeComponent);
        sb.append(", isFillUserClothesSize=");
        sb.append(this.isFillUserClothesSize);
        sb.append(", isSupportClothesSizeRecommend=");
        sb.append(this.isSupportClothesSizeRecommend);
        sb.append(", recommendClothesSize=");
        sb.append(this.recommendClothesSize);
        sb.append(", linkSchema=");
        sb.append(this.linkSchema);
        sb.append(", abTest=");
        sb.append(this.abTest);
        sb.append(", recommendText=");
        sb.append(this.recommendText);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getAbTest() {
        return this.abTest;
    }

    public final Boolean getHasSizeComponent() {
        return this.hasSizeComponent;
    }

    public final String getLinkSchema() {
        return this.linkSchema;
    }

    public final String getRecommendClothesSize() {
        return this.recommendClothesSize;
    }

    public final String getRecommendText() {
        return this.recommendText;
    }

    public final SpecChartStruct getSizeComponent() {
        return this.sizeComponent;
    }

    public final Integer getSpecLocation() {
        return this.specLocation;
    }

    public final Boolean isFillUserClothesSize() {
        return this.isFillUserClothesSize;
    }

    public final Boolean isSupportClothesSizeRecommend() {
        return this.isSupportClothesSizeRecommend;
    }

    public ClothesSizeAssistantStruct() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public ClothesSizeAssistantStruct(Integer num, SpecChartStruct specChartStruct, Boolean bool, Boolean bool2, Boolean bool3, String str, String str2, Integer num2, String str3) {
        this.specLocation = num;
        this.sizeComponent = specChartStruct;
        this.hasSizeComponent = bool;
        this.isFillUserClothesSize = bool2;
        this.isSupportClothesSizeRecommend = bool3;
        this.recommendClothesSize = str;
        this.linkSchema = str2;
        this.abTest = num2;
        this.recommendText = str3;
    }
}
