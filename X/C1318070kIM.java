package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0kIM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1318070kIM implements InterfaceC963620b4f {

    @SerializedName("live_time_workday")
    public final long LIZ;

    @SerializedName("fatigue_value_workday")
    public final double LIZIZ;

    @SerializedName("live_time_weekend")
    public final long LIZJ;

    @SerializedName("fatigue_value_weekend")
    public final double LIZLLL;

    @SerializedName("stop_remind_block_time")
    public final long LJ;

    @SerializedName("time_range")
    public final long LJFF;

    @SerializedName("strategy_version")
    public final long LJI;

    public final Object[] LJ() {
        return new Object[]{Long.valueOf(this.LIZ), Double.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Double.valueOf(this.LIZLLL), Long.valueOf(this.LJ), Long.valueOf(this.LJFF), Long.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1318070kIM) {
            return CheckNpe.checkEqual(((C1318070kIM) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BlockMaskThresholdAddictionStrategyV2:%s,%s,%s,%s,%s,%s,%s", LJ());
    }

    @Override // X.InterfaceC963620b4f
    public final long LIZ() {
        return this.LJ;
    }

    public final long LIZIZ() {
        return this.LJ;
    }

    public final double LIZJ() {
        return this.LIZLLL;
    }

    public final double LIZLLL() {
        return this.LIZIZ;
    }

    public final long LJFF() {
        return this.LJI;
    }

    public final long LJI() {
        return this.LJFF;
    }

    public final long LJII() {
        return this.LIZJ;
    }

    public final long LJIIIIZZ() {
        return this.LIZ;
    }

    public C1318070kIM() {
        this(Long.MIN_VALUE, Double.MIN_VALUE, Long.MIN_VALUE, Double.MIN_VALUE, Long.MIN_VALUE, 5000500L, Long.MIN_VALUE);
    }

    public final boolean LJIIIZ() {
        if (this.LIZ == Long.MIN_VALUE || this.LIZIZ == Double.MIN_VALUE || this.LIZJ == Long.MIN_VALUE || this.LIZLLL == Double.MIN_VALUE || this.LJ == Long.MIN_VALUE || this.LJI == Long.MIN_VALUE) {
            return true;
        }
        return false;
    }

    public C1318070kIM(long j, double d, long j2, double d2, long j3, long j4, long j5) {
        this.LIZ = j;
        this.LIZIZ = d;
        this.LIZJ = j2;
        this.LIZLLL = d2;
        this.LJ = j3;
        this.LJFF = j4;
        this.LJI = j5;
    }
}
