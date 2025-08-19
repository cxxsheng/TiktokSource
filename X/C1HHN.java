package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HHN, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HHN {

    @SerializedName("width")
    public int LIZ;

    @SerializedName("height")
    public int LIZIZ;

    @SerializedName("text")
    public String LIZJ;

    @SerializedName("icon")
    public String LIZLLL;

    @SerializedName("icon_width")
    public Integer LJ;

    @SerializedName("icon_height")
    public Integer LJFF;

    @SerializedName("icon_interval")
    public Integer LJI;

    @SerializedName("hide_icon")
    public boolean LJII;

    @SerializedName("animation")
    public String LJIIIIZZ;

    @SerializedName("animation_json")
    public C0IQ8 LJIIIZ;

    @SerializedName("margin_left")
    public int LJIIJ;

    @SerializedName("margin_right")
    public int LJIIJJI;

    @SerializedName("corner_radius")
    public int LJIIL;

    @SerializedName("button_color")
    public String LJIILIIL;

    @SerializedName("text_color")
    public String LJIILJJIL;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String LJIILL;

    @SerializedName("event_type")
    public String LJIILLIIL;

    @SerializedName("disabled")
    public boolean LJIIZILJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1HHN)) {
            return false;
        }
        C1HHN c1hhn = (C1HHN) obj;
        return this.LIZ == c1hhn.LIZ && this.LIZIZ == c1hhn.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1hhn.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1hhn.LIZLLL) && Intrinsics.areEqual(this.LJ, c1hhn.LJ) && Intrinsics.areEqual(this.LJFF, c1hhn.LJFF) && Intrinsics.areEqual(this.LJI, c1hhn.LJI) && this.LJII == c1hhn.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c1hhn.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1hhn.LJIIIZ) && this.LJIIJ == c1hhn.LJIIJ && this.LJIIJJI == c1hhn.LJIIJJI && this.LJIIL == c1hhn.LJIIL && Intrinsics.areEqual(this.LJIILIIL, c1hhn.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1hhn.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c1hhn.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c1hhn.LJIILLIIL) && this.LJIIZILJ == c1hhn.LJIIZILJ;
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJFF;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LJI;
        int iHashCode5 = (((iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31) + (this.LJII ? 1231 : 1237)) * 31;
        String str3 = this.LJIIIIZZ;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        C0IQ8 c0iq8 = this.LJIIIZ;
        int iHashCode7 = (((((((iHashCode6 + (c0iq8 == null ? 0 : c0iq8.hashCode())) * 31) + this.LJIIJ) * 31) + this.LJIIJJI) * 31) + this.LJIIL) * 31;
        String str4 = this.LJIILIIL;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIILJJIL;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIILL;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIILLIIL;
        return ((iHashCode10 + (str7 != null ? str7.hashCode() : 0)) * 31) + (this.LJIIZILJ ? 1231 : 1237);
    }

    public final String toString() {
        return "UIConfig(width=" + this.LIZ + ", height=" + this.LIZIZ + ", text=" + this.LIZJ + ", icon=" + this.LIZLLL + ", iconWidth=" + this.LJ + ", iconHeight=" + this.LJFF + ", iconInterval=" + this.LJI + ", hideIcon=" + this.LJII + ", animation=" + this.LJIIIIZZ + ", animationDescription=" + this.LJIIIZ + ", marginLeft=" + this.LJIIJ + ", marginRight=" + this.LJIIJJI + ", cornerRadius=" + this.LJIIL + ", buttonColor=" + this.LJIILIIL + ", textColor=" + this.LJIILJJIL + ", extra=" + this.LJIILL + ", eventType=" + this.LJIILLIIL + ", disabled=" + this.LJIIZILJ + ')';
    }

    public final String LIZIZ() {
        return this.LJIIIIZZ;
    }

    public final C0IQ8 LIZJ() {
        return this.LJIIIZ;
    }

    public final String LIZLLL() {
        return this.LJIILIIL;
    }

    public final int LJ() {
        return this.LJIIL;
    }

    public final boolean LJFF() {
        return this.LJIIZILJ;
    }

    public final String LJI() {
        return this.LJIILLIIL;
    }

    public final String LJII() {
        return this.LJIILL;
    }

    public final int LJIIIIZZ() {
        return this.LIZIZ;
    }

    public final boolean LJIIIZ() {
        return this.LJII;
    }

    public final String LJIIJ() {
        return this.LIZLLL;
    }

    public final Integer LJIIJJI() {
        return this.LJFF;
    }

    public final Integer LJIIL() {
        return this.LJI;
    }

    public final Integer LJIILIIL() {
        return this.LJ;
    }

    public final int LJIILJJIL() {
        return this.LJIIJ;
    }

    public final int LJIILL() {
        return this.LJIIJJI;
    }

    public final String LJIILLIIL() {
        return this.LIZJ;
    }

    public final String LJIIZILJ() {
        return this.LJIILJJIL;
    }

    public final int LJIJ() {
        return this.LIZ;
    }

    public C1HHN() {
        this(0, 0, null, null, null, null, null, false, null, null, 0, 0, 0, null, null, null, null, false);
    }

    public final void LJIJI(String str) {
        this.LJIIIIZZ = str;
    }

    public final void LJIJJ(C0IQ8 c0iq8) {
        this.LJIIIZ = c0iq8;
    }

    public final void LJIJJLI(String str) {
        this.LJIILIIL = str;
    }

    public final void LJIL(int i) {
        this.LJIIL = i;
    }

    public final void LJJ(boolean z) {
        this.LJIIZILJ = z;
    }

    public final void LJJI(String str) {
        this.LJIILLIIL = str;
    }

    public final void LJJIFFI(String str) {
        this.LJIILL = str;
    }

    public final void LJJII(int i) {
        this.LIZIZ = i;
    }

    public final void LJJIII(boolean z) {
        this.LJII = z;
    }

    public final void LJJIIJ(String str) {
        this.LIZLLL = str;
    }

    public final void LJJIIJZLJL(Integer num) {
        this.LJFF = num;
    }

    public final void LJJIIZ(Integer num) {
        this.LJI = num;
    }

    public final void LJJIIZI(Integer num) {
        this.LJ = num;
    }

    public final void LJJIJ(int i) {
        this.LJIIJ = i;
    }

    public final void LJJIJIIJI(int i) {
        this.LJIIJJI = i;
    }

    public final void LJJIJIIJIL(String str) {
        this.LIZJ = str;
    }

    public final void LJJIJIL(String str) {
        this.LJIILJJIL = str;
    }

    public final void LJJIJL(int i) {
        this.LIZ = i;
    }

    public static C1HHN LIZ(C1HHN c1hhn) {
        return new C1HHN(c1hhn.LIZ, c1hhn.LIZIZ, c1hhn.LIZJ, c1hhn.LIZLLL, c1hhn.LJ, c1hhn.LJFF, c1hhn.LJI, c1hhn.LJII, c1hhn.LJIIIIZZ, c1hhn.LJIIIZ, c1hhn.LJIIJ, c1hhn.LJIIJJI, c1hhn.LJIIL, c1hhn.LJIILIIL, c1hhn.LJIILJJIL, c1hhn.LJIILL, c1hhn.LJIILLIIL, c1hhn.LJIIZILJ);
    }

    public C1HHN(int i, int i2, String str, String str2, Integer num, Integer num2, Integer num3, boolean z, String str3, C0IQ8 c0iq8, int i3, int i4, int i5, String str4, String str5, String str6, String str7, boolean z2) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = num;
        this.LJFF = num2;
        this.LJI = num3;
        this.LJII = z;
        this.LJIIIIZZ = str3;
        this.LJIIIZ = c0iq8;
        this.LJIIJ = i3;
        this.LJIIJJI = i4;
        this.LJIIL = i5;
        this.LJIILIIL = str4;
        this.LJIILJJIL = str5;
        this.LJIILL = str6;
        this.LJIILLIIL = str7;
        this.LJIIZILJ = z2;
    }
}
