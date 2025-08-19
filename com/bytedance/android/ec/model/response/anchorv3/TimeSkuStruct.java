package com.bytedance.android.ec.model.response.anchorv3;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class TimeSkuStruct implements Serializable {

    @SerializedName("only_time_sku")
    public final Boolean onlyTimeSku;

    @SerializedName("time_sku_num")
    public final Integer timeSkuNum;

    public final TimeSkuStruct copy(Integer num, Boolean bool) {
        return new TimeSkuStruct(num, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TimeSkuStruct)) {
            return false;
        }
        TimeSkuStruct timeSkuStruct = (TimeSkuStruct) obj;
        return Intrinsics.areEqual(this.timeSkuNum, timeSkuStruct.timeSkuNum) && Intrinsics.areEqual(this.onlyTimeSku, timeSkuStruct.onlyTimeSku);
    }

    public int hashCode() {
        Integer num = this.timeSkuNum;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Boolean bool = this.onlyTimeSku;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TimeSkuStruct(timeSkuNum=");
        sb.append(this.timeSkuNum);
        sb.append(", onlyTimeSku=");
        sb.append(this.onlyTimeSku);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean getOnlyTimeSku() {
        return this.onlyTimeSku;
    }

    public final Integer getTimeSkuNum() {
        return this.timeSkuNum;
    }

    public TimeSkuStruct() {
        this(null, null);
    }

    public TimeSkuStruct(Integer num, Boolean bool) {
        this.timeSkuNum = num;
        this.onlyTimeSku = bool;
    }
}
