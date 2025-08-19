package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fV2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1133730fV2 {

    @SerializedName("pendant")
    public final C1132990fTq LIZ;

    @SerializedName("unlogin_task")
    public final C1133770fV6 LIZIZ;

    @SerializedName("read_task_duration")
    public final int LIZJ;

    @SerializedName("reward_info")
    public final C1130120fPD LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1133730fV2)) {
            return false;
        }
        C1133730fV2 c1133730fV2 = (C1133730fV2) obj;
        return Intrinsics.areEqual(this.LIZ, c1133730fV2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1133730fV2.LIZIZ) && this.LIZJ == c1133730fV2.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1133730fV2.LIZLLL);
    }

    public final int hashCode() {
        C1132990fTq c1132990fTq = this.LIZ;
        int iHashCode = (c1132990fTq == null ? 0 : c1132990fTq.hashCode()) * 31;
        C1133770fV6 c1133770fV6 = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (c1133770fV6 == null ? 0 : c1133770fV6.hashCode())) * 31) + this.LIZJ) * 31;
        C1130120fPD c1130120fPD = this.LIZLLL;
        return iHashCode2 + (c1130120fPD != null ? c1130120fPD.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UnLoginPendantDataResponse(pendant=");
        sb.append(this.LIZ);
        sb.append(", unloginTask=");
        sb.append(this.LIZIZ);
        sb.append(", readTaskDuration=");
        sb.append(this.LIZJ);
        sb.append(", rewardInfo=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1132990fTq LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final C1130120fPD LIZJ() {
        return this.LIZLLL;
    }

    public final C1133770fV6 LIZLLL() {
        return this.LIZIZ;
    }

    public C1133730fV2() {
        this(null, null, 20, null);
    }

    public C1133730fV2(C1132990fTq c1132990fTq, C1133770fV6 c1133770fV6, int i, C1130120fPD c1130120fPD) {
        this.LIZ = c1132990fTq;
        this.LIZIZ = c1133770fV6;
        this.LIZJ = i;
        this.LIZLLL = c1130120fPD;
    }
}
