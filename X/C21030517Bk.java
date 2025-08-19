package X;

import com.bytedance.android.livesdk.link.model.IBattleStatsMeta;
import com.bytedance.android.livesdk.link.model.IBattleStatsResult;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Bk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21030517Bk {
    public final C17BP LIZ;
    public final IBattleStatsResult LIZIZ;
    public final IBattleStatsMeta LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21030517Bk)) {
            return false;
        }
        C21030517Bk c21030517Bk = (C21030517Bk) obj;
        return Intrinsics.areEqual(this.LIZ, c21030517Bk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21030517Bk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c21030517Bk.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        IBattleStatsResult iBattleStatsResult = this.LIZIZ;
        int iHashCode2 = (iHashCode + (iBattleStatsResult == null ? 0 : iBattleStatsResult.hashCode())) * 31;
        IBattleStatsMeta iBattleStatsMeta = this.LIZJ;
        return iHashCode2 + (iBattleStatsMeta != null ? iBattleStatsMeta.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PenalBattleStats(penalInfo=");
        sb.append(this.LIZ);
        sb.append(", message=");
        sb.append(this.LIZIZ);
        sb.append(", battleStatsMeta=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C21030517Bk(C17BP penalInfo, IBattleStatsMeta iBattleStatsMeta) {
        Intrinsics.checkNotNullParameter(penalInfo, "penalInfo");
        this.LIZ = penalInfo;
        this.LIZIZ = null;
        this.LIZJ = iBattleStatsMeta;
    }
}
