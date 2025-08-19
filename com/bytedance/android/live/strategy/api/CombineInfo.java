package com.bytedance.android.live.strategy.api;

import X.C923800a2R;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class CombineInfo implements Serializable {
    public static final C923800a2R Companion = new Object() { // from class: X.0a2R
    };
    public static final long serialVersionUID = 1;

    @SerializedName("ch_list")
    public final CopyOnWriteArrayList<CombinCharacterInfo> chList;

    @SerializedName("combine_base_info")
    public final CombineBaseInfo combineBaseInfo;

    @SerializedName("id")
    public final String combineId;

    @SerializedName("combine_op")
    public final String combineOp;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Map<String, Object> extra;

    @SerializedName("fa_list")
    public final CopyOnWriteArrayList<CombbineFactorInfo> faList;

    @SerializedName("priority")
    public final Integer priority;

    @SerializedName("total_duration")
    public final Integer totalDuration;

    public final CombineInfo copy(CombineBaseInfo combineBaseInfo, String str, Integer num, CopyOnWriteArrayList<CombinCharacterInfo> copyOnWriteArrayList, String str2, Integer num2, Map<String, ? extends Object> map, CopyOnWriteArrayList<CombbineFactorInfo> copyOnWriteArrayList2) {
        return new CombineInfo(combineBaseInfo, str, num, copyOnWriteArrayList, str2, num2, map, copyOnWriteArrayList2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CombineInfo)) {
            return false;
        }
        CombineInfo combineInfo = (CombineInfo) obj;
        return Intrinsics.areEqual(this.combineBaseInfo, combineInfo.combineBaseInfo) && Intrinsics.areEqual(this.combineId, combineInfo.combineId) && Intrinsics.areEqual(this.priority, combineInfo.priority) && Intrinsics.areEqual(this.chList, combineInfo.chList) && Intrinsics.areEqual(this.combineOp, combineInfo.combineOp) && Intrinsics.areEqual(this.totalDuration, combineInfo.totalDuration) && Intrinsics.areEqual(this.extra, combineInfo.extra) && Intrinsics.areEqual(this.faList, combineInfo.faList);
    }

    public int hashCode() {
        CombineBaseInfo combineBaseInfo = this.combineBaseInfo;
        int iHashCode = (combineBaseInfo == null ? 0 : combineBaseInfo.hashCode()) * 31;
        String str = this.combineId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.priority;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        CopyOnWriteArrayList<CombinCharacterInfo> copyOnWriteArrayList = this.chList;
        int iHashCode4 = (iHashCode3 + (copyOnWriteArrayList == null ? 0 : copyOnWriteArrayList.hashCode())) * 31;
        String str2 = this.combineOp;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.totalDuration;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Map<String, Object> map = this.extra;
        int iHashCode7 = (iHashCode6 + (map == null ? 0 : map.hashCode())) * 31;
        CopyOnWriteArrayList<CombbineFactorInfo> copyOnWriteArrayList2 = this.faList;
        return iHashCode7 + (copyOnWriteArrayList2 != null ? copyOnWriteArrayList2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CombineInfo(combineBaseInfo=");
        sb.append(this.combineBaseInfo);
        sb.append(", combineId=");
        sb.append(this.combineId);
        sb.append(", priority=");
        sb.append(this.priority);
        sb.append(", chList=");
        sb.append(this.chList);
        sb.append(", combineOp=");
        sb.append(this.combineOp);
        sb.append(", totalDuration=");
        sb.append(this.totalDuration);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(", faList=");
        sb.append(this.faList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final CopyOnWriteArrayList<CombinCharacterInfo> getChList() {
        return this.chList;
    }

    public final CombineBaseInfo getCombineBaseInfo() {
        return this.combineBaseInfo;
    }

    public final String getCombineId() {
        return this.combineId;
    }

    public final String getCombineOp() {
        return this.combineOp;
    }

    public final Map<String, Object> getExtra() {
        return this.extra;
    }

    public final CopyOnWriteArrayList<CombbineFactorInfo> getFaList() {
        return this.faList;
    }

    public final Integer getPriority() {
        return this.priority;
    }

    public final Integer getTotalDuration() {
        return this.totalDuration;
    }

    public CombineInfo() {
        this(new CombineBaseInfo(-1, ""), "", 0, new CopyOnWriteArrayList(), "", 0, new LinkedHashMap(), new CopyOnWriteArrayList());
    }

    public CombineInfo(CombineBaseInfo combineBaseInfo, String str, Integer num, CopyOnWriteArrayList<CombinCharacterInfo> copyOnWriteArrayList, String str2, Integer num2, Map<String, ? extends Object> map, CopyOnWriteArrayList<CombbineFactorInfo> copyOnWriteArrayList2) {
        this.combineBaseInfo = combineBaseInfo;
        this.combineId = str;
        this.priority = num;
        this.chList = copyOnWriteArrayList;
        this.combineOp = str2;
        this.totalDuration = num2;
        this.extra = map;
        this.faList = copyOnWriteArrayList2;
    }
}
