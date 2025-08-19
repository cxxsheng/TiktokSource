package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ekZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1104920ekZ {

    @SerializedName("task_id")
    public final String LIZ;

    @SerializedName("task_interaction_type")
    public final String LIZIZ;

    @SerializedName("task_token")
    public String LIZJ;

    @SerializedName("report_info")
    public final C1104680ekB LIZLLL;

    @SerializedName("freq_time_info")
    public final C1104930eka LJ;

    @SerializedName("has_shown_freq_time_info")
    public C1104930eka LJFF;

    @SerializedName("expired_time_info")
    public final C1104860ekT LJI;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String LJII;

    @SerializedName("finish")
    public C1104870ekU LJIIIIZZ;

    @SerializedName("finish_freq_info")
    public final C1105020ekj LJIIIZ;

    @SerializedName("finished_times")
    public final C1105020ekj LJIIJ;

    @SerializedName("is_in_free_time")
    public boolean LJIIJJI;

    @SerializedName("task_status")
    public final int LJIIL;

    public final void LJIIL() {
        this.LJIIJJI = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1104920ekZ)) {
            return false;
        }
        C1104920ekZ c1104920ekZ = (C1104920ekZ) obj;
        return Intrinsics.areEqual(this.LIZ, c1104920ekZ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1104920ekZ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1104920ekZ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1104920ekZ.LIZLLL) && Intrinsics.areEqual(this.LJ, c1104920ekZ.LJ) && Intrinsics.areEqual(this.LJFF, c1104920ekZ.LJFF) && Intrinsics.areEqual(this.LJI, c1104920ekZ.LJI) && Intrinsics.areEqual(this.LJII, c1104920ekZ.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1104920ekZ.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1104920ekZ.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1104920ekZ.LJIIJ) && this.LJIIJJI == c1104920ekZ.LJIIJJI && this.LJIIL == c1104920ekZ.LJIIL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        C1104680ekB c1104680ekB = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c1104680ekB == null ? 0 : c1104680ekB.hashCode())) * 31;
        C1104930eka c1104930eka = this.LJ;
        int iHashCode5 = (iHashCode4 + (c1104930eka == null ? 0 : c1104930eka.hashCode())) * 31;
        C1104930eka c1104930eka2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c1104930eka2 == null ? 0 : c1104930eka2.hashCode())) * 31;
        C1104860ekT c1104860ekT = this.LJI;
        int iHashCode7 = (iHashCode6 + (c1104860ekT == null ? 0 : c1104860ekT.hashCode())) * 31;
        String str4 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        C1104870ekU c1104870ekU = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (c1104870ekU == null ? 0 : c1104870ekU.hashCode())) * 31;
        C1105020ekj c1105020ekj = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (c1105020ekj == null ? 0 : c1105020ekj.hashCode())) * 31;
        C1105020ekj c1105020ekj2 = this.LJIIJ;
        return ((((iHashCode10 + (c1105020ekj2 != null ? c1105020ekj2.hashCode() : 0)) * 31) + (this.LJIIJJI ? 1231 : 1237)) * 31) + this.LJIIL;
    }

    public final String toString() {
        return "ProvideTask(taskId=" + this.LIZ + ", taskInteractionType=" + this.LIZIZ + ", taskToken=" + this.LIZJ + ", reportInfo=" + this.LIZLLL + ", freqTimeInfo=" + this.LJ + ", hasShownFreqInfo=" + this.LJFF + ", expiredTimeInfo=" + this.LJI + ", extra=" + this.LJII + ", taskFinishData=" + this.LJIIIIZZ + ", finishFreqInfo=" + this.LJIIIZ + ", finishedTimes=" + this.LJIIJ + ", isInFreeTime=" + this.LJIIJJI + ", taskStatus=" + this.LJIIL + ')';
    }

    public final C1104860ekT LIZ() {
        return this.LJI;
    }

    public final String LIZIZ() {
        return this.LJII;
    }

    public final C1105020ekj LIZJ() {
        return this.LJIIIZ;
    }

    public final C1105020ekj LIZLLL() {
        return this.LJIIJ;
    }

    public final C1104930eka LJ() {
        return this.LJ;
    }

    public final C1104930eka LJFF() {
        return this.LJFF;
    }

    public final C1104680ekB LJI() {
        return this.LIZLLL;
    }

    public final C1104870ekU LJII() {
        return this.LJIIIIZZ;
    }

    public final String LJIIIIZZ() {
        return this.LIZ;
    }

    public final int LJIIIZ() {
        return this.LJIIL;
    }

    public final String LJIIJ() {
        return this.LIZJ;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public C1104920ekZ() {
        int i = 0;
        long j = 0;
        this("", null, "", new C1104680ekB(i, i, null, 0 == true ? 1 : 0, 15, 0 == true ? 1 : 0), new C1104930eka(i, i, i, i, 15, 0 == true ? 1 : 0), new C1104930eka(0, 0, 0, 0), new C1104860ekT(j, j, 0 == true ? 1 : 0, 7, 0 == true ? 1 : 0), "", new C1104870ekU(0 == true ? 1 : 0, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0), new C1105020ekj(0, 0), new C1105020ekj(0, 0), false, 1);
    }

    public final void LJIIJJI(C1104930eka c1104930eka) {
        this.LJFF = c1104930eka;
    }

    public final void LJIILIIL(C1104870ekU c1104870ekU) {
        this.LJIIIIZZ = c1104870ekU;
    }

    public C1104920ekZ(String str, String str2, String str3, C1104680ekB c1104680ekB, C1104930eka c1104930eka, C1104930eka c1104930eka2, C1104860ekT c1104860ekT, String str4, C1104870ekU c1104870ekU, C1105020ekj c1105020ekj, C1105020ekj c1105020ekj2, boolean z, int i) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = c1104680ekB;
        this.LJ = c1104930eka;
        this.LJFF = c1104930eka2;
        this.LJI = c1104860ekT;
        this.LJII = str4;
        this.LJIIIIZZ = c1104870ekU;
        this.LJIIIZ = c1105020ekj;
        this.LJIIJ = c1105020ekj2;
        this.LJIIJJI = z;
        this.LJIIL = i;
    }
}
