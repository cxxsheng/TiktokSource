package X;

import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eiM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1103550eiM {
    public static final /* synthetic */ int LJJ = 0;

    @SerializedName("end_time_ms")
    public final Long LIZ;

    @SerializedName("duration_s")
    public Long LIZIZ;

    @SerializedName("start_duration_ms")
    public Long LIZJ;

    @SerializedName("activity_id")
    public final String LIZLLL;

    @SerializedName("count_down_interval_ms")
    public final Long LJ;

    @SerializedName("schedule_strategy")
    public final String LJFF;

    @SerializedName("float_view")
    public final C1104030ej8 LJI;

    @SerializedName("task_rule_matcher")
    public C1103110ehe LJII;

    @SerializedName("evade_rule")
    public C1103120ehf LJIIIIZZ;

    @SerializedName("task_state_action")
    public final C1103720eid LJIIIZ;

    @SerializedName("detail_refer")
    public final String LJIIJ;

    @SerializedName("detail_refresh")
    public final Integer LJIIJJI;

    @SerializedName("timestamp")
    public final String LJIIL;

    @SerializedName(Scene.SCENE_SERVICE)
    public final List<String> LJIILIIL;

    @SerializedName("triggers")
    public final List<String> LJIILJJIL;

    @SerializedName("stateOutputer")
    public final List<String> LJIILL;

    @SerializedName("need_submit")
    public final Integer LJIILLIIL;

    @SerializedName("dylite_video_task")
    public final C1106490en6 LJIIZILJ;

    @SerializedName("need_conflict")
    public final Integer LJIJ;

    @SerializedName("conflict_toast")
    public final String LJIJI;

    @SerializedName("need_cache")
    public final Integer LJIJJ;

    @SerializedName("pendant_task_data")
    public final C319980CZl LJIJJLI;

    @SerializedName("mob_data")
    public final C1103420ei9 LJIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1103550eiM)) {
            return false;
        }
        C1103550eiM c1103550eiM = (C1103550eiM) obj;
        return Intrinsics.areEqual(this.LIZ, c1103550eiM.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1103550eiM.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1103550eiM.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1103550eiM.LIZLLL) && Intrinsics.areEqual(this.LJ, c1103550eiM.LJ) && Intrinsics.areEqual(this.LJFF, c1103550eiM.LJFF) && Intrinsics.areEqual(this.LJI, c1103550eiM.LJI) && Intrinsics.areEqual(this.LJII, c1103550eiM.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1103550eiM.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1103550eiM.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1103550eiM.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1103550eiM.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1103550eiM.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1103550eiM.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1103550eiM.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c1103550eiM.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c1103550eiM.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c1103550eiM.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c1103550eiM.LJIJ) && Intrinsics.areEqual(this.LJIJI, c1103550eiM.LJIJI) && Intrinsics.areEqual(this.LJIJJ, c1103550eiM.LJIJJ) && Intrinsics.areEqual(this.LJIJJLI, c1103550eiM.LJIJJLI) && Intrinsics.areEqual(this.LJIL, c1103550eiM.LJIL);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l3 == null ? 0 : l3.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Long l4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (l4 == null ? 0 : l4.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        C1104030ej8 c1104030ej8 = this.LJI;
        int iHashCode7 = (iHashCode6 + (c1104030ej8 == null ? 0 : c1104030ej8.hashCode())) * 31;
        C1103110ehe c1103110ehe = this.LJII;
        int iHashCode8 = (iHashCode7 + (c1103110ehe == null ? 0 : c1103110ehe.hashCode())) * 31;
        C1103120ehf c1103120ehf = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (c1103120ehf == null ? 0 : c1103120ehf.hashCode())) * 31;
        C1103720eid c1103720eid = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (c1103720eid == null ? 0 : c1103720eid.hashCode())) * 31;
        String str3 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<String> list = this.LJIILIIL;
        int iHashCode14 = (iHashCode13 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LJIILJJIL;
        int iHashCode15 = (iHashCode14 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.LJIILL;
        int iHashCode16 = (iHashCode15 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Integer num2 = this.LJIILLIIL;
        int iHashCode17 = (iHashCode16 + (num2 == null ? 0 : num2.hashCode())) * 31;
        C1106490en6 c1106490en6 = this.LJIIZILJ;
        int iHashCode18 = (iHashCode17 + (c1106490en6 == null ? 0 : c1106490en6.hashCode())) * 31;
        Integer num3 = this.LJIJ;
        int iHashCode19 = (iHashCode18 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str5 = this.LJIJI;
        int iHashCode20 = (iHashCode19 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num4 = this.LJIJJ;
        int iHashCode21 = (iHashCode20 + (num4 == null ? 0 : num4.hashCode())) * 31;
        C319980CZl c319980CZl = this.LJIJJLI;
        int iHashCode22 = (iHashCode21 + (c319980CZl == null ? 0 : c319980CZl.hashCode())) * 31;
        C1103420ei9 c1103420ei9 = this.LJIL;
        return iHashCode22 + (c1103420ei9 != null ? c1103420ei9.hashCode() : 0);
    }

    public final String toString() {
        return "VideoTaskData(endTimeS=" + this.LIZ + ", durationS=" + this.LIZIZ + ", startDurationMs=" + this.LIZJ + ", activityId=" + this.LIZLLL + ", countDownIntervalMs=" + this.LJ + ", scheduleStrategy=" + this.LJFF + ", floatViewData=" + this.LJI + ", matchRule=" + this.LJII + ", evadeRule=" + this.LJIIIIZZ + ", taskStateAction=" + this.LJIIIZ + ", refer=" + this.LJIIJ + ", refresh=" + this.LJIIJJI + ", timestamp=" + this.LJIIL + ", scene=" + this.LJIILIIL + ", trigger=" + this.LJIILJJIL + ", stateOutputer=" + this.LJIILL + ", needSubmit=" + this.LJIILLIIL + ", dyliteVideoTaskData=" + this.LJIIZILJ + ", needConflict=" + this.LJIJ + ", conflictToast=" + this.LJIJI + ", needCache=" + this.LJIJJ + ", pendantTaskData=" + this.LJIJJLI + ", mobData=" + this.LJIL + ')';
    }

    public final String LIZ() {
        return this.LJIJI;
    }

    public final Long LIZIZ() {
        return this.LJ;
    }

    public final Long LIZJ() {
        return this.LIZIZ;
    }

    public final C1106490en6 LIZLLL() {
        return this.LJIIZILJ;
    }

    public final Long LJ() {
        return this.LIZ;
    }

    public final C1103120ehf LJFF() {
        return this.LJIIIIZZ;
    }

    public final C1104030ej8 LJI() {
        return this.LJI;
    }

    public final C1103110ehe LJII() {
        return this.LJII;
    }

    public final C1103420ei9 LJIIIIZZ() {
        return this.LJIL;
    }

    public final Integer LJIIIZ() {
        return this.LJIJJ;
    }

    public final Integer LJIIJ() {
        return this.LJIJ;
    }

    public final Integer LJIIJJI() {
        return this.LJIILLIIL;
    }

    public final C319980CZl LJIIL() {
        return this.LJIJJLI;
    }

    public final String LJIILIIL() {
        return this.LJIIJ;
    }

    public final Integer LJIILJJIL() {
        return this.LJIIJJI;
    }

    public final List<String> LJIILL() {
        return this.LJIILIIL;
    }

    public final String LJIILLIIL() {
        return this.LJFF;
    }

    public final Long LJIIZILJ() {
        return this.LIZJ;
    }

    public final List<String> LJIJ() {
        return this.LJIILL;
    }

    public final C1103720eid LJIJI() {
        return this.LJIIIZ;
    }

    public final List<String> LJIJJ() {
        return this.LJIILJJIL;
    }

    public C1103550eiM() {
        this(null, 0L, 0L, null, 500L, "exclude", null, null, null, null, null, 0, "", null, null, null, 1, null, 1, "", 1, null, null);
    }

    public final void LJIJJLI(Long l) {
        this.LIZIZ = l;
    }

    public final void LJIL(C1103120ehf c1103120ehf) {
        this.LJIIIIZZ = c1103120ehf;
    }

    public final void LJJ(C1103110ehe c1103110ehe) {
        this.LJII = c1103110ehe;
    }

    public C1103550eiM(Long l, Long l2, Long l3, String str, Long l4, String str2, C1104030ej8 c1104030ej8, C1103110ehe c1103110ehe, C1103120ehf c1103120ehf, C1103720eid c1103720eid, String str3, Integer num, String str4, List<String> list, List<String> list2, List<String> list3, Integer num2, C1106490en6 c1106490en6, Integer num3, String str5, Integer num4, C319980CZl c319980CZl, C1103420ei9 c1103420ei9) {
        this.LIZ = l;
        this.LIZIZ = l2;
        this.LIZJ = l3;
        this.LIZLLL = str;
        this.LJ = l4;
        this.LJFF = str2;
        this.LJI = c1104030ej8;
        this.LJII = c1103110ehe;
        this.LJIIIIZZ = c1103120ehf;
        this.LJIIIZ = c1103720eid;
        this.LJIIJ = str3;
        this.LJIIJJI = num;
        this.LJIIL = str4;
        this.LJIILIIL = list;
        this.LJIILJJIL = list2;
        this.LJIILL = list3;
        this.LJIILLIIL = num2;
        this.LJIIZILJ = c1106490en6;
        this.LJIJ = num3;
        this.LJIJI = str5;
        this.LJIJJ = num4;
        this.LJIJJLI = c319980CZl;
        this.LJIL = c1103420ei9;
    }
}
