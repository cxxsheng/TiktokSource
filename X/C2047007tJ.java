package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07tJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2047007tJ {

    @SerializedName("is_watching")
    public final boolean LIZ;

    @SerializedName("has_command")
    public final boolean LIZIZ;

    @SerializedName("has_follow")
    public final boolean LIZJ;

    @SerializedName("is_fansclub_member")
    public final boolean LIZLLL;

    @SerializedName("has_gift")
    public final boolean LJ;

    @SerializedName("fans_level")
    public final int LJFF;

    @SerializedName("fansclub_status_active")
    public final boolean LJI;

    @SerializedName("has_shared")
    public final boolean LJII;

    @SerializedName("has_help_wish")
    public final boolean LJIIIIZZ;

    @SerializedName("has_activated")
    public final boolean LJIIIZ;

    @SerializedName("is_subscribe_member")
    public final boolean LJIIJ;

    public final Object[] LJII() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Integer.valueOf(this.LJFF), Boolean.valueOf(this.LJI), Boolean.valueOf(this.LJII), Boolean.valueOf(this.LJIIIIZZ), Boolean.valueOf(this.LJIIIZ), Boolean.valueOf(this.LJIIJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2047007tJ) {
            return CheckNpe.checkEqual(((C2047007tJ) obj).LJII(), LJII());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJII());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MiniGameLotteryUserCondition:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LJII());
    }

    public final int LIZ() {
        return this.LJFF;
    }

    public final boolean LIZIZ() {
        return this.LJI;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZJ;
    }

    public final boolean LJ() {
        return this.LJ;
    }

    public final boolean LJFF() {
        return this.LJIIIIZZ;
    }

    public final boolean LJI() {
        return this.LJII;
    }

    public final boolean LJIIIIZZ() {
        return this.LIZLLL;
    }

    public final boolean LJIIIZ() {
        return this.LJIIJ;
    }

    public C2047007tJ() {
        this(false, false, false, false, false, 0, false, false, false, false, false);
    }

    public C2047007tJ(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = z5;
        this.LJFF = i;
        this.LJI = z6;
        this.LJII = z7;
        this.LJIIIIZZ = z8;
        this.LJIIIZ = z9;
        this.LJIIJ = z10;
    }
}
