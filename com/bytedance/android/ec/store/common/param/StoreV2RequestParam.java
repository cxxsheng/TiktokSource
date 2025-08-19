package com.bytedance.android.ec.store.common.param;

import X.C598510NSs;
import com.bytedance.android.ec.store.search.repository.dto.LogPbDTO;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class StoreV2RequestParam implements Serializable {
    public static final C598510NSs Companion = new Object() { // from class: X.0NSs
    };
    public String authorID;
    public int bottomModuleType;
    public Long cursor;
    public Integer customIdType;
    public String customIds;
    public boolean defaultSelected;
    public String entranceInfo;
    public String entrances;
    public String filterProductIds;
    public String followStatus;
    public Long goodsType;
    public String groupId;
    public boolean isCustom;
    public boolean isFromSug;
    public boolean isHistory;
    public boolean isStore;
    public String keyWord;
    public LogPbDTO logPb;
    public String materialId;
    public String pageParam;
    public String productTabPassThroughApi;
    public String searchId;
    public String searchSource;
    public String selectParams;
    public boolean showCoupon;
    public String shuffleProductIds;
    public Integer sort;
    public String tmpId;
    public String token;
    public String secAuthorId = "";
    public String secShopId = "";
    public Long sortType = 0L;
    public Integer pickType = 0;
    public final int size = 10;
    public boolean hasMore = true;
    public Map<String, Object> passThroughParams = new LinkedHashMap();
    public boolean firstInit = true;
    public boolean hasNextPage = true;
    public String tabVisitHis = "";
    public long lifecycleMonitorId = -1;

    public final String getAuthorID() {
        return this.authorID;
    }

    public final int getBottomModuleType() {
        return this.bottomModuleType;
    }

    public final Long getCursor() {
        return this.cursor;
    }

    public final Integer getCustomIdType() {
        return this.customIdType;
    }

    public final String getCustomIds() {
        return this.customIds;
    }

    public final boolean getDefaultSelected() {
        return this.defaultSelected;
    }

    public final String getEntranceInfo() {
        return this.entranceInfo;
    }

    public final String getEntrances() {
        return this.entrances;
    }

    public final String getFilterProductIds() {
        return this.filterProductIds;
    }

    public final boolean getFirstInit() {
        return this.firstInit;
    }

    public final String getFollowStatus() {
        return this.followStatus;
    }

    public final Long getGoodsType() {
        return this.goodsType;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final boolean getHasNextPage() {
        return this.hasNextPage;
    }

    public final String getKeyWord() {
        return this.keyWord;
    }

    public final long getLifecycleMonitorId() {
        return this.lifecycleMonitorId;
    }

    public final LogPbDTO getLogPb() {
        return this.logPb;
    }

    public final String getMaterialId() {
        return this.materialId;
    }

    public final String getPageParam() {
        return this.pageParam;
    }

    public final Map<String, Object> getPassThroughParams() {
        return this.passThroughParams;
    }

    public final Integer getPickType() {
        return this.pickType;
    }

    public final String getProductTabPassThroughApi() {
        return this.productTabPassThroughApi;
    }

    public final String getSearchId() {
        return this.searchId;
    }

    public final String getSearchSource() {
        return this.searchSource;
    }

    public final String getSecAuthorId() {
        return this.secAuthorId;
    }

    public final String getSecShopId() {
        return this.secShopId;
    }

    public final String getSelectParams() {
        return this.selectParams;
    }

    public final boolean getShowCoupon() {
        return this.showCoupon;
    }

    public final String getShuffleProductIds() {
        return this.shuffleProductIds;
    }

    public final int getSize() {
        return this.size;
    }

    public final Integer getSort() {
        return this.sort;
    }

    public final Long getSortType() {
        return this.sortType;
    }

    public final String getTabVisitHis() {
        return this.tabVisitHis;
    }

    public final String getTmpId() {
        return this.tmpId;
    }

    public final String getToken() {
        return this.token;
    }

    public final boolean isCustom() {
        return this.isCustom;
    }

    public final boolean isFromSug() {
        return this.isFromSug;
    }

    public final boolean isHistory() {
        return this.isHistory;
    }

    public final boolean isStore() {
        return this.isStore;
    }

    public final void setAuthorID(String str) {
        this.authorID = str;
    }

    public final void setBottomModuleType(int i) {
        this.bottomModuleType = i;
    }

    public final void setCursor(Long l) {
        this.cursor = l;
    }

    public final void setCustom(boolean z) {
        this.isCustom = z;
    }

    public final void setCustomIdType(Integer num) {
        this.customIdType = num;
    }

    public final void setCustomIds(String str) {
        this.customIds = str;
    }

    public final void setDefaultSelected(boolean z) {
        this.defaultSelected = z;
    }

    public final void setEntranceInfo(String str) {
        this.entranceInfo = str;
    }

    public final void setEntrances(String str) {
        this.entrances = str;
    }

    public final void setFilterProductIds(String str) {
        this.filterProductIds = str;
    }

    public final void setFirstInit(boolean z) {
        this.firstInit = z;
    }

    public final void setFollowStatus(String str) {
        this.followStatus = str;
    }

    public final void setFromSug(boolean z) {
        this.isFromSug = z;
    }

    public final void setGoodsType(Long l) {
        this.goodsType = l;
    }

    public final void setGroupId(String str) {
        this.groupId = str;
    }

    public final void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public final void setHasNextPage(boolean z) {
        this.hasNextPage = z;
    }

    public final void setHistory(boolean z) {
        this.isHistory = z;
    }

    public final void setKeyWord(String str) {
        this.keyWord = str;
    }

    public final void setLifecycleMonitorId(long j) {
        this.lifecycleMonitorId = j;
    }

    public final void setLogPb(LogPbDTO logPbDTO) {
        this.logPb = logPbDTO;
    }

    public final void setMaterialId(String str) {
        this.materialId = str;
    }

    public final void setPageParam(String str) {
        this.pageParam = str;
    }

    public final void setPickType(Integer num) {
        this.pickType = num;
    }

    public final void setProductTabPassThroughApi(String str) {
        this.productTabPassThroughApi = str;
    }

    public final void setSearchId(String str) {
        this.searchId = str;
    }

    public final void setSearchSource(String str) {
        this.searchSource = str;
    }

    public final void setSelectParams(String str) {
        this.selectParams = str;
    }

    public final void setShowCoupon(boolean z) {
        this.showCoupon = z;
    }

    public final void setShuffleProductIds(String str) {
        this.shuffleProductIds = str;
    }

    public final void setSort(Integer num) {
        this.sort = num;
    }

    public final void setSortType(Long l) {
        this.sortType = l;
    }

    public final void setStore(boolean z) {
        this.isStore = z;
    }

    public final void setTmpId(String str) {
        this.tmpId = str;
    }

    public final void setToken(String str) {
        this.token = str;
    }

    public final void setPassThroughParams(Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.passThroughParams = map;
    }

    public final void setSecAuthorId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.secAuthorId = str;
    }

    public final void setSecShopId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.secShopId = str;
    }

    public final void setTabVisitHis(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tabVisitHis = str;
    }

    public final <T> T getPassThroughParam(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (T) this.passThroughParams.get(key);
    }

    public final void putPassThroughParam(String key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.passThroughParams.put(key, value);
    }
}
