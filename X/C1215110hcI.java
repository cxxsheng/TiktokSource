package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hcI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1215110hcI {

    @SerializedName("search_id")
    public final String LIZ;

    @SerializedName("pre_search_id")
    public final String LIZIZ;

    @SerializedName("search_keyword")
    public final String LIZJ;

    @SerializedName("search_result_id")
    public final String LIZLLL;

    @SerializedName("tips_info")
    public final C1215130hcK LJ;

    @SerializedName("generated_at")
    public final Long LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1215110hcI)) {
            return false;
        }
        C1215110hcI c1215110hcI = (C1215110hcI) obj;
        return Intrinsics.areEqual(this.LIZ, c1215110hcI.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1215110hcI.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1215110hcI.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1215110hcI.LIZLLL) && Intrinsics.areEqual(this.LJ, c1215110hcI.LJ) && Intrinsics.areEqual(this.LJFF, c1215110hcI.LJFF);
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
        C1215130hcK c1215130hcK = this.LJ;
        int iHashCode5 = (iHashCode4 + (c1215130hcK == null ? 0 : c1215130hcK.hashCode())) * 31;
        Long l = this.LJFF;
        return iHashCode5 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DeepAnswerComplete(searchId=");
        sb.append(this.LIZ);
        sb.append(", preSearchId=");
        sb.append(this.LIZIZ);
        sb.append(", searchKeyword=");
        sb.append(this.LIZJ);
        sb.append(", searchResultId=");
        sb.append(this.LIZLLL);
        sb.append(", tipsInfo=");
        sb.append(this.LJ);
        sb.append(", generatedAt=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final C1215130hcK LJ() {
        return this.LJ;
    }

    public C1215110hcI() {
        this(null, null, null, null, null, null);
    }

    public C1215110hcI(String str, String str2, String str3, String str4, C1215130hcK c1215130hcK, Long l) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = c1215130hcK;
        this.LJFF = l;
    }
}
