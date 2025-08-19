package X;

import com.bytedance.android.live.profit.lottery.ParticipateStatus;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17UZ, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17UZ {
    public final long LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final boolean LJFF;
    public final String LJI;
    public final ParticipateStatus LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17UZ)) {
            return false;
        }
        C17UZ c17uz = (C17UZ) obj;
        return this.LIZ == c17uz.LIZ && this.LIZIZ == c17uz.LIZIZ && Intrinsics.areEqual(this.LIZJ, c17uz.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c17uz.LIZLLL) && Intrinsics.areEqual(this.LJ, c17uz.LJ) && this.LJFF == c17uz.LJFF && Intrinsics.areEqual(this.LJI, c17uz.LJI) && this.LJII == c17uz.LJII;
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.LIZIZ;
        int i2 = (i + ((int) ((j2 >>> 32) ^ j2))) * 31;
        String str = this.LIZJ;
        int iHashCode = (i2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        String str4 = this.LJI;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        ParticipateStatus participateStatus = this.LJII;
        return iHashCode4 + (participateStatus != null ? participateStatus.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LotteryRefreshInfo(lotteryId=");
        sb.append(this.LIZ);
        sb.append(", lotteryType=");
        sb.append(this.LIZIZ);
        sb.append(", icon=");
        sb.append(this.LIZJ);
        sb.append(", title=");
        sb.append(this.LIZLLL);
        sb.append(", schema=");
        sb.append(this.LJ);
        sb.append(", isAnchor=");
        sb.append(this.LJFF);
        sb.append(", toast=");
        sb.append(this.LJI);
        sb.append(", chooseLotteryStatus=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C17UZ(long j, long j2, String str, String str2, String str3, boolean z, String str4, ParticipateStatus participateStatus) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = z;
        this.LJI = str4;
        this.LJII = participateStatus;
    }
}
