package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fUz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1133700fUz {

    @SerializedName("swipe_task")
    public final C1134100fVd LIZ;

    @SerializedName("reward_toast")
    public final C1134750fWg LIZIZ;

    @SerializedName("toast")
    public final String LIZJ;

    @SerializedName("is_set_gray")
    public Boolean LIZLLL;

    @SerializedName("next_loop_duration")
    public int LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1133700fUz)) {
            return false;
        }
        C1133700fUz c1133700fUz = (C1133700fUz) obj;
        return Intrinsics.areEqual(this.LIZ, c1133700fUz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1133700fUz.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1133700fUz.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1133700fUz.LIZLLL) && this.LJ == c1133700fUz.LJ;
    }

    public final int hashCode() {
        C1134100fVd c1134100fVd = this.LIZ;
        int iHashCode = (c1134100fVd == null ? 0 : c1134100fVd.hashCode()) * 31;
        C1134750fWg c1134750fWg = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1134750fWg == null ? 0 : c1134750fWg.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.LIZLLL;
        return ((iHashCode3 + (bool != null ? bool.hashCode() : 0)) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DoneSwipeTaskResponse(swipeTask=");
        sb.append(this.LIZ);
        sb.append(", rewardInfo=");
        sb.append(this.LIZIZ);
        sb.append(", toast=");
        sb.append(this.LIZJ);
        sb.append(", isSetGray=");
        sb.append(this.LIZLLL);
        sb.append(", nextTaskDuration=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LJ;
    }

    public final C1134750fWg LIZIZ() {
        return this.LIZIZ;
    }

    public final C1134100fVd LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final Boolean LJ() {
        return this.LIZLLL;
    }

    public final void LJFF() {
        this.LJ = 20;
    }

    public C1133700fUz() {
        this(null, null, null, Boolean.FALSE, 0);
    }

    public final void LJI(Boolean bool) {
        this.LIZLLL = bool;
    }

    public C1133700fUz(C1134100fVd c1134100fVd, C1134750fWg c1134750fWg, String str, Boolean bool, int i) {
        this.LIZ = c1134100fVd;
        this.LIZIZ = c1134750fWg;
        this.LIZJ = str;
        this.LIZLLL = bool;
        this.LJ = i;
    }
}
