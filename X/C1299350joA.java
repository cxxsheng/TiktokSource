package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0joA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1299350joA {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("enable_hangout")
    public boolean LIZIZ;

    @SerializedName("use_scale_cover")
    public final boolean LIZJ;

    @SerializedName("draw_mask")
    public final boolean LIZLLL;

    @SerializedName("drag_th")
    public final float LJ;

    @SerializedName("enable_profile")
    public final boolean LJFF;

    @SerializedName("profile_sync_out")
    public final boolean LJI;

    @SerializedName("pause_when_drag")
    public final boolean LJII;

    @SerializedName("clean_when_drag")
    public final boolean LJIIIIZZ;

    @SerializedName("drag_tan_angle")
    public final float LJIIIZ;

    @SerializedName("drag_speed_magnify")
    public final float LJIIJ;

    public final Object[] LJIIIIZZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Float.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Boolean.valueOf(this.LJI), Boolean.valueOf(this.LJII), Boolean.valueOf(this.LJIIIIZZ), Float.valueOf(this.LJIIIZ), Float.valueOf(this.LJIIJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1299350joA) {
            return CheckNpe.checkEqual(((C1299350joA) obj).LJIIIIZZ(), LJIIIIZZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJIIIIZZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DetailDragExitAB$Config:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LJIIIIZZ());
    }

    public final boolean LIZ() {
        return this.LJIIIIZZ;
    }

    public final float LIZIZ() {
        return this.LJIIJ;
    }

    public final float LIZJ() {
        return this.LJIIIZ;
    }

    public final float LIZLLL() {
        return this.LJ;
    }

    public final boolean LJ() {
        return this.LIZLLL;
    }

    public final boolean LJFF() {
        return this.LIZ;
    }

    public final boolean LJI() {
        return this.LIZIZ;
    }

    public final boolean LJII() {
        return this.LJFF;
    }

    public final boolean LJIIIZ() {
        return this.LJII;
    }

    public final boolean LJIIJ() {
        return this.LJI;
    }

    public final boolean LJIIJJI() {
        return this.LIZJ;
    }

    public C1299350joA() {
        this(false, true, false, true, 0.25f, true, true, true, false, 1.5f, 1.0f);
    }

    public C1299350joA(boolean z, boolean z2, boolean z3, boolean z4, float f, boolean z5, boolean z6, boolean z7, boolean z8, float f2, float f3) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = f;
        this.LJFF = z5;
        this.LJI = z6;
        this.LJII = z7;
        this.LJIIIIZZ = z8;
        this.LJIIIZ = f2;
        this.LJIIJ = f3;
    }
}
