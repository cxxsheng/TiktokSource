package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fTn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1132960fTn {

    @SerializedName("bubble_type")
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final C1132930fTk LIZIZ;

    @SerializedName("pendant_animate")
    public final C1133020fTt LIZJ;

    @SerializedName("sub_title")
    public final C1132930fTk LIZLLL;

    @SerializedName("title_margin_top")
    public Integer LJ;

    @SerializedName("background")
    public final C1133100fU1 LJFF;

    @SerializedName("frequency_control")
    public final C1126490fJM LJI;

    @SerializedName("biz_type")
    public final String LJII;

    @SerializedName("priority")
    public Integer LJIIIIZZ;

    @SerializedName("click_event")
    public final C1133120fU3 LJIIIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String LJIIJ;

    @SerializedName("log_extra")
    public final Map<String, String> LJIIJJI;

    @SerializedName("remove_interrupt_capsule_after_click")
    public final Boolean LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1132960fTn)) {
            return false;
        }
        C1132960fTn c1132960fTn = (C1132960fTn) obj;
        return Intrinsics.areEqual(this.LIZ, c1132960fTn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1132960fTn.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1132960fTn.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1132960fTn.LIZLLL) && Intrinsics.areEqual(this.LJ, c1132960fTn.LJ) && Intrinsics.areEqual(this.LJFF, c1132960fTn.LJFF) && Intrinsics.areEqual(this.LJI, c1132960fTn.LJI) && Intrinsics.areEqual(this.LJII, c1132960fTn.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1132960fTn.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1132960fTn.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1132960fTn.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1132960fTn.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1132960fTn.LJIIL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C1132930fTk c1132930fTk = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1132930fTk == null ? 0 : c1132930fTk.hashCode())) * 31;
        C1133020fTt c1133020fTt = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1133020fTt == null ? 0 : c1133020fTt.hashCode())) * 31;
        C1132930fTk c1132930fTk2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c1132930fTk2 == null ? 0 : c1132930fTk2.hashCode())) * 31;
        Integer num = this.LJ;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        C1133100fU1 c1133100fU1 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c1133100fU1 == null ? 0 : c1133100fU1.hashCode())) * 31;
        C1126490fJM c1126490fJM = this.LJI;
        int iHashCode7 = (iHashCode6 + (c1126490fJM == null ? 0 : c1126490fJM.hashCode())) * 31;
        String str2 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (num2 == null ? 0 : num2.hashCode())) * 31;
        C1133120fU3 c1133120fU3 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (c1133120fU3 == null ? 0 : c1133120fU3.hashCode())) * 31;
        String str3 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Map<String, String> map = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (map == null ? 0 : map.hashCode())) * 31;
        Boolean bool = this.LJIIL;
        return iHashCode12 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "PendantBubble(bubbleType=" + this.LIZ + ", title=" + this.LIZIZ + ", pendantAnimate=" + this.LIZJ + ", subTitle=" + this.LIZLLL + ", textMargin=" + this.LJ + ", background=" + this.LJFF + ", frequencyControl=" + this.LJI + ", bizType=" + this.LJII + ", priority=" + this.LJIIIIZZ + ", clickEvent=" + this.LJIIIZ + ", extra=" + this.LJIIJ + ", logExtra=" + this.LJIIJJI + ", removeInterruptCapsuleAfterClick=" + this.LJIIL + ')';
    }

    public final C1133100fU1 LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LJII;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final C1133120fU3 LIZLLL() {
        return this.LJIIIZ;
    }

    public final String LJ() {
        return this.LJIIJ;
    }

    public final C1126490fJM LJFF() {
        return this.LJI;
    }

    public final Map<String, String> LJI() {
        return this.LJIIJJI;
    }

    public final C1133020fTt LJII() {
        return this.LIZJ;
    }

    public final Integer LJIIIIZZ() {
        return this.LJIIIIZZ;
    }

    public final C1132930fTk LJIIIZ() {
        return this.LIZLLL;
    }

    public final Integer LJIIJ() {
        return this.LJ;
    }

    public final C1132930fTk LJIIJJI() {
        return this.LIZIZ;
    }

    public C1132960fTn() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void LJIIL(Integer num) {
        this.LJIIIIZZ = num;
    }

    public final void LJIILIIL(Integer num) {
        this.LJ = num;
    }

    public C1132960fTn(String str, C1132930fTk c1132930fTk, C1133020fTt c1133020fTt, C1132930fTk c1132930fTk2, Integer num, C1133100fU1 c1133100fU1, C1126490fJM c1126490fJM, String str2, Integer num2, C1133120fU3 c1133120fU3, String str3, Map<String, String> map, Boolean bool) {
        this.LIZ = str;
        this.LIZIZ = c1132930fTk;
        this.LIZJ = c1133020fTt;
        this.LIZLLL = c1132930fTk2;
        this.LJ = num;
        this.LJFF = c1133100fU1;
        this.LJI = c1126490fJM;
        this.LJII = str2;
        this.LJIIIIZZ = num2;
        this.LJIIIZ = c1133120fU3;
        this.LJIIJ = str3;
        this.LJIIJJI = map;
        this.LJIIL = bool;
    }
}
