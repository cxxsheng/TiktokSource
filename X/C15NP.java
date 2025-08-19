package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15NP, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15NP {

    @SerializedName("expire_time")
    public final long LIZ;

    @SerializedName("can_recover_days")
    public final int LIZIZ;

    @SerializedName("flame_infos")
    public final List<C15NO> LIZJ;

    @SerializedName("disable_consecutive_chat")
    public final Boolean LIZLLL;

    @SerializedName("consecutive_relation_info")
    public final C0A6Z LJ;

    @SerializedName("update_time_ms")
    public final long LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C15NP)) {
            return false;
        }
        C15NP c15np = (C15NP) obj;
        return this.LIZ == c15np.LIZ && this.LIZIZ == c15np.LIZIZ && Intrinsics.areEqual(this.LIZJ, c15np.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c15np.LIZLLL) && Intrinsics.areEqual(this.LJ, c15np.LJ) && this.LJFF == c15np.LJFF;
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ) * 31;
        List<C15NO> list = this.LIZJ;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.LIZLLL;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        C0A6Z c0a6z = this.LJ;
        int iHashCode3 = c0a6z != null ? c0a6z.hashCode() : 0;
        long j2 = this.LJFF;
        return ((iHashCode2 + iHashCode3) * 31) + ((int) ((j2 >>> 32) ^ j2));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StreakExtResponse(expireTime=");
        sb.append(this.LIZ);
        sb.append(", canRecoverDays=");
        sb.append(this.LIZIZ);
        sb.append(", streakExtInfos=");
        sb.append(this.LIZJ);
        sb.append(", disableConsecutiveChat=");
        sb.append(this.LIZLLL);
        sb.append(", consecutiveRelationInfo=");
        sb.append(this.LJ);
        sb.append(", updateTimeMs=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0A6Z LIZIZ() {
        return this.LJ;
    }

    public final Boolean LIZJ() {
        return this.LIZLLL;
    }

    public final List<C15NO> LIZLLL() {
        return this.LIZJ;
    }

    public final long LJ() {
        return this.LJFF;
    }

    public C15NP() {
        this(0L, 0, null, null, null, 0L);
    }

    public static C15NP LIZ(C15NP c15np, List list) {
        return new C15NP(c15np.LIZ, c15np.LIZIZ, list, c15np.LIZLLL, c15np.LJ, c15np.LJFF);
    }

    public C15NP(long j, int i, List<C15NO> list, Boolean bool, C0A6Z c0a6z, long j2) {
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = list;
        this.LIZLLL = bool;
        this.LJ = c0a6z;
        this.LJFF = j2;
    }
}
