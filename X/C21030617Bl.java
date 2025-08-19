package X;

import com.bytedance.android.livesdk.link.model.IAnchorLinkUserList;
import com.bytedance.android.livesdk.link.model.IBattleStatsMeta;
import com.bytedance.android.livesdk.link.model.IBattleStatsResult;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Bl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21030617Bl {
    public final C17CU LIZ;
    public final IBattleStatsResult LIZIZ;
    public final IBattleStatsMeta LIZJ;
    public final IAnchorLinkUserList.IBizExtra LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21030617Bl)) {
            return false;
        }
        C21030617Bl c21030617Bl = (C21030617Bl) obj;
        return Intrinsics.areEqual(this.LIZ, c21030617Bl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21030617Bl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c21030617Bl.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c21030617Bl.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        IBattleStatsResult iBattleStatsResult = this.LIZIZ;
        int iHashCode2 = (iHashCode + (iBattleStatsResult == null ? 0 : iBattleStatsResult.hashCode())) * 31;
        IBattleStatsMeta iBattleStatsMeta = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (iBattleStatsMeta == null ? 0 : iBattleStatsMeta.hashCode())) * 31;
        IAnchorLinkUserList.IBizExtra iBizExtra = this.LIZLLL;
        return iHashCode3 + (iBizExtra != null ? iBizExtra.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PkBattleStats(pkInfo=");
        sb.append(this.LIZ);
        sb.append(", message=");
        sb.append(this.LIZIZ);
        sb.append(", battleStatsMeta=");
        sb.append(this.LIZJ);
        sb.append(", bizExtra=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C21030617Bl(C17CU pkInfo, IBattleStatsMeta iBattleStatsMeta) {
        Intrinsics.checkNotNullParameter(pkInfo, "pkInfo");
        this.LIZ = pkInfo;
        this.LIZIZ = null;
        this.LIZJ = iBattleStatsMeta;
        this.LIZLLL = null;
    }
}
