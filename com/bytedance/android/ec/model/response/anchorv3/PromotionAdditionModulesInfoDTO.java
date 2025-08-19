package com.bytedance.android.ec.model.response.anchorv3;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PromotionAdditionModulesInfoDTO implements Serializable {

    @SerializedName("hybrid_schema")
    public final String hybridSchema;

    @SerializedName("order_list")
    public final List<String> orderList;

    @SerializedName("lynx_schema")
    public final String schema;

    public final PromotionAdditionModulesInfoDTO copy(String str, String str2, List<String> list) {
        return new PromotionAdditionModulesInfoDTO(str, str2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PromotionAdditionModulesInfoDTO)) {
            return false;
        }
        PromotionAdditionModulesInfoDTO promotionAdditionModulesInfoDTO = (PromotionAdditionModulesInfoDTO) obj;
        return Intrinsics.areEqual(this.schema, promotionAdditionModulesInfoDTO.schema) && Intrinsics.areEqual(this.hybridSchema, promotionAdditionModulesInfoDTO.hybridSchema) && Intrinsics.areEqual(this.orderList, promotionAdditionModulesInfoDTO.orderList);
    }

    public int hashCode() {
        String str = this.schema;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.hybridSchema;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.orderList;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PromotionAdditionModulesInfoDTO(schema=");
        sb.append(this.schema);
        sb.append(", hybridSchema=");
        sb.append(this.hybridSchema);
        sb.append(", orderList=");
        sb.append(this.orderList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getHybridSchema() {
        return this.hybridSchema;
    }

    public final List<String> getOrderList() {
        return this.orderList;
    }

    public final String getSchema() {
        return this.schema;
    }

    public PromotionAdditionModulesInfoDTO() {
        this(null, null, null);
    }

    public PromotionAdditionModulesInfoDTO(String str, String str2, List<String> list) {
        this.schema = str;
        this.hybridSchema = str2;
        this.orderList = list;
    }
}
