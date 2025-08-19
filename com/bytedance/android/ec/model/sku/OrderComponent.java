package com.bytedance.android.ec.model.sku;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class OrderComponent implements Serializable {

    @SerializedName("order_url")
    public final String orderUrl;

    public final OrderComponent copy(String str) {
        return new OrderComponent(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof OrderComponent) && Intrinsics.areEqual(this.orderUrl, ((OrderComponent) obj).orderUrl);
    }

    public int hashCode() {
        String str = this.orderUrl;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OrderComponent(orderUrl=");
        sb.append(this.orderUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getOrderUrl() {
        return this.orderUrl;
    }

    public OrderComponent() {
        this(null);
    }

    public OrderComponent(String str) {
        this.orderUrl = str;
    }
}
