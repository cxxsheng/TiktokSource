package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07qY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2029907qY {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("post_delay_ms")
    public final long LIZIZ;

    @SerializedName("gap_throttle")
    public final long LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2029907qY) {
            return CheckNpe.checkEqual(((C2029907qY) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GapWorkerSettings:%s,%s,%s", LIZIZ());
    }

    public final long LIZ() {
        return this.LIZJ;
    }

    public final long LIZJ() {
        return this.LIZIZ;
    }

    public C2029907qY() {
        this(true, 0L, 2L);
    }

    public C2029907qY(boolean z, long j, long j2) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = j2;
    }
}
