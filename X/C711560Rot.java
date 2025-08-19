package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rot, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C711560Rot {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final int LJI;
    public final int LJII;
    public final String LJIIIIZZ;
    public final Integer LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final boolean LJIIL;
    public final String LJIILIIL;
    public final String LJIILJJIL;
    public final String LJIILL;

    public C711560Rot() {
        this(null, null, null, null, null, 0, 0, 0, null, null, null, null, false, null, null, null, 65535);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C711560Rot)) {
            return false;
        }
        C711560Rot c711560Rot = (C711560Rot) obj;
        return Intrinsics.areEqual(this.LIZ, c711560Rot.LIZ) && Intrinsics.areEqual(this.LIZIZ, c711560Rot.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c711560Rot.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c711560Rot.LIZLLL) && Intrinsics.areEqual(this.LJ, c711560Rot.LJ) && this.LJFF == c711560Rot.LJFF && this.LJI == c711560Rot.LJI && this.LJII == c711560Rot.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c711560Rot.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c711560Rot.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c711560Rot.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c711560Rot.LJIIJJI) && this.LJIIL == c711560Rot.LJIIL && Intrinsics.areEqual(this.LJIILIIL, c711560Rot.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c711560Rot.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c711560Rot.LJIILL);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF) * 31) + this.LJI) * 31) + this.LJII) * 31;
        String str = this.LJIIIIZZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.LJIIIZ;
        int iHashCode3 = (((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31) + this.LJIIJ.hashCode()) * 31;
        String str2 = this.LJIIJJI;
        int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LJIIL ? 1231 : 1237)) * 31;
        String str3 = this.LJIILIIL;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJIILJJIL;
        return ((iHashCode5 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.LJIILL.hashCode();
    }

    public final String toString() {
        return "EffectTextMobParams(textId=" + this.LIZ + ", fontId=" + this.LIZIZ + ", fontName=" + this.LIZJ + ", textColor=" + this.LIZLLL + ", textStyle=" + this.LJ + ", isText=" + this.LJFF + ", isPicAdjust=" + this.LJI + ", isToasted=" + this.LJII + ", coverSelectedFrom=" + this.LJIIIIZZ + ", coverFrameIndex=" + this.LJIIIZ + ", titleSource=" + this.LJIIJ + ", recTitleId=" + this.LJIIJJI + ", isRecTitleBefore=" + this.LJIIL + ", titleBefore=" + this.LJIILIIL + ", titleAfter=" + this.LJIILJJIL + ", title=" + this.LJIILL + ')';
    }

    public C711560Rot(String str, String str2, String str3, String str4, String str5, int i, int i2, int i3, String str6, Integer num, String str7, String str8, boolean z, String str9, String str10, String str11, int i4) {
        String textColor = str4;
        String fontName = str3;
        String str12 = str2;
        int i5 = i2;
        int i6 = i;
        String textStyle = str5;
        Integer num2 = num;
        String str13 = str6;
        int i7 = i3;
        boolean z2 = z;
        String str14 = str8;
        String titleSource = str7;
        String str15 = str10;
        String str16 = str9;
        String str17 = (i4 & 1) != 0 ? "" : str;
        str12 = (i4 & 2) != 0 ? "" : str12;
        fontName = (i4 & 4) != 0 ? "" : fontName;
        textColor = (i4 & 8) != 0 ? "" : textColor;
        textStyle = (i4 & 16) != 0 ? "" : textStyle;
        i6 = (i4 & 32) != 0 ? 0 : i6;
        i5 = (i4 & 64) != 0 ? 0 : i5;
        i7 = (i4 & 128) != 0 ? 0 : i7;
        str13 = (i4 & 256) != 0 ? null : str13;
        num2 = (i4 & 512) != 0 ? null : num2;
        titleSource = (i4 & 1024) != 0 ? "" : titleSource;
        str14 = (i4 & 2048) != 0 ? null : str14;
        z2 = (i4 & 4096) != 0 ? false : z2;
        str16 = (i4 & 8192) != 0 ? null : str16;
        str15 = (i4 & 16384) != 0 ? null : str15;
        String title = (i4 & 32768) == 0 ? str11 : "";
        String textId = str17;
        Intrinsics.checkNotNullParameter(textId, "textId");
        String fontId = str12;
        Intrinsics.checkNotNullParameter(fontId, "fontId");
        Intrinsics.checkNotNullParameter(fontName, "fontName");
        Intrinsics.checkNotNullParameter(textColor, "textColor");
        Intrinsics.checkNotNullParameter(textStyle, "textStyle");
        Intrinsics.checkNotNullParameter(titleSource, "titleSource");
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZ = str17;
        this.LIZIZ = str12;
        this.LIZJ = fontName;
        this.LIZLLL = textColor;
        this.LJ = textStyle;
        this.LJFF = i6;
        this.LJI = i5;
        this.LJII = i7;
        this.LJIIIIZZ = str13;
        this.LJIIIZ = num2;
        this.LJIIJ = titleSource;
        this.LJIIJJI = str14;
        this.LJIIL = z2;
        this.LJIILIIL = str16;
        this.LJIILJJIL = str15;
        this.LJIILL = title;
    }
}
