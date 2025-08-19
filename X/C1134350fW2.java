package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fW2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1134350fW2 {

    @SerializedName("background")
    public final C1134270fVu LIZ;

    @SerializedName("pendant_animate")
    public final C1133050fTw LIZIZ;

    @SerializedName("recover_background")
    public final C1134270fVu LIZJ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public C1134380fW5 LIZLLL;

    @SerializedName("margin_bottom")
    public Integer LJ;

    @SerializedName("text_type")
    public String LJFF;

    @SerializedName("center_text")
    public C1134340fW1 LJI;

    @SerializedName("click_event")
    public C1134330fW0 LJII;

    @SerializedName("biz_type")
    public final String LJIIIIZZ;

    @SerializedName("stroke_title")
    public C1134380fW5 LJIIIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1134350fW2)) {
            return false;
        }
        C1134350fW2 c1134350fW2 = (C1134350fW2) obj;
        return Intrinsics.areEqual(this.LIZ, c1134350fW2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1134350fW2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1134350fW2.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1134350fW2.LIZLLL) && Intrinsics.areEqual(this.LJ, c1134350fW2.LJ) && Intrinsics.areEqual(this.LJFF, c1134350fW2.LJFF) && Intrinsics.areEqual(this.LJI, c1134350fW2.LJI) && Intrinsics.areEqual(this.LJII, c1134350fW2.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1134350fW2.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1134350fW2.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1134350fW2.LJIIJ);
    }

    public final int hashCode() {
        C1134270fVu c1134270fVu = this.LIZ;
        int iHashCode = (c1134270fVu == null ? 0 : c1134270fVu.hashCode()) * 31;
        C1133050fTw c1133050fTw = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1133050fTw == null ? 0 : c1133050fTw.hashCode())) * 31;
        C1134270fVu c1134270fVu2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1134270fVu2 == null ? 0 : c1134270fVu2.hashCode())) * 31;
        C1134380fW5 c1134380fW5 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c1134380fW5 == null ? 0 : c1134380fW5.hashCode())) * 31;
        Integer num = this.LJ;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        C1134340fW1 c1134340fW1 = this.LJI;
        int iHashCode7 = (iHashCode6 + (c1134340fW1 == null ? 0 : c1134340fW1.hashCode())) * 31;
        C1134330fW0 c1134330fW0 = this.LJII;
        int iHashCode8 = (iHashCode7 + (c1134330fW0 == null ? 0 : c1134330fW0.hashCode())) * 31;
        String str2 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str2 == null ? 0 : str2.hashCode())) * 31;
        C1134380fW5 c1134380fW52 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (c1134380fW52 == null ? 0 : c1134380fW52.hashCode())) * 31;
        String str3 = this.LJIIJ;
        return iHashCode10 + (str3 != null ? str3.hashCode() : 0);
    }

    public final C1134270fVu LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LJIIIIZZ;
    }

    public final C1134340fW1 LIZJ() {
        return this.LJI;
    }

    public final C1134330fW0 LIZLLL() {
        return this.LJII;
    }

    public final Integer LJ() {
        return this.LJ;
    }

    public final C1133050fTw LJFF() {
        return this.LIZIZ;
    }

    public final C1134270fVu LJI() {
        return this.LIZJ;
    }

    public final C1134380fW5 LJII() {
        return this.LJIIIZ;
    }

    public final String LJIIIIZZ() {
        return this.LJFF;
    }

    public final C1134380fW5 LJIIIZ() {
        return this.LIZLLL;
    }

    public C1134350fW2() {
        this(null, null, null, null, null, null, null, null, null, null, null);
    }

    public final String toString() {
        return "PendantMidArea(background=" + this.LIZ + ", pendantAnimate=" + this.LIZIZ + ", recoverBg=" + this.LIZJ + ", title=" + this.LIZLLL + ", marginBottom=" + this.LJ + ", textType=" + this.LJFF + ", centerText=" + this.LJI + ", clickEvent=" + this.LJII + ", bizType=" + this.LJIIIIZZ + ", strokeTitle=" + this.LJIIIZ + ", extra=" + this.LJIIJ + ')';
    }

    public final void LJIIJ(C1134330fW0 c1134330fW0) {
        this.LJII = c1134330fW0;
    }

    public final void LJIIJJI(C1134380fW5 c1134380fW5) {
        this.LIZLLL = c1134380fW5;
    }

    public C1134350fW2(C1134270fVu c1134270fVu, C1133050fTw c1133050fTw, C1134270fVu c1134270fVu2, C1134380fW5 c1134380fW5, Integer num, String str, C1134340fW1 c1134340fW1, C1134330fW0 c1134330fW0, String str2, C1134380fW5 c1134380fW52, String str3) {
        this.LIZ = c1134270fVu;
        this.LIZIZ = c1133050fTw;
        this.LIZJ = c1134270fVu2;
        this.LIZLLL = c1134380fW5;
        this.LJ = num;
        this.LJFF = str;
        this.LJI = c1134340fW1;
        this.LJII = c1134330fW0;
        this.LJIIIIZZ = str2;
        this.LJIIIZ = c1134380fW52;
        this.LJIIJ = str3;
    }
}
