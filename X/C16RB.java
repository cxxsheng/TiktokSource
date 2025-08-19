package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16RB, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16RB {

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
    public final C20817816Rp LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16RB)) {
            return false;
        }
        C16RB c16rb = (C16RB) obj;
        return this.LIZ == c16rb.LIZ && Intrinsics.areEqual(this.LIZIZ, c16rb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c16rb.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c16rb.LIZLLL) && Intrinsics.areEqual(this.LJ, c16rb.LJ) && Intrinsics.areEqual(this.LJFF, c16rb.LJFF);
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
        C20817816Rp c20817816Rp = this.LJFF;
        return iHashCode4 + (c20817816Rp != null ? c20817816Rp.hashCode() : 0);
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

    public final C20817816Rp LIZIZ() {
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

    public C16RB() {
        this(0, null, null, null, null, null);
    }

    public C16RB(int i, String str, Boolean bool, Boolean bool2, Integer num, C20817816Rp c20817816Rp) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = bool;
        this.LIZLLL = bool2;
        this.LJ = num;
        this.LJFF = c20817816Rp;
    }
}
