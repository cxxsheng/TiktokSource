package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.03Wt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C899603Wt {

    @SerializedName("normal_threshold")
    public final float LIZ;

    @SerializedName("strict_threshold")
    public final float LIZIZ;

    @SerializedName("power_weight")
    public final float LIZJ;

    @SerializedName("thermal_weight")
    public final float LIZLLL;

    @SerializedName("block_weight")
    public final float LJ;

    @SerializedName("java_mem_weight")
    public final float LJFF;

    @SerializedName("timeout")
    public final long LJI;

    @SerializedName("recheck_count")
    public final int LJII;

    public final Object[] LIZLLL() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Float.valueOf(this.LJ), Float.valueOf(this.LJFF), Long.valueOf(this.LJI), Integer.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C899603Wt) {
            return CheckNpe.checkEqual(((C899603Wt) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedAdPowerDowngradeSceneConfig:%s,%s,%s,%s,%s,%s,%s,%s", LIZLLL());
    }

    public final float LIZ() {
        return this.LJ;
    }

    public final float LIZIZ() {
        return this.LJFF;
    }

    public final float LIZJ() {
        return this.LIZ;
    }

    public final float LJ() {
        return this.LIZJ;
    }

    public final int LJFF() {
        return this.LJII;
    }

    public final float LJI() {
        return this.LIZIZ;
    }

    public final float LJII() {
        return this.LIZLLL;
    }

    public final long LJIIIIZZ() {
        return this.LJI;
    }

    public C899603Wt() {
        this(1.0f, 3.0f, 1.0f, 1.0f, 1.0f, 1.0f, 0L, 0);
    }

    public C899603Wt(float f, float f2, float f3, float f4, float f5, float f6, long j, int i) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = f4;
        this.LJ = f5;
        this.LJFF = f6;
        this.LJI = j;
        this.LJII = i;
    }
}
