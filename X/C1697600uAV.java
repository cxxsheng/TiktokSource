package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uAV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1697600uAV {

    @SerializedName("left_text_color")
    public final String LIZ;

    @SerializedName("right_icon")
    public final String LIZIZ;

    @SerializedName("right_text")
    public final String LIZJ;

    @SerializedName("right_text_color")
    public final String LIZLLL;

    @SerializedName("has_coin_task")
    public final Boolean LJ;

    @SerializedName("right_icon_for_coin")
    public final String LJFF;

    @SerializedName("right_text_color_for_coin")
    public String LJI;

    @SerializedName("right_text_for_coin")
    public String LJII;

    @SerializedName("need_play_next_episode")
    public String LJIIIIZZ;

    @SerializedName("right_btn_type")
    public int LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1697600uAV)) {
            return false;
        }
        C1697600uAV c1697600uAV = (C1697600uAV) obj;
        return Intrinsics.areEqual(this.LIZ, c1697600uAV.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1697600uAV.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1697600uAV.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1697600uAV.LIZLLL) && Intrinsics.areEqual(this.LJ, c1697600uAV.LJ) && Intrinsics.areEqual(this.LJFF, c1697600uAV.LJFF) && Intrinsics.areEqual(this.LJI, c1697600uAV.LJI) && Intrinsics.areEqual(this.LJII, c1697600uAV.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1697600uAV.LJIIIIZZ) && this.LJIIIZ == c1697600uAV.LJIIIZ;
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
        Boolean bool = this.LJ;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIIIIZZ;
        return ((iHashCode8 + (str8 != null ? str8.hashCode() : 0)) * 31) + this.LJIIIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SeriesCommonButtonConfig(leftTextColor=");
        sb.append(this.LIZ);
        sb.append(", rightIcon=");
        sb.append(this.LIZIZ);
        sb.append(", rightText=");
        sb.append(this.LIZJ);
        sb.append(", rightTextColor=");
        sb.append(this.LIZLLL);
        sb.append(", hasCoinTask=");
        sb.append(this.LJ);
        sb.append(", rightIconForIcon=");
        sb.append(this.LJFF);
        sb.append(", rightTextColorForCoin=");
        sb.append(this.LJI);
        sb.append(", rightTextForCoin=");
        sb.append(this.LJII);
        sb.append(", needPlayNextEpisode=");
        sb.append(this.LJIIIIZZ);
        sb.append(", rightBtnType=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LJIIIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LJFF;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public final String LJFF() {
        return this.LIZLLL;
    }

    public final String LJI() {
        return this.LJI;
    }

    public final String LJII() {
        return this.LJII;
    }

    public C1697600uAV(String str, String str2, String str3, String str4, Boolean bool, String str5, String str6, String str7, String str8, int i) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = bool;
        this.LJFF = str5;
        this.LJI = str6;
        this.LJII = str7;
        this.LJIIIIZZ = str8;
        this.LJIIIZ = i;
    }
}
