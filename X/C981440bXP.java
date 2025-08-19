package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0bXP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C981440bXP {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("limit_enable")
    public final boolean LIZIZ;

    @SerializedName("limit_count_min")
    public final int LIZJ;

    @SerializedName("limit_interval_time_x")
    public final int LIZLLL;

    @SerializedName("limit_interval_count_n")
    public final int LJ;

    @SerializedName("prefetch_valid_time")
    public final long LJFF;

    public final Object[] LJFF() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Long.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C981440bXP) {
            return CheckNpe.checkEqual(((C981440bXP) obj).LJFF(), LJFF());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJFF());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GrouponFeedPrefetchConfig:%s,%s,%s,%s,%s,%s", LJFF());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LJ;
    }

    public final int LJ() {
        return this.LIZLLL;
    }

    public final long LJI() {
        return this.LJFF;
    }

    public C981440bXP() {
        this(false, false, 30, 5, 1, 35L);
    }

    public C981440bXP(boolean z, boolean z2, int i, int i2, int i3, long j) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = j;
    }
}
