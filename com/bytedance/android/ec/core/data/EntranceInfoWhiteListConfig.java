package com.bytedance.android.ec.core.data;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class EntranceInfoWhiteListConfig implements Serializable {

    @SerializedName("enable")
    public final Integer enable;

    @SerializedName("white_list")
    public HashSet<String> whiteList;

    public final EntranceInfoWhiteListConfig copy(HashSet<String> hashSet, Integer num) {
        return new EntranceInfoWhiteListConfig(hashSet, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EntranceInfoWhiteListConfig)) {
            return false;
        }
        EntranceInfoWhiteListConfig entranceInfoWhiteListConfig = (EntranceInfoWhiteListConfig) obj;
        return Intrinsics.areEqual(this.whiteList, entranceInfoWhiteListConfig.whiteList) && Intrinsics.areEqual(this.enable, entranceInfoWhiteListConfig.enable);
    }

    public int hashCode() {
        HashSet<String> hashSet = this.whiteList;
        int iHashCode = (hashSet == null ? 0 : hashSet.hashCode()) * 31;
        Integer num = this.enable;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EntranceInfoWhiteListConfig(whiteList=");
        sb.append(this.whiteList);
        sb.append(", enable=");
        sb.append(this.enable);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getEnable() {
        return this.enable;
    }

    public final HashSet<String> getWhiteList() {
        return this.whiteList;
    }

    public EntranceInfoWhiteListConfig() {
        this(null, 0);
    }

    public final void setWhiteList(HashSet<String> hashSet) {
        this.whiteList = hashSet;
    }

    public EntranceInfoWhiteListConfig(HashSet<String> hashSet, Integer num) {
        this.whiteList = hashSet;
        this.enable = num;
    }
}
