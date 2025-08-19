package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GPW, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GPW {

    @SerializedName("is_open")
    public final Boolean LIZ;

    @SerializedName("is_exit")
    public final Boolean LIZIZ;

    @SerializedName("task_id")
    public final Integer LIZJ;

    @SerializedName("task_key")
    public final String LIZLLL;

    @SerializedName("guide_cycle_minutes")
    public final Integer LJ;

    @SerializedName("guide_toast_expire_seconds")
    public final Integer LJFF;

    @SerializedName("guide_exit_limit")
    public final Integer LJI;

    @SerializedName("guide_exit_expire_days")
    public final Integer LJII;

    @SerializedName("guide_style_ab")
    public final Integer LJIIIIZZ;

    @SerializedName("guide_on_video_progress")
    public final Integer LJIIIZ;

    @SerializedName("activity_name")
    public final String LJIIJ;

    @SerializedName("share_scene")
    public final String LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1GPW)) {
            return false;
        }
        C1GPW c1gpw = (C1GPW) obj;
        return Intrinsics.areEqual(this.LIZ, c1gpw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1gpw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1gpw.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1gpw.LIZLLL) && Intrinsics.areEqual(this.LJ, c1gpw.LJ) && Intrinsics.areEqual(this.LJFF, c1gpw.LJFF) && Intrinsics.areEqual(this.LJI, c1gpw.LJI) && Intrinsics.areEqual(this.LJII, c1gpw.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1gpw.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1gpw.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1gpw.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1gpw.LJIIJJI);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LJI;
        int iHashCode7 = (iHashCode6 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.LJII;
        int iHashCode8 = (iHashCode7 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (num7 == null ? 0 : num7.hashCode())) * 31;
        String str2 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJIIJJI;
        return iHashCode11 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        return "WechatGoldTaskResponse(isOpen=" + this.LIZ + ", isExit=" + this.LIZIZ + ", taskId=" + this.LIZJ + ", taskKey=" + this.LIZLLL + ", guideCycleMinutes=" + this.LJ + ", guideToastExpireSeconds=" + this.LJFF + ", guideExitLimit=" + this.LJI + ", guideExitExpireDays=" + this.LJII + ", guideStyleAB=" + this.LJIIIIZZ + ", guideProgress=" + this.LJIIIZ + ", activityName=" + this.LJIIJ + ", shareScene=" + this.LJIIJJI + ')';
    }

    public final String LIZ() {
        return this.LJIIJ;
    }

    public final Integer LIZIZ() {
        return this.LJ;
    }

    public final Integer LIZJ() {
        return this.LJII;
    }

    public final Integer LIZLLL() {
        return this.LJI;
    }

    public final Integer LJ() {
        return this.LJIIIZ;
    }

    public final Integer LJFF() {
        return this.LJIIIIZZ;
    }

    public final Integer LJI() {
        return this.LJFF;
    }

    public final String LJII() {
        return this.LJIIJJI;
    }

    public final String LJIIIIZZ() {
        return this.LIZLLL;
    }

    public final Boolean LJIIIZ() {
        return this.LIZIZ;
    }

    public final Boolean LJIIJ() {
        return this.LIZ;
    }

    public C1GPW(Boolean bool, Boolean bool2, Integer num, String str, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, String str2, String str3) {
        this.LIZ = bool;
        this.LIZIZ = bool2;
        this.LIZJ = num;
        this.LIZLLL = str;
        this.LJ = num2;
        this.LJFF = num3;
        this.LJI = num4;
        this.LJII = num5;
        this.LJIIIIZZ = num6;
        this.LJIIIZ = num7;
        this.LJIIJ = str2;
        this.LJIIJJI = str3;
    }
}
