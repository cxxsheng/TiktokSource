package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1GMK, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GMK {

    @SerializedName("cpu")
    public final long LIZ;

    @SerializedName("gpu")
    public final long LIZIZ;

    @SerializedName("gc")
    public final long LIZJ;

    @SerializedName("cpu_async")
    public final boolean LIZLLL;

    @SerializedName("gpu_async")
    public final boolean LJ;

    @SerializedName("gc_async")
    public final boolean LJFF;

    public final Object[] LJI() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1GMK) {
            return CheckNpe.checkEqual(((C1GMK) obj).LJI(), LJI());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJI());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("JatoBoostConfig:%s,%s,%s,%s,%s,%s", LJI());
    }

    public final boolean LIZ() {
        return this.LIZLLL;
    }

    public final long LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LJFF;
    }

    public final long LIZLLL() {
        return this.LIZJ;
    }

    public final boolean LJ() {
        return this.LJ;
    }

    public final long LJFF() {
        return this.LIZIZ;
    }

    public C1GMK() {
        this(0L, 0L, 0L, false, false, false);
    }

    public final boolean LJII() {
        if (this.LIZ <= 0 && this.LIZIZ <= 0 && this.LIZJ <= 0) {
            return false;
        }
        return true;
    }

    public C1GMK(long j, long j2, long j3, boolean z, boolean z2, boolean z3) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
        this.LIZLLL = z;
        this.LJ = z2;
        this.LJFF = z3;
    }
}
