package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11t7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19684211t7 {

    @SerializedName("handle_evaluation")
    public final Long LIZ;

    @SerializedName("evaluation_avg_grade")
    public final Double LIZIZ;

    @SerializedName("evaluation_total")
    public final Long LIZJ;

    @SerializedName("hidden_comment_summary")
    public final Boolean LIZLLL;

    @SerializedName("hidden_comment_total")
    public final Boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19684211t7)) {
            return false;
        }
        C19684211t7 c19684211t7 = (C19684211t7) obj;
        return Intrinsics.areEqual(this.LIZ, c19684211t7.LIZ) && Intrinsics.areEqual((Object) this.LIZIZ, (Object) c19684211t7.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19684211t7.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19684211t7.LIZLLL) && Intrinsics.areEqual(this.LJ, c19684211t7.LJ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Double d = this.LIZIZ;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
        Long l2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Boolean bool = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LJ;
        return iHashCode4 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EvaluationInfo(handleEvaluation=");
        sb.append(this.LIZ);
        sb.append(", avgGrade=");
        sb.append(this.LIZIZ);
        sb.append(", total=");
        sb.append(this.LIZJ);
        sb.append(", hide=");
        sb.append(this.LIZLLL);
        sb.append(", hiddenCommentTotal=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Double LIZ() {
        return this.LIZIZ;
    }

    public final Long LIZIZ() {
        return this.LIZ;
    }

    public final Boolean LIZJ() {
        return this.LJ;
    }

    public final Boolean LIZLLL() {
        return this.LIZLLL;
    }

    public final Long LJ() {
        return this.LIZJ;
    }

    public C19684211t7() {
        this(null, null, null, null, Boolean.FALSE);
    }

    public C19684211t7(Long l, Double d, Long l2, Boolean bool, Boolean bool2) {
        this.LIZ = l;
        this.LIZIZ = d;
        this.LIZJ = l2;
        this.LIZLLL = bool;
        this.LJ = bool2;
    }
}
