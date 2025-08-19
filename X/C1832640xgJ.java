package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xgJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1832640xgJ {

    @SerializedName("group_name")
    public final C1832900xgj LIZ;

    @SerializedName("group_desc")
    public final C1832900xgj LIZIZ;

    @SerializedName("show_at_profile")
    public final C1832630xgI LIZJ;

    @SerializedName("group_entry")
    public final C963760b4t LIZLLL;

    @SerializedName("group_entry_limit_v2")
    public final C963760b4t LJ;

    @SerializedName("group_member_count")
    public final C963760b4t LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1832640xgJ)) {
            return false;
        }
        C1832640xgJ c1832640xgJ = (C1832640xgJ) obj;
        return Intrinsics.areEqual(this.LIZ, c1832640xgJ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1832640xgJ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1832640xgJ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1832640xgJ.LIZLLL) && Intrinsics.areEqual(this.LJ, c1832640xgJ.LJ) && Intrinsics.areEqual(this.LJFF, c1832640xgJ.LJFF);
    }

    public final int hashCode() {
        C1832900xgj c1832900xgj = this.LIZ;
        int iHashCode = (c1832900xgj == null ? 0 : c1832900xgj.hashCode()) * 31;
        C1832900xgj c1832900xgj2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1832900xgj2 == null ? 0 : c1832900xgj2.hashCode())) * 31;
        C1832630xgI c1832630xgI = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1832630xgI == null ? 0 : c1832630xgI.hashCode())) * 31;
        C963760b4t c963760b4t = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c963760b4t == null ? 0 : c963760b4t.hashCode())) * 31;
        C963760b4t c963760b4t2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (c963760b4t2 == null ? 0 : c963760b4t2.hashCode())) * 31;
        C963760b4t c963760b4t3 = this.LJFF;
        return iHashCode5 + (c963760b4t3 != null ? c963760b4t3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ItemsInfo(groupNameItem=");
        sb.append(this.LIZ);
        sb.append(", groupDescItem=");
        sb.append(this.LIZIZ);
        sb.append(", showAtProfile=");
        sb.append(this.LIZJ);
        sb.append(", enterGroupLimit=");
        sb.append(this.LIZLLL);
        sb.append(", enterGroupLimitV2=");
        sb.append(this.LJ);
        sb.append(", groupMemberLimit=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C963760b4t LIZ() {
        return this.LIZLLL;
    }

    public final C963760b4t LIZIZ() {
        return this.LJ;
    }

    public final C1832900xgj LIZJ() {
        return this.LIZIZ;
    }

    public final C963760b4t LIZLLL() {
        return this.LJFF;
    }

    public final C1832900xgj LJ() {
        return this.LIZ;
    }

    public final C1832630xgI LJFF() {
        return this.LIZJ;
    }

    public C1832640xgJ() {
        this(null, null, null, null, null, null);
    }

    public C1832640xgJ(C1832900xgj c1832900xgj, C1832900xgj c1832900xgj2, C1832630xgI c1832630xgI, C963760b4t c963760b4t, C963760b4t c963760b4t2, C963760b4t c963760b4t3) {
        this.LIZ = c1832900xgj;
        this.LIZIZ = c1832900xgj2;
        this.LIZJ = c1832630xgI;
        this.LIZLLL = c963760b4t;
        this.LJ = c963760b4t2;
        this.LJFF = c963760b4t3;
    }
}
