package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1Dgb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2266421Dgb {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("best_percent")
    public final float LIZIZ;

    @SerializedName("min_percentage")
    public final float LIZJ;

    @SerializedName("max_percentage")
    public final float LIZLLL;

    @SerializedName("danmaku_max_y")
    public final int LJ;

    @SerializedName("danmaku_padding_bottom")
    public final int LJFF;

    @SerializedName("right_view_margin_top")
    public final int LJI;

    @SerializedName("interaction_min_overlap")
    public final int LJII;

    @SerializedName("initial_interaction_height")
    public final int LJIIIIZZ;

    @SerializedName("interaction_font_diff_range")
    public final int LJIIIZ;

    @SerializedName("interaction_height_measure_count")
    public final int LJIIJ;

    @SerializedName("interaction_margin_top")
    public final int LJIIJJI;

    @SerializedName("interaction_digg_icon_padding")
    public final float LJIIL;

    @SerializedName("interaction_margin_bottom")
    public final int LJIILIIL;

    public final Object[] LJIIL() {
        return new Object[]{Integer.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI), Integer.valueOf(this.LJII), Integer.valueOf(this.LJIIIIZZ), Integer.valueOf(this.LJIIIZ), Integer.valueOf(this.LJIIJ), Integer.valueOf(this.LJIIJJI), Float.valueOf(this.LJIIL), Integer.valueOf(this.LJIILIIL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2266421Dgb) {
            return CheckNpe.checkEqual(((C2266421Dgb) obj).LJIIL(), LJIIL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJIIL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LandscapeRelativeMoveUpConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LJIIL());
    }

    public final float LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LJ;
    }

    public final int LIZJ() {
        return this.LJFF;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public final int LJ() {
        return this.LJIIIIZZ;
    }

    public final float LJFF() {
        return this.LJIIL;
    }

    public final int LJI() {
        return this.LJIIJ;
    }

    public final int LJII() {
        return this.LJIILIIL;
    }

    public final int LJIIIIZZ() {
        return this.LJIIJJI;
    }

    public final int LJIIIZ() {
        return this.LJII;
    }

    public final float LJIIJ() {
        return this.LIZLLL;
    }

    public final float LJIIJJI() {
        return this.LIZJ;
    }

    public C2266421Dgb() {
        this(0, 0.6f, 0.55f, 0.65f, 148, 8, 10, 6, 335, 5, 5, 8, 3.6f, 10);
    }

    public C2266421Dgb(int i, float f, float f2, float f3, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, float f4, int i10) {
        this.LIZ = i;
        this.LIZIZ = f;
        this.LIZJ = f2;
        this.LIZLLL = f3;
        this.LJ = i2;
        this.LJFF = i3;
        this.LJI = i4;
        this.LJII = i5;
        this.LJIIIIZZ = i6;
        this.LJIIIZ = i7;
        this.LJIIJ = i8;
        this.LJIIJJI = i9;
        this.LJIIL = f4;
        this.LJIILIIL = i10;
    }
}
