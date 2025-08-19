package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ehd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1103100ehd {

    @SerializedName("duration_s")
    public long LIZ;

    @SerializedName("start_duration_ms")
    public long LIZIZ;

    @SerializedName("count_down_interval_ms")
    public long LIZJ;

    @SerializedName("stop_when_single_video_over")
    public int LIZLLL;

    @SerializedName("stop_when_single_video_over")
    public int LJ;

    @SerializedName("stop_when_single_image_over")
    public int LJFF;

    @SerializedName("stop_when_slide")
    public boolean LJI;

    @SerializedName("stop_when_pause")
    public boolean LJII;

    @SerializedName("stop_when_repeat")
    public boolean LJIIIIZZ;

    @SerializedName("stop_when_video_type_in")
    public List<String> LJIIIZ;

    @SerializedName("need_count_when_video_type_in")
    public List<String> LJIIJ;

    @SerializedName("need_conflict")
    public boolean LJIIJJI;

    @SerializedName("task_type")
    public String LJIIL;

    @SerializedName("activity_id")
    public String LJIILIIL;

    @SerializedName("task_id")
    public String LJIILJJIL;

    @SerializedName("need_cache")
    public boolean LJIILL;

    @SerializedName("need_count_live_inner_rule")
    public Function0<Boolean> LJIILLIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1103100ehd)) {
            return false;
        }
        C1103100ehd c1103100ehd = (C1103100ehd) obj;
        return this.LIZ == c1103100ehd.LIZ && this.LIZIZ == c1103100ehd.LIZIZ && this.LIZJ == c1103100ehd.LIZJ && this.LIZLLL == c1103100ehd.LIZLLL && this.LJ == c1103100ehd.LJ && this.LJFF == c1103100ehd.LJFF && this.LJI == c1103100ehd.LJI && this.LJII == c1103100ehd.LJII && this.LJIIIIZZ == c1103100ehd.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c1103100ehd.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1103100ehd.LJIIJ) && this.LJIIJJI == c1103100ehd.LJIIJJI && Intrinsics.areEqual(this.LJIIL, c1103100ehd.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1103100ehd.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1103100ehd.LJIILJJIL) && this.LJIILL == c1103100ehd.LJIILL && Intrinsics.areEqual(this.LJIILLIIL, c1103100ehd.LJIILLIIL);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.LIZIZ;
        long j3 = this.LIZJ;
        int iHashCode = (((((((((((((((((((((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) ((j3 >>> 32) ^ j3))) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF) * 31) + (this.LJI ? 1231 : 1237)) * 31) + (this.LJII ? 1231 : 1237)) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31) + this.LJIIIZ.hashCode()) * 31) + this.LJIIJ.hashCode()) * 31) + (this.LJIIJJI ? 1231 : 1237)) * 31;
        String str = this.LJIIL;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJIILIIL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJIILJJIL;
        int iHashCode4 = (((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + (this.LJIILL ? 1231 : 1237)) * 31;
        Function0<Boolean> function0 = this.LJIILLIIL;
        return iHashCode4 + (function0 != null ? function0.hashCode() : 0);
    }

    public final String toString() {
        return "PendantVideoTaskBean(duration_s=" + this.LIZ + ", start_duration_ms=" + this.LIZIZ + ", count_down_interval_ms=" + this.LIZJ + ", stop_when_single_video_over=" + this.LIZLLL + ", stop_when_live_over=" + this.LJ + ", stop_when_image_over=" + this.LJFF + ", stop_when_slide=" + this.LJI + ", stop_when_pause=" + this.LJII + ", stop_when_repeat=" + this.LJIIIIZZ + ", stop_when_video_type_in=" + this.LJIIIZ + ", need_count_when_video_type_in=" + this.LJIIJ + ", needConflict=" + this.LJIIJJI + ", taskType=" + this.LJIIL + ", activityId=" + this.LJIILIIL + ", taskId=" + this.LJIILJJIL + ", need_cache=" + this.LJIILL + ", need_count_live_inner_rule=" + this.LJIILLIIL + ')';
    }

    public final String LIZ() {
        return this.LJIILIIL;
    }

    public final long LIZIZ() {
        return this.LIZJ;
    }

    public final long LIZJ() {
        return this.LIZ;
    }

    public final boolean LIZLLL() {
        return this.LJIIJJI;
    }

    public final boolean LJ() {
        return this.LJIILL;
    }

    public final Function0<Boolean> LJFF() {
        return this.LJIILLIIL;
    }

    public final List<String> LJI() {
        return this.LJIIJ;
    }

    public final long LJII() {
        return this.LIZIZ;
    }

    public final int LJIIIIZZ() {
        return this.LJFF;
    }

    public final int LJIIIZ() {
        return this.LJ;
    }

    public final boolean LJIIJ() {
        return this.LJIIIIZZ;
    }

    public final int LJIIJJI() {
        return this.LIZLLL;
    }

    public final List<String> LJIIL() {
        return this.LJIIIZ;
    }

    public final String LJIILIIL() {
        return this.LJIILJJIL;
    }

    public final String LJIILJJIL() {
        return this.LJIIL;
    }

    public C1103100ehd(long j, long j2, long j3, int i, int i2, int i3, boolean z, boolean z2, boolean z3, List<String> stop_when_video_type_in, List<String> need_count_when_video_type_in, boolean z4, String str, String str2, String str3, boolean z5, Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(stop_when_video_type_in, "stop_when_video_type_in");
        Intrinsics.checkNotNullParameter(need_count_when_video_type_in, "need_count_when_video_type_in");
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = i3;
        this.LJI = z;
        this.LJII = z2;
        this.LJIIIIZZ = z3;
        this.LJIIIZ = stop_when_video_type_in;
        this.LJIIJ = need_count_when_video_type_in;
        this.LJIIJJI = z4;
        this.LJIIL = str;
        this.LJIILIIL = str2;
        this.LJIILJJIL = str3;
        this.LJIILL = z5;
        this.LJIILLIIL = function0;
    }
}
