package com.bytedance.android.ec.model.promotion;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECUIAskExplainInfo implements Serializable {
    public final boolean canAskExplain;
    public final int rank;
    public final String rankIconUrl;
    public int status;
    public long userCount;

    public final ECUIAskExplainInfo copy(int i, long j, int i2, String str, boolean z) {
        return new ECUIAskExplainInfo(i, j, i2, str, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECUIAskExplainInfo)) {
            return false;
        }
        ECUIAskExplainInfo eCUIAskExplainInfo = (ECUIAskExplainInfo) obj;
        return this.status == eCUIAskExplainInfo.status && this.userCount == eCUIAskExplainInfo.userCount && this.rank == eCUIAskExplainInfo.rank && Intrinsics.areEqual(this.rankIconUrl, eCUIAskExplainInfo.rankIconUrl) && this.canAskExplain == eCUIAskExplainInfo.canAskExplain;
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
        sb.append("ECUIAskExplainInfo(status=");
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

    public final void explainSuccess() {
        this.userCount = 0L;
    }

    public final boolean isAsked() {
        if (this.status == 1) {
            return true;
        }
        return false;
    }

    public final void resetAckExplainStatus() {
        this.userCount = 0L;
        this.status = 0;
    }

    public ECUIAskExplainInfo() {
        this(0, 0L, 0, null, false);
    }

    public final boolean isTop() {
        int i = this.rank;
        if (i == 1 || i == 2 || i == 3) {
            return true;
        }
        return false;
    }

    public final boolean needResetAckExplainStatus() {
        if (this.userCount == 0 && this.status == 0) {
            return false;
        }
        return true;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    public final void setUserCount(long j) {
        this.userCount = j;
    }

    public final void askExplainSuccess(long j) {
        this.status = 1;
        this.userCount = j;
    }

    public final String getButtonStatus(ECUIPromotion promotion) {
        Intrinsics.checkNotNullParameter(promotion, "promotion");
        if (promotion.isOnExplain()) {
            return "explaining";
        }
        if (promotion.hasCommentaryVideo) {
            return "replay";
        }
        int i = this.status;
        if (i == 1) {
            return "wait";
        }
        if (i == 0) {
            return "apply";
        }
        return "";
    }

    public ECUIAskExplainInfo(int i, long j, int i2, String str, boolean z) {
        this.status = i;
        this.userCount = j;
        this.rank = i2;
        this.rankIconUrl = str;
        this.canAskExplain = z;
    }
}
