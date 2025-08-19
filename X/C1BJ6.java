package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1BJ6, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BJ6 {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("gc_block_config")
    public final long LIZIZ;

    @SerializedName("jit_block_config")
    public final long LIZJ;

    @SerializedName("cpu_boost_config")
    public final long LIZLLL;

    @SerializedName("gpu_boost_config")
    public final long LJ;

    public final Object[] LJFF() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1BJ6) {
            return CheckNpe.checkEqual(((C1BJ6) obj).LJFF(), LJFF());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJFF());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("C2PreviewBoostConfig:%s,%s,%s,%s,%s", LJFF());
    }

    public final long LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final long LIZJ() {
        return this.LIZIZ;
    }

    public final long LIZLLL() {
        return this.LJ;
    }

    public final long LJ() {
        return this.LIZJ;
    }

    public C1BJ6() {
        this(false, 0L, 0L, 0L, 0L);
    }

    public C1BJ6(boolean z, long j, long j2, long j3, long j4) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = j3;
        this.LJ = j4;
    }
}
