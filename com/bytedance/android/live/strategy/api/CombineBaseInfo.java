package com.bytedance.android.live.strategy.api;

import X.C923790a2Q;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class CombineBaseInfo implements Serializable {
    public static final C923790a2Q Companion = new Object() { // from class: X.0a2Q
    };
    public static final long serialVersionUID = 1;

    @SerializedName("combine_info_id")
    public String combineInfoId;

    @SerializedName("state")
    public Integer currentStrategyState;

    public final CombineBaseInfo copy(Integer num, String str) {
        return new CombineBaseInfo(num, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CombineBaseInfo)) {
            return false;
        }
        CombineBaseInfo combineBaseInfo = (CombineBaseInfo) obj;
        return Intrinsics.areEqual(this.currentStrategyState, combineBaseInfo.currentStrategyState) && Intrinsics.areEqual(this.combineInfoId, combineBaseInfo.combineInfoId);
    }

    public int hashCode() {
        Integer num = this.currentStrategyState;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.combineInfoId;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CombineBaseInfo(currentStrategyState=");
        sb.append(this.currentStrategyState);
        sb.append(", combineInfoId=");
        sb.append(this.combineInfoId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCombineInfoId() {
        return this.combineInfoId;
    }

    public final Integer getCurrentStrategyState() {
        return this.currentStrategyState;
    }

    public CombineBaseInfo() {
        this(-1, "");
    }

    public final void setCombineInfoId(String str) {
        this.combineInfoId = str;
    }

    public final void setCurrentStrategyState(Integer num) {
        this.currentStrategyState = num;
    }

    public CombineBaseInfo(Integer num, String str) {
        this.currentStrategyState = num;
        this.combineInfoId = str;
    }
}
