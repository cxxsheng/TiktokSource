package X;

import com.bytedance.android.livesdk.link.model.IBattleAttachedInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16sY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20954716sY {
    public final IBattleAttachedInfo LIZ;
    public final long LIZIZ;
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20954716sY)) {
            return false;
        }
        C20954716sY c20954716sY = (C20954716sY) obj;
        return Intrinsics.areEqual(this.LIZ, c20954716sY.LIZ) && this.LIZIZ == c20954716sY.LIZIZ && this.LIZJ == c20954716sY.LIZJ;
    }

    public final int hashCode() {
        IBattleAttachedInfo iBattleAttachedInfo = this.LIZ;
        int iHashCode = iBattleAttachedInfo == null ? 0 : iBattleAttachedInfo.hashCode();
        long j = this.LIZIZ;
        return (((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RandomMatchInfo(battleAttachedInfo=");
        sb.append(this.LIZ);
        sb.append(", matchStrategy=");
        sb.append(this.LIZIZ);
        sb.append(", isSeasonRank=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20954716sY(String str, long j, boolean z) {
        this.LIZ = C20948816rb.LJ(IBattleAttachedInfo.Companion, str);
        this.LIZIZ = j;
        this.LIZJ = z;
    }
}
