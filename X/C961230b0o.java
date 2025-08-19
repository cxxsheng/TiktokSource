package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b0o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961230b0o {

    @SerializedName("breath_enable")
    public final boolean LIZ;

    @SerializedName("breath_duration")
    public final long LIZIZ;

    @SerializedName("breath_repeat_count")
    public final int LIZJ;

    @SerializedName("breath_max_scale")
    public final float LIZLLL;

    @SerializedName("flip_over_duration")
    public final long LJ;

    @SerializedName("flip_back_time_interval")
    public final long LJFF;

    public final Object[] LJI() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Long.valueOf(this.LJ), Long.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C961230b0o) {
            return CheckNpe.checkEqual(((C961230b0o) obj).LJI(), LJI());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJI());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImFeedShareIconAnimationConfigInfo:%s,%s,%s,%s,%s,%s", LJI());
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final float LIZJ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public final long LJ() {
        return this.LJFF;
    }

    public final long LJFF() {
        return this.LJ;
    }

    public C961230b0o() {
        this(true, 1200L, 4, 1.5f, 800L, 2000L);
    }

    public C961230b0o(boolean z, long j, int i, float f, long j2, long j3) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = i;
        this.LIZLLL = f;
        this.LJ = j2;
        this.LJFF = j3;
    }
}
