package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f50, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1117590f50 {

    @SerializedName("task_key")
    public final String LIZ;

    @SerializedName("bubble_type")
    public final Integer LIZIZ;

    @SerializedName("amount")
    public final String LIZJ;

    @SerializedName("big_bubble_main_desc")
    public final String LIZLLL;

    @SerializedName("big_bubble_sub_desc")
    public final String LJ;

    @SerializedName("big_bubble_url")
    public final String LJFF;

    @SerializedName("blank_area_url")
    public final String LJI;

    @SerializedName("wallet_balance")
    public final String LJII;

    @SerializedName("small_bubble_desc")
    public final String LJIIIIZZ;

    @SerializedName("small_bubble_url")
    public final String LJIIIZ;

    @SerializedName("style")
    public final Integer LJIIJ;

    @SerializedName("items")
    public final List<C1117500f4r> LJIIJJI;

    @SerializedName("client_trace")
    public final C1117480f4p LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1117590f50)) {
            return false;
        }
        C1117590f50 c1117590f50 = (C1117590f50) obj;
        return Intrinsics.areEqual(this.LIZ, c1117590f50.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1117590f50.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1117590f50.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1117590f50.LIZLLL) && Intrinsics.areEqual(this.LJ, c1117590f50.LJ) && Intrinsics.areEqual(this.LJFF, c1117590f50.LJFF) && Intrinsics.areEqual(this.LJI, c1117590f50.LJI) && Intrinsics.areEqual(this.LJII, c1117590f50.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1117590f50.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1117590f50.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1117590f50.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1117590f50.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1117590f50.LJIIL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Integer num2 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (num2 == null ? 0 : num2.hashCode())) * 31;
        List<C1117500f4r> list = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (list == null ? 0 : list.hashCode())) * 31;
        C1117480f4p c1117480f4p = this.LJIIL;
        return iHashCode12 + (c1117480f4p != null ? c1117480f4p.hashCode() : 0);
    }

    public final String toString() {
        return "TaskPageWidgetRefreshResponse(taskKey=" + this.LIZ + ", bubbleType=" + this.LIZIZ + ", amount=" + this.LIZJ + ", bigBubbleMainDesc=" + this.LIZLLL + ", bigBubbleSubDesc=" + this.LJ + ", bigBubbleUrl=" + this.LJFF + ", blankAreaUrl=" + this.LJI + ", walletBalance=" + this.LJII + ", smallBubbleDesc=" + this.LJIIIIZZ + ", smallBubbleUrl=" + this.LJIIIZ + ", style=" + this.LJIIJ + ", items=" + this.LJIIJJI + ", clientTrace=" + this.LJIIL + ')';
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LJFF;
    }

    public final String LJ() {
        return this.LJI;
    }

    public final Integer LJFF() {
        return this.LIZIZ;
    }

    public final C1117480f4p LJI() {
        return this.LJIIL;
    }

    public final List<C1117500f4r> LJII() {
        return this.LJIIJJI;
    }

    public final String LJIIIIZZ() {
        return this.LJIIIIZZ;
    }

    public final String LJIIIZ() {
        return this.LJIIIZ;
    }

    public final Integer LJIIJ() {
        return this.LJIIJ;
    }

    public final String LJIIJJI() {
        return this.LIZ;
    }

    public final String LJIIL() {
        return this.LJII;
    }

    public C1117590f50() {
        this(null, 5, null, null, null, null, null, null, null, null, null, null, null);
    }

    public C1117590f50(String str, Integer num, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Integer num2, List<C1117500f4r> list, C1117480f4p c1117480f4p) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = str6;
        this.LJII = str7;
        this.LJIIIIZZ = str8;
        this.LJIIIZ = str9;
        this.LJIIJ = num2;
        this.LJIIJJI = list;
        this.LJIIL = c1117480f4p;
    }
}
