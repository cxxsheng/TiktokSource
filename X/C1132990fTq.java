package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fTq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1132990fTq {

    @SerializedName("pendant_mid_area")
    public final C1133000fTr LIZ;

    @SerializedName("pendant_right_area")
    public C1132970fTo LIZIZ;

    @SerializedName("pendant_top_area")
    public final C1133060fTx LIZJ;

    @SerializedName("pendant_bottom_area")
    public C1132980fTp LIZLLL;

    @SerializedName("pendant_bubble_area")
    public C1132960fTn LJ;

    @SerializedName("progress_circle")
    public final C960970b0O LJFF;

    @SerializedName("feed_vv_configs")
    public final List<C778720UZv> LJI;

    @SerializedName("pendant_style")
    public final Integer LJII;

    @SerializedName("unique_key")
    public String LJIIIIZZ;

    @SerializedName("is_show")
    public Boolean LJIIIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String LJIIJ;

    @SerializedName("enable_normalize")
    public final Integer LJIIJJI;

    public final void LJIIJJI() {
        this.LJ = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1132990fTq)) {
            return false;
        }
        C1132990fTq c1132990fTq = (C1132990fTq) obj;
        return Intrinsics.areEqual(this.LIZ, c1132990fTq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1132990fTq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1132990fTq.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1132990fTq.LIZLLL) && Intrinsics.areEqual(this.LJ, c1132990fTq.LJ) && Intrinsics.areEqual(this.LJFF, c1132990fTq.LJFF) && Intrinsics.areEqual(this.LJI, c1132990fTq.LJI) && Intrinsics.areEqual(this.LJII, c1132990fTq.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1132990fTq.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1132990fTq.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1132990fTq.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1132990fTq.LJIIJJI);
    }

    public final int hashCode() {
        C1133000fTr c1133000fTr = this.LIZ;
        int iHashCode = (c1133000fTr == null ? 0 : c1133000fTr.hashCode()) * 31;
        C1132970fTo c1132970fTo = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1132970fTo == null ? 0 : c1132970fTo.hashCode())) * 31;
        C1133060fTx c1133060fTx = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1133060fTx == null ? 0 : c1133060fTx.hashCode())) * 31;
        C1132980fTp c1132980fTp = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c1132980fTp == null ? 0 : c1132980fTp.hashCode())) * 31;
        C1132960fTn c1132960fTn = this.LJ;
        int iHashCode5 = (iHashCode4 + (c1132960fTn == null ? 0 : c1132960fTn.hashCode())) * 31;
        C960970b0O c960970b0O = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c960970b0O == null ? 0 : c960970b0O.hashCode())) * 31;
        List<C778720UZv> list = this.LJI;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.LJII;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.LJIIJJI;
        return iHashCode11 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return "PendantUITemplateConfig(pendantMidArea=" + this.LIZ + ", pendantRightArea=" + this.LIZIZ + ", pendantTopArea=" + this.LIZJ + ", pendantBottomArea=" + this.LIZLLL + ", pendantBubbleArea=" + this.LJ + ", progressCircle=" + this.LJFF + ", feedVVConfigs=" + this.LJI + ", pendantStyle=" + this.LJII + ", uniqueKey=" + this.LJIIIIZZ + ", isShow=" + this.LJIIIZ + ", extra=" + this.LJIIJ + ", enableNormalize=" + this.LJIIJJI + ')';
    }

    public final String LIZ() {
        return this.LJIIJ;
    }

    public final List<C778720UZv> LIZIZ() {
        return this.LJI;
    }

    public final C1132980fTp LIZJ() {
        return this.LIZLLL;
    }

    public final C1132960fTn LIZLLL() {
        return this.LJ;
    }

    public final C1133000fTr LJ() {
        return this.LIZ;
    }

    public final C1132970fTo LJFF() {
        return this.LIZIZ;
    }

    public final C1133060fTx LJI() {
        return this.LIZJ;
    }

    public final C960970b0O LJII() {
        return this.LJFF;
    }

    public final String LJIIIIZZ() {
        return this.LJIIIIZZ;
    }

    public final boolean LJIIIZ() {
        Integer num = this.LJIIJJI;
        if (num != null && num.intValue() > 0) {
            return true;
        }
        return false;
    }

    public C1132990fTq() {
        this(null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void LJIIJ(String str) {
        this.LJIIJ = str;
    }

    public final void LJIIL(C1132970fTo c1132970fTo) {
        this.LIZIZ = c1132970fTo;
    }

    public final void LJIILIIL(Boolean bool) {
        this.LJIIIZ = bool;
    }

    public final void LJIILJJIL(String str) {
        this.LJIIIIZZ = str;
    }

    public C1132990fTq(C1133000fTr c1133000fTr, C1132970fTo c1132970fTo, C1133060fTx c1133060fTx, C1132980fTp c1132980fTp, C1132960fTn c1132960fTn, C960970b0O c960970b0O, List<C778720UZv> list, Integer num, String str, Boolean bool, String str2, Integer num2) {
        this.LIZ = c1133000fTr;
        this.LIZIZ = c1132970fTo;
        this.LIZJ = c1133060fTx;
        this.LIZLLL = c1132980fTp;
        this.LJ = c1132960fTn;
        this.LJFF = c960970b0O;
        this.LJI = list;
        this.LJII = num;
        this.LJIIIIZZ = str;
        this.LJIIIZ = bool;
        this.LJIIJ = str2;
        this.LJIIJJI = num2;
    }
}
