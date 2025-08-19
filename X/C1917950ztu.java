package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ztu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1917950ztu {

    @SerializedName("high")
    public final long LIZ;

    @SerializedName("medium")
    public final long LIZIZ;

    @SerializedName("poor")
    public final long LIZJ;

    @SerializedName("unknown")
    public final long LIZLLL;

    public final Object[] LIZJ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1917950ztu) {
            return CheckNpe.checkEqual(((C1917950ztu) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PoiChunkDelayStrategyExperiment$DelayTimeConfig:%s,%s,%s,%s", LIZJ());
    }

    public final long LIZ() {
        return this.LIZ;
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public final long LIZLLL() {
        return this.LIZJ;
    }

    public final long LJ() {
        return this.LIZLLL;
    }

    public C1917950ztu() {
        this(500L, 1000L, 1500L, 1500L);
    }

    public C1917950ztu(long j, long j2, long j3, long j4) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
        this.LIZLLL = j4;
    }
}
