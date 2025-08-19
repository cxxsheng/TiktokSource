package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fZq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1136710fZq {

    @SerializedName("shoot_direct_status")
    public final Integer LIZ;

    @SerializedName("guide_info")
    public final C1137020faL LIZIZ;

    @SerializedName("tab_bar_guide_info")
    public final C1137010faK LIZJ;

    @SerializedName("exit_total_showed_times")
    public final Integer LIZLLL;

    @SerializedName("exit_days")
    public final Integer LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1136710fZq)) {
            return false;
        }
        C1136710fZq c1136710fZq = (C1136710fZq) obj;
        return Intrinsics.areEqual(this.LIZ, c1136710fZq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1136710fZq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1136710fZq.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1136710fZq.LIZLLL) && Intrinsics.areEqual(this.LJ, c1136710fZq.LJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        C1137020faL c1137020faL = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1137020faL == null ? 0 : c1137020faL.hashCode())) * 31;
        C1137010faK c1137010faK = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1137010faK == null ? 0 : c1137010faK.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LJ;
        return iHashCode4 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CreatePublishInfo(shootDirectStatus=");
        sb.append(this.LIZ);
        sb.append(", guideInfo=");
        sb.append(this.LIZIZ);
        sb.append(", tabBarGuideInfo=");
        sb.append(this.LIZJ);
        sb.append(", exitTotalShowedTimes=");
        sb.append(this.LIZLLL);
        sb.append(", exitDays=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1137020faL LIZ() {
        return this.LIZIZ;
    }

    public final C1137010faK LIZIZ() {
        return this.LIZJ;
    }

    public C1136710fZq() {
        this(null, null, null, null, null);
    }

    public C1136710fZq(Integer num, C1137020faL c1137020faL, C1137010faK c1137010faK, Integer num2, Integer num3) {
        this.LIZ = num;
        this.LIZIZ = c1137020faL;
        this.LIZJ = c1137010faK;
        this.LIZLLL = num2;
        this.LJ = num3;
    }
}
