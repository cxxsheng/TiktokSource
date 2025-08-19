package com.bytedance.android.ec.common.impl.sku.repository.dto;

import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuAppointmentResponse extends CommerceBaseResponse {

    @SerializedName("appoint_toast")
    public String appointToast = "";

    public final String getAppointToast() {
        return this.appointToast;
    }

    public final void setAppointToast(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.appointToast = str;
    }
}
