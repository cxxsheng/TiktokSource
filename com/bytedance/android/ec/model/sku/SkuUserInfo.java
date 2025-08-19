package com.bytedance.android.ec.model.sku;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class SkuUserInfo implements Serializable {

    @SerializedName("user_addr_id")
    public final String userAddrId;

    public final SkuUserInfo copy(String str) {
        return new SkuUserInfo(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SkuUserInfo) && Intrinsics.areEqual(this.userAddrId, ((SkuUserInfo) obj).userAddrId);
    }

    public int hashCode() {
        String str = this.userAddrId;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkuUserInfo(userAddrId=");
        sb.append(this.userAddrId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getUserAddrId() {
        return this.userAddrId;
    }

    public SkuUserInfo() {
        this(null);
    }

    public SkuUserInfo(String str) {
        this.userAddrId = str;
    }
}
