package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ekd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1104960ekd {

    @SerializedName("award_count")
    public final String LIZ;

    @SerializedName("award_unit")
    public final String LIZIZ;

    @SerializedName("tag")
    public final String LIZJ;

    @SerializedName("id")
    public final String LIZLLL;

    @SerializedName("award_type")
    public final Integer LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1104960ekd)) {
            return false;
        }
        C1104960ekd c1104960ekd = (C1104960ekd) obj;
        return Intrinsics.areEqual(this.LIZ, c1104960ekd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1104960ekd.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1104960ekd.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1104960ekd.LIZLLL) && Intrinsics.areEqual(this.LJ, c1104960ekd.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.LJ;
        return iHashCode4 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwardInfo(awardCount=");
        sb.append(this.LIZ);
        sb.append(", awardUnit=");
        sb.append(this.LIZIZ);
        sb.append(", tag=");
        sb.append(this.LIZJ);
        sb.append(", id=");
        sb.append(this.LIZLLL);
        sb.append(", awardType=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public C1104960ekd() {
        this(null, null, null, null, null);
    }

    public C1104960ekd(String str, String str2, String str3, String str4, Integer num) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = num;
    }
}
