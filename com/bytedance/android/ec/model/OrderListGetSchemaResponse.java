package com.bytedance.android.ec.model;

import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class OrderListGetSchemaResponse extends CommerceBaseResponse {

    @SerializedName("data")
    public final Map<String, String> data;

    public final OrderListGetSchemaResponse copy(Map<String, String> map) {
        return new OrderListGetSchemaResponse(map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof OrderListGetSchemaResponse) && Intrinsics.areEqual(this.data, ((OrderListGetSchemaResponse) obj).data);
    }

    public int hashCode() {
        Map<String, String> map = this.data;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OrderListGetSchemaResponse(data=");
        sb.append(this.data);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, String> getData() {
        return this.data;
    }

    public OrderListGetSchemaResponse() {
        this(null);
    }

    public OrderListGetSchemaResponse(Map<String, String> map) {
        this.data = map;
    }
}
