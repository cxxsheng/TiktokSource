package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NM6, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NM6 {

    @SerializedName("target_tab_type")
    public final String LIZ;

    @SerializedName("target_category")
    public final String LIZIZ;

    @SerializedName("target_sub_category")
    public final String LIZJ;

    @SerializedName("sort_type")
    public final Long LIZLLL;

    @SerializedName("bottom_text")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0NM6)) {
            return false;
        }
        C0NM6 c0nm6 = (C0NM6) obj;
        return Intrinsics.areEqual(this.LIZ, c0nm6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0nm6.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0nm6.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0nm6.LIZLLL) && Intrinsics.areEqual(this.LJ, c0nm6.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        String str4 = this.LJ;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowAnchorItemDTO(targetTabType=");
        sb.append(this.LIZ);
        sb.append(", targetCategory=");
        sb.append(this.LIZIZ);
        sb.append(", targetSubCategory=");
        sb.append(this.LIZJ);
        sb.append(", sortType=");
        sb.append(this.LIZLLL);
        sb.append(", bottomText=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJ;
    }

    public final Long LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public C0NM6() {
        this(null, null, null, null, null);
    }

    public C0NM6(String str, String str2, String str3, Long l, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = l;
        this.LJ = str4;
    }
}
