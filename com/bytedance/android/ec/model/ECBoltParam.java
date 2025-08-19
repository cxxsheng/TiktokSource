package com.bytedance.android.ec.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ECBoltParam implements Serializable {

    @SerializedName("activity_id")
    public final String activityId;

    @SerializedName("new_source_id")
    public final String newSourceId;

    public final ECBoltParam copy(String str, String str2) {
        return new ECBoltParam(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECBoltParam)) {
            return false;
        }
        ECBoltParam eCBoltParam = (ECBoltParam) obj;
        return Intrinsics.areEqual(this.activityId, eCBoltParam.activityId) && Intrinsics.areEqual(this.newSourceId, eCBoltParam.newSourceId);
    }

    public int hashCode() {
        String str = this.activityId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.newSourceId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECBoltParam(activityId=");
        sb.append(this.activityId);
        sb.append(", newSourceId=");
        sb.append(this.newSourceId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getActivityId() {
        return this.activityId;
    }

    public final String getNewSourceId() {
        return this.newSourceId;
    }

    public ECBoltParam() {
        this(null, null);
    }

    public ECBoltParam(String str, String str2) {
        this.activityId = str;
        this.newSourceId = str2;
    }
}
