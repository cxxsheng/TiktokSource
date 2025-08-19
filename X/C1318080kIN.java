package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0kIN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1318080kIN implements InterfaceC963620b4f {

    @SerializedName("live_time_workday")
    public final long LIZ;

    @SerializedName("fatigue_value_workday")
    public final double LIZIZ;

    @SerializedName("live_time_weekend")
    public final long LIZJ;

    @SerializedName("fatigue_value_weekend")
    public final double LIZLLL;

    @SerializedName("time_range")
    public final long LJ;

    @SerializedName("stop_remind_block_time")
    public final long LJFF;

    public final Object[] LJ() {
        return new Object[]{Long.valueOf(this.LIZ), Double.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Double.valueOf(this.LIZLLL), Long.valueOf(this.LJ), Long.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1318080kIN) {
            return CheckNpe.checkEqual(((C1318080kIN) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BlockMaskThresholdAddictionStrategy:%s,%s,%s,%s,%s,%s", LJ());
    }

    @Override // X.InterfaceC963620b4f
    public final long LIZ() {
        return this.LJFF;
    }

    public final long LIZIZ() {
        return this.LJFF;
    }

    public final double LIZJ() {
        return this.LIZLLL;
    }

    public final double LIZLLL() {
        return this.LIZIZ;
    }

    public final long LJFF() {
        return this.LJ;
    }

    public final long LJI() {
        return this.LIZJ;
    }

    public final long LJII() {
        return this.LIZ;
    }

    public C1318080kIN() {
        this(Long.MIN_VALUE, Double.MIN_VALUE, Long.MIN_VALUE, Double.MIN_VALUE, 5000500L, Long.MIN_VALUE);
    }

    public final boolean LJIIIIZZ() {
        if (this.LIZ == Long.MIN_VALUE || this.LIZIZ == Double.MIN_VALUE || this.LIZJ == Long.MIN_VALUE || this.LIZLLL == Double.MIN_VALUE || this.LJFF == Long.MIN_VALUE) {
            return true;
        }
        return false;
    }

    public C1318080kIN(long j, double d, long j2, double d2, long j3, long j4) {
        this.LIZ = j;
        this.LIZIZ = d;
        this.LIZJ = j2;
        this.LIZLLL = d2;
        this.LJ = j3;
        this.LJFF = j4;
    }
}
