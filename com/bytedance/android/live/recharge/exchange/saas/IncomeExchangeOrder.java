package com.bytedance.android.live.recharge.exchange.saas;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes2.dex */
public final class IncomeExchangeOrder {

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("order_id")
    public String orderId;

    public final String getExtra() {
        return this.extra;
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final void setExtra(String str) {
        this.extra = str;
    }

    public final void setOrderId(String str) {
        this.orderId = str;
    }
}
