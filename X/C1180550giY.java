package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0giY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1180550giY {

    @SerializedName("scale")
    public float LIZ;

    @SerializedName("normal_img_url")
    public String LIZIZ;

    @SerializedName("color_img_url")
    public String LIZJ;

    @SerializedName("color_selected_img_url")
    public String LIZLLL;

    @SerializedName("start_time")
    public long LJ;

    @SerializedName("end_time")
    public long LJFF;

    @SerializedName("line_color")
    public String LJI;

    @SerializedName("tab_type")
    public String LJII;

    @SerializedName("words_content")
    public String LJIIIIZZ;

    @SerializedName("exit_info")
    public C1180630gig LJIIIZ;
    public transient int LJIIJ;
    public transient boolean LJIIJJI;

    public final String toString() {
        return "TabImageInfo(scale=" + this.LIZ + ", normalImageUrl=" + this.LIZIZ + ", colorImageUrl=" + this.LIZJ + ", colorSelectedImgUrl=" + this.LIZLLL + ", startTime=" + this.LJ + ", endTime=" + this.LJFF + ", lineColor=" + this.LJI + ", tabType=" + this.LJII + ", wordsContent=" + this.LJIIIIZZ + ", exitInfo=" + this.LJIIIZ + ", enableTabImageInfo=" + this.LJIIJ + ", isFromServer=" + this.LJIIJJI + ')';
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final long LIZLLL() {
        return this.LJFF;
    }

    public final C1180630gig LJ() {
        return this.LJIIIZ;
    }

    public final String LJFF() {
        return this.LJI;
    }

    public final String LJI() {
        return this.LIZIZ;
    }

    public final float LJII() {
        return this.LIZ;
    }

    public final long LJIIIIZZ() {
        return this.LJ;
    }

    public final String LJIIIZ() {
        return this.LJII;
    }

    public final String LJIIJ() {
        return this.LJIIIIZZ;
    }

    public C1180550giY() {
        this(0.0f, null, null, null, 0L, 0L, null, "", null, null, 1, false);
    }

    public final C1180550giY LIZ() {
        C1180630gig c1180630gigLIZ;
        C1180550giY c1180550giY = new C1180550giY(0.0f, null, null, null, 0L, 0L, null, "", null, null, 1, false);
        c1180550giY.LIZ = this.LIZ;
        c1180550giY.LIZIZ = this.LIZIZ;
        c1180550giY.LIZJ = this.LIZJ;
        c1180550giY.LIZLLL = this.LIZLLL;
        c1180550giY.LJ = this.LJ;
        c1180550giY.LJFF = this.LJFF;
        c1180550giY.LJI = this.LJI;
        c1180550giY.LJII = this.LJII;
        c1180550giY.LJIIIIZZ = this.LJIIIIZZ;
        C1180630gig c1180630gig = this.LJIIIZ;
        if (c1180630gig != null) {
            c1180630gigLIZ = c1180630gig.LIZ();
        } else {
            c1180630gigLIZ = null;
        }
        c1180550giY.LJIIIZ = c1180630gigLIZ;
        c1180550giY.LJIIJ = this.LJIIJ;
        c1180550giY.LJIIJJI = this.LJIIJJI;
        return c1180550giY;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int iFloatToIntBits = Float.floatToIntBits(this.LIZ) * 31;
        String str = this.LIZIZ;
        int iHashCode6 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = (iFloatToIntBits + iHashCode) * 31;
        String str2 = this.LIZJ;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        String str3 = this.LIZLLL;
        if (str3 != null) {
            iHashCode3 = str3.hashCode();
        } else {
            iHashCode3 = 0;
        }
        long j = this.LJ;
        int i3 = (((i2 + iHashCode3) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJFF;
        int i4 = (i3 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str4 = this.LJI;
        if (str4 != null) {
            iHashCode4 = str4.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int iHashCode7 = (((i4 + iHashCode4) * 31) + this.LJII.hashCode()) * 31;
        String str5 = this.LJIIIIZZ;
        if (str5 != null) {
            iHashCode5 = str5.hashCode();
        } else {
            iHashCode5 = 0;
        }
        int i5 = (iHashCode7 + iHashCode5) * 31;
        C1180630gig c1180630gig = this.LJIIIZ;
        if (c1180630gig != null) {
            iHashCode6 = c1180630gig.hashCode();
        }
        return ((i5 + iHashCode6) * 31) + this.LJIIJ;
    }

    public final void LJIIJJI(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJII = str;
    }

    public final boolean equals(Object obj) {
        C1180550giY c1180550giY;
        if (obj == null || !(obj instanceof C1180550giY) || (c1180550giY = (C1180550giY) obj) == null || this.LIZ != c1180550giY.LIZ || !Intrinsics.areEqual(this.LIZIZ, c1180550giY.LIZIZ) || !Intrinsics.areEqual(this.LIZJ, c1180550giY.LIZJ) || !Intrinsics.areEqual(this.LIZLLL, c1180550giY.LIZLLL) || this.LJ != c1180550giY.LJ || this.LJFF != c1180550giY.LJFF || !Intrinsics.areEqual(this.LJI, c1180550giY.LJI) || !Intrinsics.areEqual(this.LJII, c1180550giY.LJII) || !Intrinsics.areEqual(this.LJIIIIZZ, c1180550giY.LJIIIIZZ) || !Intrinsics.areEqual(this.LJIIIZ, c1180550giY.LJIIIZ) || this.LJIIJ != c1180550giY.LJIIJ) {
            return false;
        }
        return true;
    }

    public C1180550giY(float f, String str, String str2, String str3, long j, long j2, String str4, String tabType, String str5, C1180630gig c1180630gig, int i, boolean z) {
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        this.LIZ = f;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = j;
        this.LJFF = j2;
        this.LJI = str4;
        this.LJII = tabType;
        this.LJIIIIZZ = str5;
        this.LJIIIZ = c1180630gig;
        this.LJIIJ = i;
        this.LJIIJJI = z;
    }
}
