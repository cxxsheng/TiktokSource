package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11ss, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19682711ss {

    @SerializedName("rank_num")
    public final String LIZ;

    @SerializedName("rank_name")
    public final String LIZIZ;

    @SerializedName("rank_num_image")
    public final String LIZJ;

    @SerializedName("rank_name_image")
    public final String LIZLLL;

    @SerializedName("rank_num_color")
    public final String LJ;

    @SerializedName("rank_name_color")
    public final String LJFF;

    @SerializedName("scheme")
    public final String LJI;

    @SerializedName("rank_list_type")
    public final String LJII;

    @SerializedName("rank_bg_img")
    public final String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19682711ss)) {
            return false;
        }
        C19682711ss c19682711ss = (C19682711ss) obj;
        return Intrinsics.areEqual(this.LIZ, c19682711ss.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19682711ss.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19682711ss.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19682711ss.LIZLLL) && Intrinsics.areEqual(this.LJ, c19682711ss.LJ) && Intrinsics.areEqual(this.LJFF, c19682711ss.LJFF) && Intrinsics.areEqual(this.LJI, c19682711ss.LJI) && Intrinsics.areEqual(this.LJII, c19682711ss.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c19682711ss.LJIIIIZZ);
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
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIIIIZZ;
        return iHashCode8 + (str9 != null ? str9.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RankListAdditionalModel(rankNum=");
        sb.append(this.LIZ);
        sb.append(", rankName=");
        sb.append(this.LIZIZ);
        sb.append(", rankNumImage=");
        sb.append(this.LIZJ);
        sb.append(", rankNameImage=");
        sb.append(this.LIZLLL);
        sb.append(", rankNumColor=");
        sb.append(this.LJ);
        sb.append(", rankNameColor=");
        sb.append(this.LJFF);
        sb.append(", scheme=");
        sb.append(this.LJI);
        sb.append(", rankListType=");
        sb.append(this.LJII);
        sb.append(", rankBgImage=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJIIIIZZ;
    }

    public final String LIZIZ() {
        return this.LJII;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LJFF;
    }

    public final String LJ() {
        return this.LIZLLL;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public final String LJI() {
        return this.LJ;
    }

    public final String LJII() {
        return this.LIZJ;
    }

    public final String LJIIIIZZ() {
        return this.LJI;
    }

    public C19682711ss() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public C19682711ss(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
        this.LJII = str8;
        this.LJIIIIZZ = str9;
    }
}
