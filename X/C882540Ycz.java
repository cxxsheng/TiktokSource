package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Ycz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C882540Ycz {

    @SerializedName("video_preload_strategy")
    public int LIZ;

    @SerializedName("video_preload_count")
    public int LIZIZ;

    @SerializedName("preload_size")
    public long LIZJ;

    @SerializedName("enable_dynamic_size")
    public boolean LIZLLL;

    @SerializedName("enable_preload_in_valley_period")
    public boolean LJ;

    @SerializedName("enable_dynamic_size_for_first_video")
    public boolean LJFF;

    @SerializedName("preload_size_for_first_video")
    public long LJI;

    @SerializedName("enable_preload_in_valley_period_for_first_video")
    public boolean LJII;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Long.valueOf(this.LJI), Boolean.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C882540Ycz) {
            return CheckNpe.checkEqual(((C882540Ycz) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VideoPreloadConfig:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final boolean LIZIZ() {
        return this.LJ;
    }

    public final boolean LIZJ() {
        return this.LJII;
    }

    public final long LIZLLL() {
        return this.LIZJ;
    }

    public final long LJ() {
        return this.LJI;
    }

    public final boolean LJFF() {
        return this.LIZLLL;
    }

    public final boolean LJI() {
        return this.LJFF;
    }

    public final int LJII() {
        return this.LIZIZ;
    }

    public final int LJIIIIZZ() {
        return this.LIZ;
    }

    public C882540Ycz() {
        this(0, 1, 650L, false, false, false, 650L, false);
    }

    public C882540Ycz(int i, int i2, long j, boolean z, boolean z2, boolean z3, long j2, boolean z4) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = j;
        this.LIZLLL = z;
        this.LJ = z2;
        this.LJFF = z3;
        this.LJI = j2;
        this.LJII = z4;
    }
}
