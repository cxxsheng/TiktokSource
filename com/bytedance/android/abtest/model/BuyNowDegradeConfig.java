package com.bytedance.android.abtest.model;

import X.C778020UXd;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class BuyNowDegradeConfig implements Serializable {
    public static final C778020UXd Companion = new Object() { // from class: X.0UXd
    };

    @SerializedName("ecom_vmsdk_order_degrade")
    public final String ecomVMSdkOrderDegrade;

    public final BuyNowDegradeConfig copy(String str) {
        return new BuyNowDegradeConfig(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BuyNowDegradeConfig) && Intrinsics.areEqual(this.ecomVMSdkOrderDegrade, ((BuyNowDegradeConfig) obj).ecomVMSdkOrderDegrade);
    }

    public int hashCode() {
        String str = this.ecomVMSdkOrderDegrade;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BuyNowDegradeConfig(ecomVMSdkOrderDegrade=");
        sb.append(this.ecomVMSdkOrderDegrade);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEcomVMSdkOrderDegrade() {
        return this.ecomVMSdkOrderDegrade;
    }

    public BuyNowDegradeConfig() {
        this("https://lf-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10996/gecko/resource/ecom_vmsdk_order_degrade/order_degrade_deal.js");
    }

    public BuyNowDegradeConfig(String str) {
        this.ecomVMSdkOrderDegrade = str;
    }
}
