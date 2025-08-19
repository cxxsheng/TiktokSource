package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.13Mk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20039913Mk {

    @SerializedName("min_quality_score_category")
    public final int LIZ;

    @SerializedName("min_resolution")
    public final int LIZIZ;

    @SerializedName("same_resolution_low_bitrate_priority")
    public final boolean LIZJ;

    @SerializedName("permit_720_down_grate_540")
    public final boolean LIZLLL;

    @SerializedName("use_sr_potential")
    public final boolean LJ;

    @SerializedName("low_sr_potential")
    public final double LJFF;

    @SerializedName("high_sr_potential")
    public final double LJI;

    @SerializedName("enable")
    public final int LJII;

    public final Object[] LJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Double.valueOf(this.LJFF), Double.valueOf(this.LJI), Integer.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20039913Mk) {
            return CheckNpe.checkEqual(((C20039913Mk) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ReduceBitrateConfig:%s,%s,%s,%s,%s,%s,%s,%s", LJ());
    }

    public final double LIZ() {
        return this.LJI;
    }

    public final double LIZIZ() {
        return this.LJFF;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public final boolean LJFF() {
        return this.LIZLLL;
    }

    public final boolean LJII() {
        return this.LIZJ;
    }

    public final boolean LJI() {
        if (this.LJII == 1) {
            return true;
        }
        return false;
    }

    public C20039913Mk() {
        this(0, OpenOptimizeTakePhotoMaxW.OPTION_W, true, true, false, 30.0d, 60.0d, 0);
    }

    public final boolean LJIIIIZZ() {
        if (this.LJ) {
            double d = this.LJFF;
            if (d > 0.0d) {
                double d2 = this.LJI;
                if (d2 > 0.0d && d2 > d) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public C20039913Mk(int i, int i2, boolean z, boolean z2, boolean z3, double d, double d2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = z3;
        this.LJFF = d;
        this.LJI = d2;
        this.LJII = i3;
    }
}
