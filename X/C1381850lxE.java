package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lxE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1381850lxE {

    @SerializedName("no_relation")
    public final String LIZ;

    @SerializedName("following")
    public final String LIZIZ;

    @SerializedName("followed")
    public final String LIZJ;

    @SerializedName("each_other")
    public final String LIZLLL;

    @SerializedName("follow_requested")
    public final String LJ;

    @SerializedName("accept_and_follow")
    public final String LJFF;

    @SerializedName("accept_follow_request")
    public final String LJI;

    @SerializedName("double_follow")
    public final String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1381850lxE)) {
            return false;
        }
        C1381850lxE c1381850lxE = (C1381850lxE) obj;
        return Intrinsics.areEqual(this.LIZ, c1381850lxE.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1381850lxE.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1381850lxE.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1381850lxE.LIZLLL) && Intrinsics.areEqual(this.LJ, c1381850lxE.LJ) && Intrinsics.areEqual(this.LJFF, c1381850lxE.LJFF) && Intrinsics.areEqual(this.LJI, c1381850lxE.LJI) && Intrinsics.areEqual(this.LJII, c1381850lxE.LJII);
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
        String str5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJII;
        return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("F2fBtnFollow(norelation=");
        sb.append(this.LIZ);
        sb.append(", following=");
        sb.append(this.LIZIZ);
        sb.append(", followed=");
        sb.append(this.LIZJ);
        sb.append(", eachother=");
        sb.append(this.LIZLLL);
        sb.append(", follow_requested=");
        sb.append(this.LJ);
        sb.append(", follow_request_accept=");
        sb.append(this.LJFF);
        sb.append(", accept_follow_request=");
        sb.append(this.LJI);
        sb.append(", doubleFollow=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJI;
    }

    public final String LIZIZ() {
        return this.LJII;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LJFF;
    }

    public final String LJ() {
        return this.LJ;
    }

    public final String LJFF() {
        return this.LIZJ;
    }

    public final String LJI() {
        return this.LIZIZ;
    }

    public final String LJII() {
        return this.LIZ;
    }

    public C1381850lxE() {
        this(null, null, null, null, null, null, null, null);
    }

    public C1381850lxE(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
        this.LJII = str8;
    }
}
