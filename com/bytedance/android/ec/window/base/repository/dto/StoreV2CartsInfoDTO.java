package com.bytedance.android.ec.window.base.repository.dto;

import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class StoreV2CartsInfoDTO extends CommerceBaseResponse {

    @SerializedName("jump_carts_url")
    public final String jumpCartsUrl;

    @SerializedName("products_num")
    public final Integer productNum;

    public final StoreV2CartsInfoDTO copy(String str, Integer num) {
        return new StoreV2CartsInfoDTO(str, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StoreV2CartsInfoDTO)) {
            return false;
        }
        StoreV2CartsInfoDTO storeV2CartsInfoDTO = (StoreV2CartsInfoDTO) obj;
        return Intrinsics.areEqual(this.jumpCartsUrl, storeV2CartsInfoDTO.jumpCartsUrl) && Intrinsics.areEqual(this.productNum, storeV2CartsInfoDTO.productNum);
    }

    public int hashCode() {
        String str = this.jumpCartsUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.productNum;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StoreV2CartsInfoDTO(jumpCartsUrl=");
        sb.append(this.jumpCartsUrl);
        sb.append(", productNum=");
        sb.append(this.productNum);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getJumpCartsUrl() {
        return this.jumpCartsUrl;
    }

    public final Integer getProductNum() {
        return this.productNum;
    }

    public StoreV2CartsInfoDTO() {
        this(null, null);
    }

    public StoreV2CartsInfoDTO(String str, Integer num) {
        this.jumpCartsUrl = str;
        this.productNum = num;
    }
}
