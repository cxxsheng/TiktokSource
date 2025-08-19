package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1BJb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2206961BJb {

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
        if (obj instanceof C2206961BJb) {
            return CheckNpe.checkEqual(((C2206961BJb) obj).LJFF(), LJFF());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJFF());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("C2EntranceBoostConfig:%s,%s,%s,%s,%s", LJFF());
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

    public C2206961BJb() {
        this(false, 0L, 0L, 0L, 0L);
    }

    public C2206961BJb(boolean z, long j, long j2, long j3, long j4) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = j3;
        this.LJ = j4;
    }
}
