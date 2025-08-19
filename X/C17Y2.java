package X;

import com.bytedance.android.livesdk.message.model.IGameEntranceInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Y2, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17Y2 implements C17Y5 {
    public final String LIZ;
    public final long LIZIZ;
    public final IGameEntranceInfo LIZJ;
    public final String LIZLLL;
    public final C17Y6 LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17Y2)) {
            return false;
        }
        C17Y2 c17y2 = (C17Y2) obj;
        return Intrinsics.areEqual(this.LIZ, c17y2.LIZ) && this.LIZIZ == c17y2.LIZIZ && Intrinsics.areEqual(this.LIZJ, c17y2.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c17y2.LIZLLL) && Intrinsics.areEqual(this.LJ, c17y2.LJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        long j = this.LIZIZ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        IGameEntranceInfo iGameEntranceInfo = this.LIZJ;
        return ((((i + (iGameEntranceInfo == null ? 0 : iGameEntranceInfo.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RoundCommonData(miniAppId=");
        sb.append(this.LIZ);
        sb.append(", roundId=");
        sb.append(this.LIZIZ);
        sb.append(", entranceInfo=");
        sb.append(this.LIZJ);
        sb.append(", creatorId=");
        sb.append(this.LIZLLL);
        sb.append(", extra=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C17Y5
    public final IGameEntranceInfo getEntranceInfo() {
        return this.LIZJ;
    }

    @Override // X.C17Y5
    public final C17Y6 getExtra() {
        return this.LJ;
    }

    @Override // X.C17Y5
    public final String getMiniAppId() {
        return this.LIZ;
    }

    @Override // X.C17Y5
    public final long getRoundId() {
        return this.LIZIZ;
    }

    public C17Y2(String miniAppId, long j, IGameEntranceInfo iGameEntranceInfo, String creatorId, C17Y6 extra) {
        Intrinsics.checkNotNullParameter(miniAppId, "miniAppId");
        Intrinsics.checkNotNullParameter(creatorId, "creatorId");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ = miniAppId;
        this.LIZIZ = j;
        this.LIZJ = iGameEntranceInfo;
        this.LIZLLL = creatorId;
        this.LJ = extra;
    }
}
