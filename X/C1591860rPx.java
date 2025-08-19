package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0rPx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1591860rPx {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("min_duration")
    public long LIZIZ;

    @SerializedName("loop_duration")
    public long LIZJ;

    @SerializedName("enable_alarm")
    public boolean LIZLLL;

    public final Object[] LJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1591860rPx) {
            return CheckNpe.checkEqual(((C1591860rPx) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveInteractivityMonitorConfig:%s,%s,%s,%s", LJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZLLL;
    }

    public final long LIZJ() {
        return this.LIZJ;
    }

    public final long LIZLLL() {
        return this.LIZIZ;
    }

    public C1591860rPx() {
        this(false, 6000L, 60000L, true);
    }

    public C1591860rPx(boolean z, long j, long j2, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = z2;
    }
}
