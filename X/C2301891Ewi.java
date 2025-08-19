package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1Ewi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2301891Ewi {

    @SerializedName("detail_enable")
    public final boolean LIZ;

    @SerializedName("feed_enable")
    public final boolean LIZIZ;

    @SerializedName("slide_duration")
    public final float LIZJ;

    @SerializedName("touch_slop")
    public final int LIZLLL;

    @SerializedName("min_velocity")
    public final int LJ;

    @SerializedName("fling_distance")
    public final int LJFF;

    @SerializedName("next_slide_distance")
    public final float LJI;

    @SerializedName("previous_slide_distance")
    public final float LJII;

    public final Object[] LJFF() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Float.valueOf(this.LJI), Float.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2301891Ewi) {
            return CheckNpe.checkEqual(((C2301891Ewi) obj).LJFF(), LJFF());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJFF());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ParamsConfig:%s,%s,%s,%s,%s,%s,%s,%s", LJFF());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LJFF;
    }

    public final int LIZLLL() {
        return this.LJ;
    }

    public final float LJ() {
        return this.LJI;
    }

    public final float LJI() {
        return this.LJII;
    }

    public final float LJII() {
        return this.LIZJ;
    }

    public final int LJIIIIZZ() {
        return this.LIZLLL;
    }

    public C2301891Ewi() {
        this(false, false, 300.0f, -1, -1, -1, 0.4f, 0.6f);
    }

    public C2301891Ewi(boolean z, boolean z2, float f, int i, int i2, int i3, float f2, float f3) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = f;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = i3;
        this.LJI = f2;
        this.LJII = f3;
    }
}
