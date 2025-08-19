package com.bytedance.android.ec.window.base.repository.dto;

import X.C0NRB;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.ec.window.base.common.param.WindowLogPbDTO;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes7.dex */
public final class WindowV3SearchResponseExpDTO extends CommerceBaseResponse {

    @SerializedName("count")
    public final Integer count;

    @SerializedName("cursor")
    public final Integer cursor;

    @SerializedName("has_more")
    public final Boolean hasMore;

    @SerializedName("log_pb")
    public final WindowLogPbDTO logPb;

    @SerializedName("products")
    public final List<WindowV2ProductItemDTO> products;

    @SerializedName("recommend_products")
    public final List<WindowV2ProductItemDTO> recommendProducts;

    @SerializedName("rows")
    public final List<Object> rows;

    @SerializedName("search_hint")
    public final String searchHint;

    @SerializedName("sort_types")
    public final List<C0NRB> sortTypes;

    public final Integer getCount() {
        return this.count;
    }

    public final Integer getCursor() {
        return this.cursor;
    }

    public final Boolean getHasMore() {
        return this.hasMore;
    }

    public final WindowLogPbDTO getLogPb() {
        return this.logPb;
    }

    public final List<WindowV2ProductItemDTO> getProducts() {
        return this.products;
    }

    public final List<WindowV2ProductItemDTO> getRecommendProducts() {
        return this.recommendProducts;
    }

    public final List<Object> getRows() {
        return this.rows;
    }

    public final String getSearchHint() {
        return this.searchHint;
    }

    public final List<C0NRB> getSortTypes() {
        return this.sortTypes;
    }
}
