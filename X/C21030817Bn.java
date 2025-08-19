package X;

import com.bytedance.android.livesdk.link.model.IAnchorLinkUserList;
import com.bytedance.android.livesdk.link.model.IBattleStatsMeta;
import com.bytedance.android.livesdk.link.model.IBattleStatsResult;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Bn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21030817Bn {
    public final IBattleStatsResult LIZ = null;
    public final IBattleStatsMeta LIZIZ;
    public final IAnchorLinkUserList.IBizExtra LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21030817Bn)) {
            return false;
        }
        C21030817Bn c21030817Bn = (C21030817Bn) obj;
        return Intrinsics.areEqual(this.LIZ, c21030817Bn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21030817Bn.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c21030817Bn.LIZJ);
    }

    public final int hashCode() {
        IBattleStatsResult iBattleStatsResult = this.LIZ;
        int iHashCode = (iBattleStatsResult == null ? 0 : iBattleStatsResult.hashCode()) * 31;
        IBattleStatsMeta iBattleStatsMeta = this.LIZIZ;
        int iHashCode2 = (iHashCode + (iBattleStatsMeta == null ? 0 : iBattleStatsMeta.hashCode())) * 31;
        IAnchorLinkUserList.IBizExtra iBizExtra = this.LIZJ;
        return iHashCode2 + (iBizExtra != null ? iBizExtra.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinkBattleStats(message=");
        sb.append(this.LIZ);
        sb.append(", battleStatsMeta=");
        sb.append(this.LIZIZ);
        sb.append(", bizExtra=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C21030817Bn(IBattleStatsMeta iBattleStatsMeta, IAnchorLinkUserList.IBizExtra iBizExtra) {
        this.LIZIZ = iBattleStatsMeta;
        this.LIZJ = iBizExtra;
    }
}
