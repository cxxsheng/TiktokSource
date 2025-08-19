package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kHh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1317660kHh {

    @SerializedName("threshold_toast")
    public final List<C1318090kIO> LIZ;

    @SerializedName("night_toast")
    public final C1317760kHr LIZIZ;

    @SerializedName("dynamic_toast")
    public final C083D LIZJ;

    @SerializedName("system_rest_mask")
    public final List<C1318090kIO> LIZLLL;

    @SerializedName("system_block_mask")
    public final List<C1318080kIN> LJ;

    @SerializedName("day_half_popup")
    public final List<C1318090kIO> LJFF;

    @SerializedName("frequency_control")
    public final C1317750kHq LJI;

    @SerializedName("notice_priority_conf")
    public final List<String> LJII;

    @SerializedName("avoid_threshold_conf")
    public final C1317650kHg LJIIIIZZ;

    @SerializedName("day_night_threshold")
    public final C777440UUx LJIIIZ;

    @SerializedName("not_remind_after_user_set_time")
    public final int LJIIJ;

    @SerializedName("default_delay_remind_time")
    public final int LJIIJJI;

    @SerializedName("on_time_video")
    public final C1317670kHi LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1317660kHh)) {
            return false;
        }
        C1317660kHh c1317660kHh = (C1317660kHh) obj;
        return Intrinsics.areEqual(this.LIZ, c1317660kHh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1317660kHh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1317660kHh.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1317660kHh.LIZLLL) && Intrinsics.areEqual(this.LJ, c1317660kHh.LJ) && Intrinsics.areEqual(this.LJFF, c1317660kHh.LJFF) && Intrinsics.areEqual(this.LJI, c1317660kHh.LJI) && Intrinsics.areEqual(this.LJII, c1317660kHh.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1317660kHh.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1317660kHh.LJIIIZ) && this.LJIIJ == c1317660kHh.LJIIJ && this.LJIIJJI == c1317660kHh.LJIIJJI && Intrinsics.areEqual(this.LJIIL, c1317660kHh.LJIIL);
    }

    public final int hashCode() {
        List<C1318090kIO> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        C1317760kHr c1317760kHr = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1317760kHr == null ? 0 : c1317760kHr.hashCode())) * 31;
        C083D c083d = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c083d == null ? 0 : c083d.hashCode())) * 31;
        List<C1318090kIO> list2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<C1318080kIN> list3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<C1318090kIO> list4 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (list4 == null ? 0 : list4.hashCode())) * 31;
        C1317750kHq c1317750kHq = this.LJI;
        int iHashCode7 = (iHashCode6 + (c1317750kHq == null ? 0 : c1317750kHq.hashCode())) * 31;
        List<String> list5 = this.LJII;
        int iHashCode8 = (iHashCode7 + (list5 == null ? 0 : list5.hashCode())) * 31;
        C1317650kHg c1317650kHg = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (c1317650kHg == null ? 0 : c1317650kHg.hashCode())) * 31;
        C777440UUx c777440UUx = this.LJIIIZ;
        int iHashCode10 = (((((iHashCode9 + (c777440UUx == null ? 0 : c777440UUx.hashCode())) * 31) + this.LJIIJ) * 31) + this.LJIIJJI) * 31;
        C1317670kHi c1317670kHi = this.LJIIL;
        return iHashCode10 + (c1317670kHi != null ? c1317670kHi.hashCode() : 0);
    }

    public final String toString() {
        return "AddictionStrategy(thresholdToast=" + this.LIZ + ", nightToast=" + this.LIZIZ + ", dynamicToast=" + this.LIZJ + ", systemRestMask=" + this.LIZLLL + ", systemBlockMask=" + this.LJ + ", dayHalfPopup=" + this.LJFF + ", frequencyControl=" + this.LJI + ", noticePriority=" + this.LJII + ", noticeAvoidThreshold=" + this.LJIIIIZZ + ", addictionDayTimeConfig=" + this.LJIIIZ + ", notRemindAfterUserSetTime=" + this.LJIIJ + ", defaultDelayRemindTime=" + this.LJIIJJI + ", onTimeVideoConfig=" + this.LJIIL + ')';
    }

    public final C777440UUx LIZ() {
        return this.LJIIIZ;
    }

    public final List<C1318090kIO> LIZJ() {
        return this.LJFF;
    }

    public final int LIZLLL() {
        return this.LJIIJJI;
    }

    public final C083D LJ() {
        return this.LIZJ;
    }

    public final C1317750kHq LJFF() {
        return this.LJI;
    }

    public final C1317760kHr LJI() {
        return this.LIZIZ;
    }

    public final int LJII() {
        return this.LJIIJ;
    }

    public final C1317650kHg LJIIIIZZ() {
        return this.LJIIIIZZ;
    }

    public final List<String> LJIIIZ() {
        return this.LJII;
    }

    public final C1317670kHi LJIIJ() {
        return this.LJIIL;
    }

    public final List<C1318080kIN> LJIIJJI() {
        return this.LJ;
    }

    public final List<C1318090kIO> LJIIL() {
        return this.LIZLLL;
    }

    public final List<C1318090kIO> LJIILIIL() {
        return this.LIZ;
    }

    public C1317660kHh() {
        this(null, null, null, null, null, null, null, null, null, null, ReportExperiment.MASK_REPORT, 10, null);
    }

    public final Set<Long> LIZIZ() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        List<C1318090kIO> list = this.LIZ;
        if (list != null) {
            for (C1318090kIO c1318090kIO : list) {
                if (!c1318090kIO.LJI()) {
                    linkedHashSet.add(Long.valueOf(c1318090kIO.LIZLLL()));
                }
            }
        }
        List<C1318090kIO> list2 = this.LIZLLL;
        if (list2 != null) {
            for (C1318090kIO c1318090kIO2 : list2) {
                if (!c1318090kIO2.LJI()) {
                    linkedHashSet.add(Long.valueOf(c1318090kIO2.LIZLLL()));
                }
            }
        }
        List<C1318080kIN> list3 = this.LJ;
        if (list3 != null) {
            for (C1318080kIN c1318080kIN : list3) {
                if (!c1318080kIN.LJIIIIZZ()) {
                    linkedHashSet.add(Long.valueOf(c1318080kIN.LJFF()));
                }
            }
        }
        List<C1318090kIO> list4 = this.LJFF;
        if (list4 != null) {
            for (C1318090kIO c1318090kIO3 : list4) {
                if (!c1318090kIO3.LJI()) {
                    linkedHashSet.add(Long.valueOf(c1318090kIO3.LIZLLL()));
                }
            }
        }
        return linkedHashSet;
    }

    public C1317660kHh(List<C1318090kIO> list, C1317760kHr c1317760kHr, C083D c083d, List<C1318090kIO> list2, List<C1318080kIN> list3, List<C1318090kIO> list4, C1317750kHq c1317750kHq, List<String> list5, C1317650kHg c1317650kHg, C777440UUx c777440UUx, int i, int i2, C1317670kHi c1317670kHi) {
        this.LIZ = list;
        this.LIZIZ = c1317760kHr;
        this.LIZJ = c083d;
        this.LIZLLL = list2;
        this.LJ = list3;
        this.LJFF = list4;
        this.LJI = c1317750kHq;
        this.LJII = list5;
        this.LJIIIIZZ = c1317650kHg;
        this.LJIIIZ = c777440UUx;
        this.LJIIJ = i;
        this.LJIIJJI = i2;
        this.LJIIL = c1317670kHi;
    }
}
