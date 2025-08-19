package com.bytedance.android.ec.store.repository.vo;

import X.C0NR5;
import X.C0NS0;
import X.C598020NQv;
import X.C598270NRu;
import X.C598460NSn;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListDTO;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public class StoreV2ProductListResponseVO implements Serializable {
    public static final C598270NRu Companion = new C598270NRu();
    public Map<String, String> bizExtra;
    public String bottomModuleParams;
    public C0NS0 cartsInfo;
    public long cursor;
    public C598020NQv discountFilterButtons;
    public Integer forceProductLayout;
    public List<C598460NSn> goodTypes;
    public boolean hasMore;
    public ECHybridListDTO hybridList;
    public ECHybridListVO hybridListVO;
    public String hybridParams;
    public String innerflowSchema;
    public Integer layoutType;
    public String materialTitle;
    public String nextPageParams;
    public String paginationParams;
    public List<Object> pickTypes;
    public int recommendModuleType;
    public List<C0NR5> sortTypes;
    public Integer styleType;
    public List<? extends StoreV2ProductItemVO> products = CollectionsKt__CollectionsKt.emptyList();
    public List<? extends StoreV2ProductItemVO> recommendProducts = CollectionsKt__CollectionsKt.emptyList();
    public String toast = "";

    public final Map<String, String> getBizExtra() {
        return this.bizExtra;
    }

    public final String getBottomModuleParams() {
        return this.bottomModuleParams;
    }

    public final C0NS0 getCartsInfo() {
        return this.cartsInfo;
    }

    public final long getCursor() {
        return this.cursor;
    }

    public final C598020NQv getDiscountFilterButtons() {
        return this.discountFilterButtons;
    }

    public final Integer getForceProductLayout() {
        return this.forceProductLayout;
    }

    public final List<C598460NSn> getGoodTypes() {
        return this.goodTypes;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final ECHybridListDTO getHybridList() {
        return this.hybridList;
    }

    public final ECHybridListVO getHybridListVO() {
        return this.hybridListVO;
    }

    public final String getHybridParams() {
        return this.hybridParams;
    }

    public final String getInnerflowSchema() {
        return this.innerflowSchema;
    }

    public final Integer getLayoutType() {
        return this.layoutType;
    }

    public final String getMaterialTitle() {
        return this.materialTitle;
    }

    public final String getNextPageParams() {
        return this.nextPageParams;
    }

    public final String getPaginationParams() {
        return this.paginationParams;
    }

    public final List<Object> getPickTypes() {
        return this.pickTypes;
    }

    public final List<StoreV2ProductItemVO> getProducts() {
        return this.products;
    }

    public final int getRecommendModuleType() {
        return this.recommendModuleType;
    }

    public final List<StoreV2ProductItemVO> getRecommendProducts() {
        return this.recommendProducts;
    }

    public final List<C0NR5> getSortTypes() {
        return this.sortTypes;
    }

    public final Integer getStyleType() {
        return this.styleType;
    }

    public final String getToast() {
        return this.toast;
    }

    public final void setBizExtra(Map<String, String> map) {
        this.bizExtra = map;
    }

    public final void setBottomModuleParams(String str) {
        this.bottomModuleParams = str;
    }

    public final void setCartsInfo(C0NS0 c0ns0) {
        this.cartsInfo = c0ns0;
    }

    public final void setCursor(long j) {
        this.cursor = j;
    }

    public final void setDiscountFilterButtons(C598020NQv c598020NQv) {
        this.discountFilterButtons = c598020NQv;
    }

    public final void setForceProductLayout(Integer num) {
        this.forceProductLayout = num;
    }

    public final void setGoodTypes(List<C598460NSn> list) {
        this.goodTypes = list;
    }

    public final void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public final void setHybridList(ECHybridListDTO eCHybridListDTO) {
        this.hybridList = eCHybridListDTO;
    }

    public final void setHybridListVO(ECHybridListVO eCHybridListVO) {
        this.hybridListVO = eCHybridListVO;
    }

    public final void setHybridParams(String str) {
        this.hybridParams = str;
    }

    public final void setInnerflowSchema(String str) {
        this.innerflowSchema = str;
    }

    public final void setLayoutType(Integer num) {
        this.layoutType = num;
    }

    public final void setMaterialTitle(String str) {
        this.materialTitle = str;
    }

    public final void setNextPageParams(String str) {
        this.nextPageParams = str;
    }

    public final void setPaginationParams(String str) {
        this.paginationParams = str;
    }

    public final void setPickTypes(List<Object> list) {
        this.pickTypes = list;
    }

    public final void setRecommendModuleType(int i) {
        this.recommendModuleType = i;
    }

    public final void setSortTypes(List<C0NR5> list) {
        this.sortTypes = list;
    }

    public final void setStyleType(Integer num) {
        this.styleType = num;
    }

    public final void setProducts(List<? extends StoreV2ProductItemVO> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.products = list;
    }

    public final void setRecommendProducts(List<? extends StoreV2ProductItemVO> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.recommendProducts = list;
    }

    public final void setToast(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.toast = str;
    }
}
