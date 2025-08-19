package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fTK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1132670fTK {

    @SerializedName("enhance_pendant_can_show")
    public final Boolean LIZ;

    @SerializedName("enhance_manual")
    public final Boolean LIZIZ;

    @SerializedName("enhance_read_task_duration")
    public final Integer LIZJ;

    @SerializedName("enhance_pendant_config")
    public final C1132990fTq LIZLLL;

    @SerializedName("enhance_manual_amount")
    public final Integer LJ;

    @SerializedName("enhance_manual_reach_max_amount")
    public final Boolean LJFF;

    @SerializedName("enhance_config")
    public final C319640CYd LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1132670fTK)) {
            return false;
        }
        C1132670fTK c1132670fTK = (C1132670fTK) obj;
        return Intrinsics.areEqual(this.LIZ, c1132670fTK.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1132670fTK.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1132670fTK.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1132670fTK.LIZLLL) && Intrinsics.areEqual(this.LJ, c1132670fTK.LJ) && Intrinsics.areEqual(this.LJFF, c1132670fTK.LJFF) && Intrinsics.areEqual(this.LJI, c1132670fTK.LJI);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        C1132990fTq c1132990fTq = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c1132990fTq == null ? 0 : c1132990fTq.hashCode())) * 31;
        Integer num2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        C319640CYd c319640CYd = this.LJI;
        return iHashCode6 + (c319640CYd != null ? c319640CYd.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnhancePendantModel(enhancePendantCanShow=");
        sb.append(this.LIZ);
        sb.append(", enhanceManual=");
        sb.append(this.LIZIZ);
        sb.append(", enhanceReadTaskDuration=");
        sb.append(this.LIZJ);
        sb.append(", enhancePendantConfig=");
        sb.append(this.LIZLLL);
        sb.append(", enhanceManualAmount=");
        sb.append(this.LJ);
        sb.append(", enhanceManualReachMaxAmount=");
        sb.append(this.LJFF);
        sb.append(", fullEnhanceConfig=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LJ;
    }

    public final Boolean LIZJ() {
        return this.LJFF;
    }

    public final Boolean LIZLLL() {
        return this.LIZ;
    }

    public final C1132990fTq LJ() {
        return this.LIZLLL;
    }

    public final C319640CYd LJFF() {
        return this.LJI;
    }

    public C1132670fTK() {
        this(Boolean.FALSE, Boolean.FALSE, 5, null, 0, Boolean.FALSE, null);
    }

    public C1132670fTK(Boolean bool, Boolean bool2, Integer num, C1132990fTq c1132990fTq, Integer num2, Boolean bool3, C319640CYd c319640CYd) {
        this.LIZ = bool;
        this.LIZIZ = bool2;
        this.LIZJ = num;
        this.LIZLLL = c1132990fTq;
        this.LJ = num2;
        this.LJFF = bool3;
        this.LJI = c319640CYd;
    }
}
