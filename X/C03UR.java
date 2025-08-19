package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.03UR, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03UR {

    @SerializedName("models_count")
    public final int LIZ;

    @SerializedName("cold_launch_enable")
    public final boolean LIZIZ;

    @SerializedName("warm_launch_enable")
    public final boolean LIZJ;

    @SerializedName("dismiss_view_duration")
    public final long LIZLLL;

    @SerializedName("click_mob_old")
    public final boolean LJ;

    @SerializedName("fix_repeat")
    public final boolean LJFF;

    public final Object[] LJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C03UR) {
            return CheckNpe.checkEqual(((C03UR) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RefreshRecallExp$RefreshRecallConfig:%s,%s,%s,%s,%s,%s", LJ());
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final long LIZIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZJ() {
        return this.LJFF;
    }

    public final boolean LIZLLL() {
        return this.LIZJ;
    }

    public final boolean LJFF() {
        return this.LJ;
    }

    public final int LJI() {
        return this.LIZ;
    }

    public C03UR() {
        this(8, true, true, 6L, false, true);
    }

    public C03UR(int i, boolean z, boolean z2, long j, boolean z3, boolean z4) {
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = j;
        this.LJ = z3;
        this.LJFF = z4;
    }
}
