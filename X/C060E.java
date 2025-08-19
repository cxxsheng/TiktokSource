package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.060E, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C060E {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("minimum_fling_velocity")
    public int LIZIZ;

    @SerializedName("fling_distance_rate")
    public final float LIZJ;

    @SerializedName("fling_animation_duration")
    public final int LIZLLL;

    @SerializedName("drag_conflict_enable")
    public boolean LJ;

    @SerializedName("rank_enable")
    public boolean LJFF;

    public final Object[] LJFF() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C060E) {
            return CheckNpe.checkEqual(((C060E) obj).LJFF(), LJFF());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJFF());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveHorizontalGestureConfig:%s,%s,%s,%s,%s,%s", LJFF());
    }

    public final boolean LIZ() {
        return this.LJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final float LIZLLL() {
        return this.LIZJ;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public final boolean LJI() {
        return this.LJFF;
    }

    public C060E() {
        this(false, 150, 2.0f, CameraPositionSearchWaitTime.DEFAULT, false, false);
    }

    public C060E(boolean z, int i, float f, int i2, boolean z2, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = f;
        this.LIZLLL = i2;
        this.LJ = z2;
        this.LJFF = z3;
    }
}
