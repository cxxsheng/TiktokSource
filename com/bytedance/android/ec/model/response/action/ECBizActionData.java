package com.bytedance.android.ec.model.response.action;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECBizActionData {

    @SerializedName("action_name")
    public final String LIZ;

    @SerializedName("action_param")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECBizActionData)) {
            return false;
        }
        ECBizActionData eCBizActionData = (ECBizActionData) obj;
        return Intrinsics.areEqual(this.LIZ, eCBizActionData.LIZ) && Intrinsics.areEqual(this.LIZIZ, eCBizActionData.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECBizActionData(actionName=");
        sb.append(this.LIZ);
        sb.append(", actionParam=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String getActionName() {
        return this.LIZ;
    }

    public ECBizActionData() {
        this(null, null);
    }

    public ECBizActionData(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
