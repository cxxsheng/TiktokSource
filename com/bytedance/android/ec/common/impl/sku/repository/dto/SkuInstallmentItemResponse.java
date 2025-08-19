package com.bytedance.android.ec.common.impl.sku.repository.dto;

import com.bytedance.android.ec.common.impl.sku.model.SkuInstallmentItemInfo;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes53.dex */
public final class SkuInstallmentItemResponse extends CommerceBaseResponse {

    @SerializedName("installment_info")
    public final SkuInstallmentItemInfo installmentInfo;

    public final SkuInstallmentItemInfo getInstallmentInfo() {
        return this.installmentInfo;
    }
}
