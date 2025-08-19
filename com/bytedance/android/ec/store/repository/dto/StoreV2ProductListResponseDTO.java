package com.bytedance.android.ec.store.repository.dto;

import X.C0NR2;
import X.C0NR7;
import X.C598450NSm;
import X.C604900NhF;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class StoreV2ProductListResponseDTO extends CommerceBaseResponse {

    @SerializedName("biz_extra")
    public final Map<String, String> bizExtra;

    @SerializedName("bottom_module_params")
    public final String bottomModuleParams;

    @SerializedName("carts_info")
    public final StoreV2CartsInfoDTO cartsInfo;

    @SerializedName("cursor")
    public final long cursor;

    @SerializedName("good_types")
    public final List<C598450NSm> goodTypes;

    @SerializedName("has_more")
    public final boolean hasMore;

    @SerializedName("innerflow_schema")
    public String innerflowSchema;

    @SerializedName("layout")
    public final Integer layout;

    @SerializedName("material_title")
    public final String materialTitle;

    @SerializedName("next_page_params")
    public final String nextPageParams;

    @SerializedName("pick_types")
    public final List<Object> pickTypes;

    @SerializedName("products")
    public final List<C604900NhF> products;

    @SerializedName("bottom_module_type")
    public Integer recommendModuleType;

    @SerializedName("select_buttons")
    public final List<C0NR2> selectButtons;

    @SerializedName("sort_types")
    public final List<C0NR7> sortTypes;

    @SerializedName("product_style_type")
    public final Integer styleType;

    @SerializedName("toast")
    public final String toast;

    public final StoreV2ProductListResponseDTO copy(List<C598450NSm> list, List<C0NR7> list2, List<? extends C604900NhF> list3, long j, boolean z, Integer num, String str, StoreV2CartsInfoDTO storeV2CartsInfoDTO, Integer num2, Integer num3, String str2, String str3, String str4, List<C0NR2> list4, String str5, List<Object> list5, Map<String, String> map) {
        return new StoreV2ProductListResponseDTO(list, list2, list3, j, z, num, str, storeV2CartsInfoDTO, num2, num3, str2, str3, str4, list4, str5, list5, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StoreV2ProductListResponseDTO)) {
            return false;
        }
        StoreV2ProductListResponseDTO storeV2ProductListResponseDTO = (StoreV2ProductListResponseDTO) obj;
        return Intrinsics.areEqual(this.goodTypes, storeV2ProductListResponseDTO.goodTypes) && Intrinsics.areEqual(this.sortTypes, storeV2ProductListResponseDTO.sortTypes) && Intrinsics.areEqual(this.products, storeV2ProductListResponseDTO.products) && this.cursor == storeV2ProductListResponseDTO.cursor && this.hasMore == storeV2ProductListResponseDTO.hasMore && Intrinsics.areEqual(this.styleType, storeV2ProductListResponseDTO.styleType) && Intrinsics.areEqual(this.materialTitle, storeV2ProductListResponseDTO.materialTitle) && Intrinsics.areEqual(this.cartsInfo, storeV2ProductListResponseDTO.cartsInfo) && Intrinsics.areEqual(this.layout, storeV2ProductListResponseDTO.layout) && Intrinsics.areEqual(this.recommendModuleType, storeV2ProductListResponseDTO.recommendModuleType) && Intrinsics.areEqual(this.bottomModuleParams, storeV2ProductListResponseDTO.bottomModuleParams) && Intrinsics.areEqual(this.nextPageParams, storeV2ProductListResponseDTO.nextPageParams) && Intrinsics.areEqual(this.innerflowSchema, storeV2ProductListResponseDTO.innerflowSchema) && Intrinsics.areEqual(this.selectButtons, storeV2ProductListResponseDTO.selectButtons) && Intrinsics.areEqual(this.toast, storeV2ProductListResponseDTO.toast) && Intrinsics.areEqual(this.pickTypes, storeV2ProductListResponseDTO.pickTypes) && Intrinsics.areEqual(this.bizExtra, storeV2ProductListResponseDTO.bizExtra);
    }

    public int hashCode() {
        List<C598450NSm> list = this.goodTypes;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<C0NR7> list2 = this.sortTypes;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<C604900NhF> list3 = this.products;
        int iHashCode3 = list3 == null ? 0 : list3.hashCode();
        long j = this.cursor;
        int i = (((((iHashCode2 + iHashCode3) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + (this.hasMore ? 1231 : 1237)) * 31;
        Integer num = this.styleType;
        int iHashCode4 = (i + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.materialTitle;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        StoreV2CartsInfoDTO storeV2CartsInfoDTO = this.cartsInfo;
        int iHashCode6 = (iHashCode5 + (storeV2CartsInfoDTO == null ? 0 : storeV2CartsInfoDTO.hashCode())) * 31;
        Integer num2 = this.layout;
        int iHashCode7 = (iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.recommendModuleType;
        int iHashCode8 = (iHashCode7 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str2 = this.bottomModuleParams;
        int iHashCode9 = (iHashCode8 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.nextPageParams;
        int iHashCode10 = (iHashCode9 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.innerflowSchema;
        int iHashCode11 = (iHashCode10 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<C0NR2> list4 = this.selectButtons;
        int iHashCode12 = (iHashCode11 + (list4 == null ? 0 : list4.hashCode())) * 31;
        String str5 = this.toast;
        int iHashCode13 = (iHashCode12 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<Object> list5 = this.pickTypes;
        int iHashCode14 = (iHashCode13 + (list5 == null ? 0 : list5.hashCode())) * 31;
        Map<String, String> map = this.bizExtra;
        return iHashCode14 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "StoreV2ProductListResponseDTO(goodTypes=" + this.goodTypes + ", sortTypes=" + this.sortTypes + ", products=" + this.products + ", cursor=" + this.cursor + ", hasMore=" + this.hasMore + ", styleType=" + this.styleType + ", materialTitle=" + this.materialTitle + ", cartsInfo=" + this.cartsInfo + ", layout=" + this.layout + ", recommendModuleType=" + this.recommendModuleType + ", bottomModuleParams=" + this.bottomModuleParams + ", nextPageParams=" + this.nextPageParams + ", innerflowSchema=" + this.innerflowSchema + ", selectButtons=" + this.selectButtons + ", toast=" + this.toast + ", pickTypes=" + this.pickTypes + ", bizExtra=" + this.bizExtra + ')';
    }

    public final Map<String, String> getBizExtra() {
        return this.bizExtra;
    }

    public final String getBottomModuleParams() {
        return this.bottomModuleParams;
    }

    public final StoreV2CartsInfoDTO getCartsInfo() {
        return this.cartsInfo;
    }

    public final long getCursor() {
        return this.cursor;
    }

    public final List<C598450NSm> getGoodTypes() {
        return this.goodTypes;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final String getInnerflowSchema() {
        return this.innerflowSchema;
    }

    public final Integer getLayout() {
        return this.layout;
    }

    public final String getMaterialTitle() {
        return this.materialTitle;
    }

    public final String getNextPageParams() {
        return this.nextPageParams;
    }

    public final List<Object> getPickTypes() {
        return this.pickTypes;
    }

    public final List<C604900NhF> getProducts() {
        return this.products;
    }

    public final Integer getRecommendModuleType() {
        return this.recommendModuleType;
    }

    public final List<C0NR2> getSelectButtons() {
        return this.selectButtons;
    }

    public final List<C0NR7> getSortTypes() {
        return this.sortTypes;
    }

    public final Integer getStyleType() {
        return this.styleType;
    }

    public final String getToast() {
        return this.toast;
    }

    public StoreV2ProductListResponseDTO() {
        this(null, null, null, 0L, false, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void setInnerflowSchema(String str) {
        this.innerflowSchema = str;
    }

    public final void setRecommendModuleType(Integer num) {
        this.recommendModuleType = num;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StoreV2ProductListResponseDTO(List<C598450NSm> list, List<C0NR7> list2, List<? extends C604900NhF> list3, long j, boolean z, Integer num, String str, StoreV2CartsInfoDTO storeV2CartsInfoDTO, Integer num2, Integer num3, String str2, String str3, String str4, List<C0NR2> list4, String str5, List<Object> list5, Map<String, String> map) {
        this.goodTypes = list;
        this.sortTypes = list2;
        this.products = list3;
        this.cursor = j;
        this.hasMore = z;
        this.styleType = num;
        this.materialTitle = str;
        this.cartsInfo = storeV2CartsInfoDTO;
        this.layout = num2;
        this.recommendModuleType = num3;
        this.bottomModuleParams = str2;
        this.nextPageParams = str3;
        this.innerflowSchema = str4;
        this.selectButtons = list4;
        this.toast = str5;
        this.pickTypes = list5;
        this.bizExtra = map;
    }
}
