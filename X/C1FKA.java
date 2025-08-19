package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FKA, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FKA implements InterfaceC966000b8V {

    @SerializedName("badge_size")
    public final Float LIZ;

    @SerializedName("count_badge_size")
    public final Float LIZIZ;

    @SerializedName("count_badge_font_size")
    public final Float LIZJ;

    @SerializedName("count_badge_margin")
    public final Float LIZLLL;

    @SerializedName("text_badge_size")
    public final Float LJ;

    @SerializedName("text_badge_font_size")
    public final Float LJFF;

    @SerializedName("text_badge_margin")
    public final Float LJI;

    @SerializedName("badge_baseline")
    public final Float LJII;

    @SerializedName("avatar_badge_offset_y")
    public final Float LJIIIIZZ;

    @SerializedName("avatar_badge_offset_x")
    public final Float LJIIIZ;

    @SerializedName("avatar_big_badge_offset_y")
    public final Float LJIIJ;

    @SerializedName("badge_offset_y")
    public final Float LJIIJJI;

    @SerializedName("badge_offset_x")
    public final Float LJIIL;

    @SerializedName("big_badge_offset_y")
    public final Float LJIILIIL;

    @SerializedName("first_config")
    public final C2309111FJy LJIILJJIL;

    @SerializedName("normal_config")
    public final C2309111FJy LJIILL;

    @SerializedName("first_avatar_config")
    public final C2309111FJy LJIILLIIL;

    @SerializedName("normal_avatar_config")
    public final C2309111FJy LJIIZILJ;

    @SerializedName("avatar_badge_hollow_display")
    public final Boolean LJIJ;

    @SerializedName("avatar_badge_hollow_size")
    public final Float LJIJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1FKA)) {
            return false;
        }
        C1FKA c1fka = (C1FKA) obj;
        return Intrinsics.areEqual((Object) this.LIZ, (Object) c1fka.LIZ) && Intrinsics.areEqual((Object) this.LIZIZ, (Object) c1fka.LIZIZ) && Intrinsics.areEqual((Object) this.LIZJ, (Object) c1fka.LIZJ) && Intrinsics.areEqual((Object) this.LIZLLL, (Object) c1fka.LIZLLL) && Intrinsics.areEqual((Object) this.LJ, (Object) c1fka.LJ) && Intrinsics.areEqual((Object) this.LJFF, (Object) c1fka.LJFF) && Intrinsics.areEqual((Object) this.LJI, (Object) c1fka.LJI) && Intrinsics.areEqual((Object) this.LJII, (Object) c1fka.LJII) && Intrinsics.areEqual((Object) this.LJIIIIZZ, (Object) c1fka.LJIIIIZZ) && Intrinsics.areEqual((Object) this.LJIIIZ, (Object) c1fka.LJIIIZ) && Intrinsics.areEqual((Object) this.LJIIJ, (Object) c1fka.LJIIJ) && Intrinsics.areEqual((Object) this.LJIIJJI, (Object) c1fka.LJIIJJI) && Intrinsics.areEqual((Object) this.LJIIL, (Object) c1fka.LJIIL) && Intrinsics.areEqual((Object) this.LJIILIIL, (Object) c1fka.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1fka.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c1fka.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c1fka.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c1fka.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c1fka.LJIJ) && Intrinsics.areEqual((Object) this.LJIJI, (Object) c1fka.LJIJI);
    }

    public final int hashCode() {
        Float f = this.LIZ;
        int iHashCode = (f == null ? 0 : f.hashCode()) * 31;
        Float f2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (f3 == null ? 0 : f3.hashCode())) * 31;
        Float f4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (f4 == null ? 0 : f4.hashCode())) * 31;
        Float f5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (f5 == null ? 0 : f5.hashCode())) * 31;
        Float f6 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (f6 == null ? 0 : f6.hashCode())) * 31;
        Float f7 = this.LJI;
        int iHashCode7 = (iHashCode6 + (f7 == null ? 0 : f7.hashCode())) * 31;
        Float f8 = this.LJII;
        int iHashCode8 = (iHashCode7 + (f8 == null ? 0 : f8.hashCode())) * 31;
        Float f9 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (f9 == null ? 0 : f9.hashCode())) * 31;
        Float f10 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (f10 == null ? 0 : f10.hashCode())) * 31;
        Float f11 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (f11 == null ? 0 : f11.hashCode())) * 31;
        Float f12 = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (f12 == null ? 0 : f12.hashCode())) * 31;
        Float f13 = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (f13 == null ? 0 : f13.hashCode())) * 31;
        Float f14 = this.LJIILIIL;
        int iHashCode14 = (iHashCode13 + (f14 == null ? 0 : f14.hashCode())) * 31;
        C2309111FJy c2309111FJy = this.LJIILJJIL;
        int iHashCode15 = (iHashCode14 + (c2309111FJy == null ? 0 : c2309111FJy.hashCode())) * 31;
        C2309111FJy c2309111FJy2 = this.LJIILL;
        int iHashCode16 = (iHashCode15 + (c2309111FJy2 == null ? 0 : c2309111FJy2.hashCode())) * 31;
        C2309111FJy c2309111FJy3 = this.LJIILLIIL;
        int iHashCode17 = (iHashCode16 + (c2309111FJy3 == null ? 0 : c2309111FJy3.hashCode())) * 31;
        C2309111FJy c2309111FJy4 = this.LJIIZILJ;
        int iHashCode18 = (iHashCode17 + (c2309111FJy4 == null ? 0 : c2309111FJy4.hashCode())) * 31;
        Boolean bool = this.LJIJ;
        int iHashCode19 = (iHashCode18 + (bool == null ? 0 : bool.hashCode())) * 31;
        Float f15 = this.LJIJI;
        return iHashCode19 + (f15 != null ? f15.hashCode() : 0);
    }

    public final String toString() {
        return "RedDotConfig(badgeSize=" + this.LIZ + ", countBadgeSize=" + this.LIZIZ + ", countBadgeFontSize=" + this.LIZJ + ", countBadgeMargin=" + this.LIZLLL + ", textBadgeSize=" + this.LJ + ", textBadgeFontSize=" + this.LJFF + ", textBadgeMargin=" + this.LJI + ", badgeBaseline=" + this.LJII + ", avatarBadgeOffsetY=" + this.LJIIIIZZ + ", avatarBadgeOffsetX=" + this.LJIIIZ + ", avatarBigBadgeOffsetY=" + this.LJIIJ + ", badgeOffsetY=" + this.LJIIJJI + ", badgeOffsetX=" + this.LJIIL + ", bigBadgeOffsetY=" + this.LJIILIIL + ", firstConfig=" + this.LJIILJJIL + ", normalConfig=" + this.LJIILL + ", firstAvatarConfig=" + this.LJIILLIIL + ", normalAvatarConfig=" + this.LJIIZILJ + ", avatarBadgeHollowDisplay=" + this.LJIJ + ", avatarBadgeHollowSize=" + this.LJIJI + ')';
    }

    public final Boolean LIZ() {
        return this.LJIJ;
    }

    public final Float LIZIZ() {
        return this.LJIJI;
    }

    public final Float LIZJ() {
        return this.LJIIIZ;
    }

    public final Float LIZLLL() {
        return this.LJIIIIZZ;
    }

    public final Float LJ() {
        return this.LJIIJ;
    }

    public final Float LJFF() {
        return this.LJII;
    }

    public final Float LJI() {
        return this.LJIIL;
    }

    public final Float LJII() {
        return this.LJIIJJI;
    }

    public final Float LJIIIIZZ() {
        return this.LIZ;
    }

    public final Float LJIIIZ() {
        return this.LJIILIIL;
    }

    public final Float LJIIJ() {
        return this.LIZJ;
    }

    public final Float LJIIJJI() {
        return this.LIZLLL;
    }

    public final Float LJIIL() {
        return this.LIZIZ;
    }

    public final C2309111FJy LJIILIIL() {
        return this.LJIILLIIL;
    }

    public final C2309111FJy LJIILJJIL() {
        return this.LJIILJJIL;
    }

    public final C2309111FJy LJIILL() {
        return this.LJIIZILJ;
    }

    public final C2309111FJy LJIILLIIL() {
        return this.LJIILL;
    }

    public final Float LJIIZILJ() {
        return this.LJFF;
    }

    public final Float LJIJ() {
        return this.LJI;
    }

    public final Float LJIJI() {
        return this.LJ;
    }

    public C1FKA() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null);
    }

    @Override // X.InterfaceC966000b8V
    public final boolean isValid() {
        return C965990b8U.LIZ(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, this.LJIIJJI, this.LJIIL, this.LJIILIIL, this.LJIILJJIL, this.LJIILL, this.LJIILLIIL, this.LJIIZILJ);
    }

    public C1FKA(Float f, Float f2, Float f3, Float f4, Float f5, Float f6, Float f7, Float f8, Float f9, Float f10, Float f11, Float f12, Float f13, Float f14, C2309111FJy c2309111FJy, C2309111FJy c2309111FJy2, C2309111FJy c2309111FJy3, C2309111FJy c2309111FJy4, Boolean bool, Float f15) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = f4;
        this.LJ = f5;
        this.LJFF = f6;
        this.LJI = f7;
        this.LJII = f8;
        this.LJIIIIZZ = f9;
        this.LJIIIZ = f10;
        this.LJIIJ = f11;
        this.LJIIJJI = f12;
        this.LJIIL = f13;
        this.LJIILIIL = f14;
        this.LJIILJJIL = c2309111FJy;
        this.LJIILL = c2309111FJy2;
        this.LJIILLIIL = c2309111FJy3;
        this.LJIIZILJ = c2309111FJy4;
        this.LJIJ = bool;
        this.LJIJI = f15;
    }
}
