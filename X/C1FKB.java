package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FKB, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FKB implements InterfaceC966000b8V {

    @SerializedName("padding")
    public final Float LIZ;

    @SerializedName("icon_left_margin")
    public final Float LIZIZ;

    @SerializedName("first_icon_right_margin")
    public final Float LIZJ;

    @SerializedName("normal_icon_right_margin")
    public final Float LIZLLL;

    @SerializedName("icon_width")
    public final Float LJ;

    @SerializedName("avatar_size")
    public final Float LJFF;

    @SerializedName("font_size")
    public final Float LJI;

    @SerializedName("bottom_line_offset")
    public final Float LJII;

    @SerializedName("bottom_line_width")
    public final Float LJIIIIZZ;

    @SerializedName("bottom_line_height")
    public final Float LJIIIZ;

    @SerializedName("alien_line_ratio")
    public final Float LJIIJ;

    @SerializedName("alien_line_offset")
    public final Float LJIIJJI;

    @SerializedName("alien_line_width")
    public final Float LJIIL;

    @SerializedName("alien_line_height")
    public final Float LJIILIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1FKB)) {
            return false;
        }
        C1FKB c1fkb = (C1FKB) obj;
        return Intrinsics.areEqual((Object) this.LIZ, (Object) c1fkb.LIZ) && Intrinsics.areEqual((Object) this.LIZIZ, (Object) c1fkb.LIZIZ) && Intrinsics.areEqual((Object) this.LIZJ, (Object) c1fkb.LIZJ) && Intrinsics.areEqual((Object) this.LIZLLL, (Object) c1fkb.LIZLLL) && Intrinsics.areEqual((Object) this.LJ, (Object) c1fkb.LJ) && Intrinsics.areEqual((Object) this.LJFF, (Object) c1fkb.LJFF) && Intrinsics.areEqual((Object) this.LJI, (Object) c1fkb.LJI) && Intrinsics.areEqual((Object) this.LJII, (Object) c1fkb.LJII) && Intrinsics.areEqual((Object) this.LJIIIIZZ, (Object) c1fkb.LJIIIIZZ) && Intrinsics.areEqual((Object) this.LJIIIZ, (Object) c1fkb.LJIIIZ) && Intrinsics.areEqual((Object) this.LJIIJ, (Object) c1fkb.LJIIJ) && Intrinsics.areEqual((Object) this.LJIIJJI, (Object) c1fkb.LJIIJJI) && Intrinsics.areEqual((Object) this.LJIIL, (Object) c1fkb.LJIIL) && Intrinsics.areEqual((Object) this.LJIILIIL, (Object) c1fkb.LJIILIIL);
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
        return iHashCode13 + (f14 != null ? f14.hashCode() : 0);
    }

    public final String toString() {
        return "SegmentControlItemConfig(padding=" + this.LIZ + ", iconLeftMargin=" + this.LIZIZ + ", firstIconRightMargin=" + this.LIZJ + ", normalIconRightMargin=" + this.LIZLLL + ", iconWidth=" + this.LJ + ", avatarSize=" + this.LJFF + ", fontSize=" + this.LJI + ", bottomLineOffset=" + this.LJII + ", bottomLineWidth=" + this.LJIIIIZZ + ", bottomLineHeight=" + this.LJIIIZ + ", alienLineRatio=" + this.LJIIJ + ", alienLineOffset=" + this.LJIIJJI + ", alienLineWidth=" + this.LJIIL + ", alienLineHeight=" + this.LJIILIIL + ')';
    }

    public final Float LIZ() {
        return this.LJIILIIL;
    }

    public final Float LIZIZ() {
        return this.LJIIJJI;
    }

    public final Float LIZJ() {
        return this.LJIIL;
    }

    public final Float LIZLLL() {
        return this.LJFF;
    }

    public final Float LJ() {
        return this.LJIIIZ;
    }

    public final Float LJFF() {
        return this.LJII;
    }

    public final Float LJI() {
        return this.LJIIIIZZ;
    }

    public final Float LJII() {
        return this.LIZJ;
    }

    public final Float LJIIIIZZ() {
        return this.LJI;
    }

    public final Float LJIIIZ() {
        return this.LIZIZ;
    }

    public final Float LJIIJ() {
        return this.LJ;
    }

    public final Float LJIIJJI() {
        return this.LIZLLL;
    }

    public final Float LJIIL() {
        return this.LIZ;
    }

    public C1FKB() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    @Override // X.InterfaceC966000b8V
    public final boolean isValid() {
        return C965990b8U.LIZ(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, this.LJIIJJI, this.LJIIL, this.LJIILIIL);
    }

    public C1FKB(Float f, Float f2, Float f3, Float f4, Float f5, Float f6, Float f7, Float f8, Float f9, Float f10, Float f11, Float f12, Float f13, Float f14) {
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
    }
}
