package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11ic, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19619111ic {

    @SerializedName("avg_score")
    public final Double LIZ;

    @SerializedName("evaluation_score")
    public final Double LIZIZ;

    @SerializedName("download_info")
    public final C19619411if LIZJ;

    @SerializedName("sub_title")
    public final String LIZLLL;

    @SerializedName("is_in_pre_download_period")
    public final Boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19619111ic)) {
            return false;
        }
        C19619111ic c19619111ic = (C19619111ic) obj;
        return Intrinsics.areEqual((Object) this.LIZ, (Object) c19619111ic.LIZ) && Intrinsics.areEqual((Object) this.LIZIZ, (Object) c19619111ic.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19619111ic.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19619111ic.LIZLLL) && Intrinsics.areEqual(this.LJ, c19619111ic.LJ);
    }

    public final int hashCode() {
        Double d = this.LIZ;
        int iHashCode = (d == null ? 0 : d.hashCode()) * 31;
        Double d2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (d2 == null ? 0 : d2.hashCode())) * 31;
        C19619411if c19619411if = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c19619411if == null ? 0 : c19619411if.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.LJ;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameDownloadBtnData(avgScore=");
        sb.append(this.LIZ);
        sb.append(", evaluationScore=");
        sb.append(this.LIZIZ);
        sb.append(", downloadInfo=");
        sb.append(this.LIZJ);
        sb.append(", subTitle=");
        sb.append(this.LIZLLL);
        sb.append(", isPreDownloadPeriod=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Double LIZ() {
        return this.LIZ;
    }

    public final C19619411if LIZIZ() {
        return this.LIZJ;
    }

    public final Double LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final Boolean LJ() {
        return this.LJ;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C19619111ic() {
        Double dValueOf = Double.valueOf(0.0d);
        this(dValueOf, dValueOf, null, null, null);
    }

    public C19619111ic(Double d, Double d2, C19619411if c19619411if, String str, Boolean bool) {
        this.LIZ = d;
        this.LIZIZ = d2;
        this.LIZJ = c19619411if;
        this.LIZLLL = str;
        this.LJ = bool;
    }
}
