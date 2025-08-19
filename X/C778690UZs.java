package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UZs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C778690UZs {

    @SerializedName("balance_angle")
    public final Integer LIZ;

    @SerializedName("unbalance_angle")
    public final Integer LIZIZ;

    @SerializedName("balance_orientation_angle")
    public final Integer LIZJ;

    @SerializedName("unbalance_orientation_angle")
    public final Integer LIZLLL;

    @SerializedName("static_filter_alpha")
    public final Float LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C778690UZs)) {
            return false;
        }
        C778690UZs c778690UZs = (C778690UZs) obj;
        return Intrinsics.areEqual(this.LIZ, c778690UZs.LIZ) && Intrinsics.areEqual(this.LIZIZ, c778690UZs.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c778690UZs.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c778690UZs.LIZLLL) && Intrinsics.areEqual((Object) this.LJ, (Object) c778690UZs.LJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Float f = this.LJ;
        return iHashCode4 + (f != null ? f.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScanQuestionOrientationConfig(balanceAngle=");
        sb.append(this.LIZ);
        sb.append(", unbalanceAngle=");
        sb.append(this.LIZIZ);
        sb.append(", balanceOrientationAngle=");
        sb.append(this.LIZJ);
        sb.append(", unbalanceOrientationAngle=");
        sb.append(this.LIZLLL);
        sb.append(", staticFilterAlpha=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZJ;
    }

    public final Float LIZJ() {
        return this.LJ;
    }

    public final Integer LIZLLL() {
        return this.LIZIZ;
    }

    public final Integer LJ() {
        return this.LIZLLL;
    }

    public C778690UZs() {
        this(20, 30, 20, 45, Float.valueOf(0.3f));
    }

    public C778690UZs(Integer num, Integer num2, Integer num3, Integer num4, Float f) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
        this.LIZLLL = num4;
        this.LJ = f;
    }
}
