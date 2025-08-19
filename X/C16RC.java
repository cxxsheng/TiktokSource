package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16RC, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16RC {

    @SerializedName("status_code")
    public final int LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    @SerializedName("has_groupon_tab")
    public final Boolean LIZJ;

    @SerializedName("has_diamond_collect_entry")
    public final Boolean LIZLLL;

    @SerializedName("collect_edu_style")
    public final Integer LJ;

    @SerializedName("diamond_collect_entry_edu_schema")
    public final C20817916Rq LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16RC)) {
            return false;
        }
        C16RC c16rc = (C16RC) obj;
        return this.LIZ == c16rc.LIZ && Intrinsics.areEqual(this.LIZIZ, c16rc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c16rc.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c16rc.LIZLLL) && Intrinsics.areEqual(this.LJ, c16rc.LJ) && Intrinsics.areEqual(this.LJFF, c16rc.LJFF);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num = this.LJ;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        C20817916Rq c20817916Rq = this.LJFF;
        return iHashCode4 + (c20817916Rq != null ? c20817916Rq.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CollectResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(", hasGrouponTab=");
        sb.append(this.LIZJ);
        sb.append(", hasDiamondCollectEntry=");
        sb.append(this.LIZLLL);
        sb.append(", collectEduStyle=");
        sb.append(this.LJ);
        sb.append(", diamondCollectEntryEduSchema=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LJ;
    }

    public final C20817916Rq LIZIZ() {
        return this.LJFF;
    }

    public final Boolean LIZJ() {
        return this.LIZLLL;
    }

    public final Boolean LIZLLL() {
        return this.LIZJ;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public final String LJFF() {
        return this.LIZIZ;
    }

    public C16RC() {
        this(0, null, null, null, null, null);
    }

    public C16RC(int i, String str, Boolean bool, Boolean bool2, Integer num, C20817916Rq c20817916Rq) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = bool;
        this.LIZLLL = bool2;
        this.LJ = num;
        this.LJFF = c20817916Rq;
    }
}
