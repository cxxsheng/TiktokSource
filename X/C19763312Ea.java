package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Ea, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19763312Ea {

    @SerializedName("enable_report_permission_event")
    public final boolean LIZ;

    @SerializedName("enable")
    public final boolean LIZIZ;

    @SerializedName("task_priority")
    public final int LIZJ;

    @SerializedName("multi_cdn_url")
    public final boolean LIZLLL;

    @SerializedName("src_url_match_pattern")
    public final String LJ;

    @SerializedName("target_url_match_pattern")
    public final String LJFF;

    @SerializedName("modify_download_settings")
    public final boolean LJI;

    @SerializedName("segment_config")
    public final String LJII;

    @SerializedName("retry_config")
    public final String LJIIIIZZ;

    @SerializedName("retry_schedule")
    public final int LJIIIZ;

    @SerializedName("schedule_config")
    public final String LJIIJ;

    @SerializedName("resume_config")
    public final C19592011eF LJIIJJI;

    @SerializedName("keep_download_task")
    public final boolean LJIIL;

    @SerializedName("enable_fake_progress")
    public final boolean LJIILIIL;

    @SerializedName("fake_start_progress")
    public final int LJIILJJIL;

    @SerializedName("enable_auto_resume")
    public final boolean LJIILL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19763312Ea)) {
            return false;
        }
        C19763312Ea c19763312Ea = (C19763312Ea) obj;
        return this.LIZ == c19763312Ea.LIZ && this.LIZIZ == c19763312Ea.LIZIZ && this.LIZJ == c19763312Ea.LIZJ && this.LIZLLL == c19763312Ea.LIZLLL && Intrinsics.areEqual(this.LJ, c19763312Ea.LJ) && Intrinsics.areEqual(this.LJFF, c19763312Ea.LJFF) && this.LJI == c19763312Ea.LJI && Intrinsics.areEqual(this.LJII, c19763312Ea.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c19763312Ea.LJIIIIZZ) && this.LJIIIZ == c19763312Ea.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c19763312Ea.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c19763312Ea.LJIIJJI) && this.LJIIL == c19763312Ea.LJIIL && this.LJIILIIL == c19763312Ea.LJIILIIL && this.LJIILJJIL == c19763312Ea.LJIILJJIL && this.LJIILL == c19763312Ea.LJIILL;
    }

    public final int hashCode() {
        int i = (((((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        String str = this.LJ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        String str3 = this.LJII;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJIIIIZZ;
        int iHashCode4 = (((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.LJIIIZ) * 31;
        String str5 = this.LJIIJ;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        C19592011eF c19592011eF = this.LJIIJJI;
        return ((((((((iHashCode5 + (c19592011eF != null ? c19592011eF.hashCode() : 0)) * 31) + (this.LJIIL ? 1231 : 1237)) * 31) + (this.LJIILIIL ? 1231 : 1237)) * 31) + this.LJIILJJIL) * 31) + (this.LJIILL ? 1231 : 1237);
    }

    public final String toString() {
        return "AnchorDownloadOptConfig(enableReportPermissionEvent=" + this.LIZ + ", enable=" + this.LIZIZ + ", taskPriority=" + this.LIZJ + ", multiCDNUrl=" + this.LIZLLL + ", srcUrlMatchPattern=" + this.LJ + ", targetUrlMatchPattern=" + this.LJFF + ", modifyDownloadSettings=" + this.LJI + ", segmentConfig=" + this.LJII + ", retryConfig=" + this.LJIIIIZZ + ", retrySchedule=" + this.LJIIIZ + ", scheduleConfig=" + this.LJIIJ + ", resumeConfig=" + this.LJIIJJI + ", keepDownloadTask=" + this.LJIIL + ", enableFakeProgress=" + this.LJIILIIL + ", fakeStartProgress=" + this.LJIILJJIL + ", enableAutoResume=" + this.LJIILL + ')';
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LJIILL;
    }

    public final boolean LIZJ() {
        return this.LJIILIIL;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public final int LJ() {
        return this.LJIILJJIL;
    }

    public final boolean LJFF() {
        return this.LJIIL;
    }

    public final boolean LJI() {
        return this.LJI;
    }

    public final boolean LJII() {
        return this.LIZLLL;
    }

    public final C19592011eF LJIIIIZZ() {
        return this.LJIIJJI;
    }

    public final String LJIIIZ() {
        return this.LJIIIIZZ;
    }

    public final int LJIIJ() {
        return this.LJIIIZ;
    }

    public final String LJIIJJI() {
        return this.LJIIJ;
    }

    public final String LJIIL() {
        return this.LJII;
    }

    public final String LJIILIIL() {
        return this.LJ;
    }

    public final String LJIILJJIL() {
        return this.LJFF;
    }

    public final int LJIILL() {
        return this.LIZJ;
    }

    public C19763312Ea() {
        this(true, false, -1, false, null, null, false, null, null, -1, null, null, false, false, 0, false);
    }

    public C19763312Ea(boolean z, boolean z2, int i, boolean z3, String str, String str2, boolean z4, String str3, String str4, int i2, String str5, C19592011eF c19592011eF, boolean z5, boolean z6, int i3, boolean z7) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = i;
        this.LIZLLL = z3;
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = z4;
        this.LJII = str3;
        this.LJIIIIZZ = str4;
        this.LJIIIZ = i2;
        this.LJIIJ = str5;
        this.LJIIJJI = c19592011eF;
        this.LJIIL = z5;
        this.LJIILIIL = z6;
        this.LJIILJJIL = i3;
        this.LJIILL = z7;
    }
}
