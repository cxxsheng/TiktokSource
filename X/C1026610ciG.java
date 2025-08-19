package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ciG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1026610ciG {

    @SerializedName("level")
    public final Integer LIZ;

    @SerializedName("same_block_name")
    public final String LIZIZ;

    @SerializedName("support_tab")
    public final Boolean LIZJ;

    @SerializedName("support_left_slide")
    public final Boolean LIZLLL;

    @SerializedName("left_slide_enter_style")
    public final Boolean LJ;

    @SerializedName("tab_id")
    public final String LJFF;

    @SerializedName("traffic_from")
    public final String LJI;

    @SerializedName("is_strongly_recommend")
    public final String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1026610ciG)) {
            return false;
        }
        C1026610ciG c1026610ciG = (C1026610ciG) obj;
        return Intrinsics.areEqual(this.LIZ, c1026610ciG.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1026610ciG.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1026610ciG.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1026610ciG.LIZLLL) && Intrinsics.areEqual(this.LJ, c1026610ciG.LJ) && Intrinsics.areEqual(this.LJFF, c1026610ciG.LJFF) && Intrinsics.areEqual(this.LJI, c1026610ciG.LJI) && Intrinsics.areEqual(this.LJII, c1026610ciG.LJII);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJII;
        return iHashCode7 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImplicitAction(level=");
        sb.append(this.LIZ);
        sb.append(", sameBlockName=");
        sb.append(this.LIZIZ);
        sb.append(", supportTab=");
        sb.append(this.LIZJ);
        sb.append(", supportLeftSlide=");
        sb.append(this.LIZLLL);
        sb.append(", leftSlideEnterStyle=");
        sb.append(this.LJ);
        sb.append(", tabId=");
        sb.append(this.LJFF);
        sb.append(", trafficFrom=");
        sb.append(this.LJI);
        sb.append(", isStronglyRecommend=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LJ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final Boolean LIZLLL() {
        return this.LIZLLL;
    }

    public final Boolean LJ() {
        return this.LIZJ;
    }

    public final String LJFF() {
        return this.LJFF;
    }

    public final String LJI() {
        return this.LJI;
    }

    public final String LJII() {
        return this.LJII;
    }

    public C1026610ciG() {
        this(null, null, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, null, null, null);
    }

    public C1026610ciG(Integer num, String str, Boolean bool, Boolean bool2, Boolean bool3, String str2, String str3, String str4) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = bool;
        this.LIZLLL = bool2;
        this.LJ = bool3;
        this.LJFF = str2;
        this.LJI = str3;
        this.LJII = str4;
    }
}
