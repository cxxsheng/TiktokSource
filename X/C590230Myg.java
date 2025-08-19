package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Myg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C590230Myg {

    @SerializedName("autoplay_enable")
    public final Boolean LIZ;

    @SerializedName("card_has_played_time")
    public final Integer LIZIZ;

    @SerializedName("first_row_has_played_time")
    public final Integer LIZJ;

    @SerializedName("first_row_stop_by_cover")
    public final Boolean LIZLLL;

    @SerializedName("card_play_high_priority_percent")
    public final Double LJ;

    @SerializedName("card_play_top_visible_percent")
    public final Double LJFF;

    @SerializedName("card_play_visible_percent")
    public final Double LJI;

    @SerializedName("same_row_played_time")
    public final Integer LJII;

    @SerializedName("card_simultaneous_play_num")
    public final Integer LJIIIIZZ;

    @SerializedName("legou_autoplay_opt_enable")
    public final Boolean LJIIIZ;

    @SerializedName("third_playable_card_play_first")
    public final Boolean LJIIJ;

    @SerializedName("autoplay_while_visible")
    public final Boolean LJIIJJI;

    @SerializedName("autoplay_while_sliding")
    public final Boolean LJIIL;

    @SerializedName("unsupport_autoplay_page_name")
    public final List<String> LJIILIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C590230Myg)) {
            return false;
        }
        C590230Myg c590230Myg = (C590230Myg) obj;
        return Intrinsics.areEqual(this.LIZ, c590230Myg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c590230Myg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c590230Myg.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c590230Myg.LIZLLL) && Intrinsics.areEqual((Object) this.LJ, (Object) c590230Myg.LJ) && Intrinsics.areEqual((Object) this.LJFF, (Object) c590230Myg.LJFF) && Intrinsics.areEqual((Object) this.LJI, (Object) c590230Myg.LJI) && Intrinsics.areEqual(this.LJII, c590230Myg.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c590230Myg.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c590230Myg.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c590230Myg.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c590230Myg.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c590230Myg.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c590230Myg.LJIILIIL);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Double d = this.LJ;
        int iHashCode5 = (iHashCode4 + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.LJI;
        int iHashCode7 = (iHashCode6 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Integer num3 = this.LJII;
        int iHashCode8 = (iHashCode7 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Boolean bool3 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Boolean bool6 = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        List<String> list = this.LJIILIIL;
        return iHashCode13 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return "MallFeedAutoplayConfig(autoplayEnable=" + this.LIZ + ", cardHasPlayedTime=" + this.LIZIZ + ", firstRowHasPlayedTime=" + this.LIZJ + ", firstRowStopByCover=" + this.LIZLLL + ", cardPlayHighPriorityPercent=" + this.LJ + ", cardPlayTopVisiblePercent=" + this.LJFF + ", cardPlayVisiblePercent=" + this.LJI + ", sameRowPlayedTime=" + this.LJII + ", cardSimultaneousPlayNum=" + this.LJIIIIZZ + ", legouAutoplayOptEnable=" + this.LJIIIZ + ", thirdPlayableCardPlayFirst=" + this.LJIIJ + ", playCardWhenVisible=" + this.LJIIJJI + ", playCardWhileSliding=" + this.LJIIL + ", unsupportAutoplayPageName=" + this.LJIILIIL + ')';
    }

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public final Double LIZJ() {
        return this.LJ;
    }

    public final Double LIZLLL() {
        return this.LJFF;
    }

    public final Double LJ() {
        return this.LJI;
    }

    public final Integer LJFF() {
        return this.LJIIIIZZ;
    }

    public final Integer LJI() {
        return this.LIZJ;
    }

    public final Boolean LJII() {
        return this.LIZLLL;
    }

    public final Boolean LJIIIIZZ() {
        return this.LJIIJJI;
    }

    public final Boolean LJIIIZ() {
        return this.LJIIL;
    }

    public final Integer LJIIJ() {
        return this.LJII;
    }

    public final Boolean LJIIJJI() {
        return this.LJIIJ;
    }

    public C590230Myg() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final boolean LJIIL(String str) {
        List<String> list;
        Boolean bool = this.LIZ;
        Boolean bool2 = Boolean.TRUE;
        if (!Intrinsics.areEqual(bool, bool2) || !Intrinsics.areEqual(this.LJIIIZ, bool2) || ((list = this.LJIILIIL) != null && CollectionsKt___CollectionsKt.contains(list, str))) {
            return false;
        }
        return true;
    }

    public C590230Myg(Boolean bool, Integer num, Integer num2, Boolean bool2, Double d, Double d2, Double d3, Integer num3, Integer num4, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, List<String> list) {
        this.LIZ = bool;
        this.LIZIZ = num;
        this.LIZJ = num2;
        this.LIZLLL = bool2;
        this.LJ = d;
        this.LJFF = d2;
        this.LJI = d3;
        this.LJII = num3;
        this.LJIIIIZZ = num4;
        this.LJIIIZ = bool3;
        this.LJIIJ = bool4;
        this.LJIIJJI = bool5;
        this.LJIIL = bool6;
        this.LJIILIIL = list;
    }
}
