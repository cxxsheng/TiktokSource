package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16J3, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16J3 {

    @SerializedName("is_sub_tab")
    public final int LIZ;

    @SerializedName("selector")
    public final C16J2 LIZIZ;

    @SerializedName("type_code_selector")
    public final C16J2 LIZJ;

    @SerializedName("sort_code_selector")
    public final C16J2 LIZLLL;

    @SerializedName("text_size")
    public final int LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16J3)) {
            return false;
        }
        C16J3 c16j3 = (C16J3) obj;
        return this.LIZ == c16j3.LIZ && Intrinsics.areEqual(this.LIZIZ, c16j3.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c16j3.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c16j3.LIZLLL) && this.LJ == c16j3.LJ;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        C16J2 c16j2 = this.LIZIZ;
        int iHashCode = (i + (c16j2 == null ? 0 : c16j2.hashCode())) * 31;
        C16J2 c16j22 = this.LIZJ;
        int iHashCode2 = (iHashCode + (c16j22 == null ? 0 : c16j22.hashCode())) * 31;
        C16J2 c16j23 = this.LIZLLL;
        return ((iHashCode2 + (c16j23 != null ? c16j23.hashCode() : 0)) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DitoPoiCollectFilterData(isSubTab=");
        sb.append(this.LIZ);
        sb.append(", citySelectorStruct=");
        sb.append(this.LIZIZ);
        sb.append(", categorySelectorStruct=");
        sb.append(this.LIZJ);
        sb.append(", sortSelectorStruct=");
        sb.append(this.LIZLLL);
        sb.append(", textSize=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C16J2 LIZ() {
        return this.LIZJ;
    }

    public final C16J2 LIZIZ() {
        return this.LIZIZ;
    }

    public final C16J2 LIZJ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LJ;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public C16J3() {
        this(0, null, null, null, -1);
    }

    public C16J3(int i, C16J2 c16j2, C16J2 c16j22, C16J2 c16j23, int i2) {
        this.LIZ = i;
        this.LIZIZ = c16j2;
        this.LIZJ = c16j22;
        this.LIZLLL = c16j23;
        this.LJ = i2;
    }
}
