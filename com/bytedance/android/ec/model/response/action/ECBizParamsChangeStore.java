package com.bytedance.android.ec.model.response.action;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ECBizParamsChangeStore {

    @SerializedName("store_id")
    public final String LIZ;

    @SerializedName("promotion_id")
    public final String LIZIZ;

    @SerializedName("related_info")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECBizParamsChangeStore)) {
            return false;
        }
        ECBizParamsChangeStore eCBizParamsChangeStore = (ECBizParamsChangeStore) obj;
        return Intrinsics.areEqual(this.LIZ, eCBizParamsChangeStore.LIZ) && Intrinsics.areEqual(this.LIZIZ, eCBizParamsChangeStore.LIZIZ) && Intrinsics.areEqual(this.LIZJ, eCBizParamsChangeStore.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECBizParamsChangeStore(storeId=");
        sb.append(this.LIZ);
        sb.append(", promotionId=");
        sb.append(this.LIZIZ);
        sb.append(", relatedInfo=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getRelatedInfo() {
        return this.LIZJ;
    }

    public final String getStoreId() {
        return this.LIZ;
    }

    public ECBizParamsChangeStore() {
        this(null, null, null);
    }

    public ECBizParamsChangeStore(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
