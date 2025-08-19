package com.bytedance.android.ec.model.response;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECPromotionAskExplainInfo implements Serializable {

    @SerializedName("can_ask_explain")
    public final boolean canAskExplain;

    @SerializedName("rank")
    public final int rank;

    @SerializedName("rank_icon_url")
    public final String rankIconUrl;

    @SerializedName("status")
    public final int status;

    @SerializedName("user_count")
    public final long userCount;

    public final ECPromotionAskExplainInfo copy(int i, long j, int i2, String str, boolean z) {
        return new ECPromotionAskExplainInfo(i, j, i2, str, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECPromotionAskExplainInfo)) {
            return false;
        }
        ECPromotionAskExplainInfo eCPromotionAskExplainInfo = (ECPromotionAskExplainInfo) obj;
        return this.status == eCPromotionAskExplainInfo.status && this.userCount == eCPromotionAskExplainInfo.userCount && this.rank == eCPromotionAskExplainInfo.rank && Intrinsics.areEqual(this.rankIconUrl, eCPromotionAskExplainInfo.rankIconUrl) && this.canAskExplain == eCPromotionAskExplainInfo.canAskExplain;
    }

    public int hashCode() {
        int i = this.status * 31;
        long j = this.userCount;
        int i2 = (((i + ((int) (j ^ (j >>> 32)))) * 31) + this.rank) * 31;
        String str = this.rankIconUrl;
        return ((i2 + (str == null ? 0 : str.hashCode())) * 31) + (this.canAskExplain ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECPromotionAskExplainInfo(status=");
        sb.append(this.status);
        sb.append(", userCount=");
        sb.append(this.userCount);
        sb.append(", rank=");
        sb.append(this.rank);
        sb.append(", rankIconUrl=");
        sb.append(this.rankIconUrl);
        sb.append(", canAskExplain=");
        sb.append(this.canAskExplain);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getCanAskExplain() {
        return this.canAskExplain;
    }

    public final int getRank() {
        return this.rank;
    }

    public final String getRankIconUrl() {
        return this.rankIconUrl;
    }

    public final int getStatus() {
        return this.status;
    }

    public final long getUserCount() {
        return this.userCount;
    }

    public ECPromotionAskExplainInfo() {
        this(0, 0L, 0, null, false);
    }

    public ECPromotionAskExplainInfo(int i, long j, int i2, String str, boolean z) {
        this.status = i;
        this.userCount = j;
        this.rank = i2;
        this.rankIconUrl = str;
        this.canAskExplain = z;
    }
}
