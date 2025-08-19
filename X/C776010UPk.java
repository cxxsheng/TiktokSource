package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UPk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C776010UPk {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("cpu_time_cost_limit")
    public final long LIZIZ;

    @SerializedName("wall_time_cost_limit")
    public final long LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C776010UPk) {
            return CheckNpe.checkEqual(((C776010UPk) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RunnableMonitorConfig:%s,%s,%s", LIZJ());
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final long LIZLLL() {
        return this.LIZJ;
    }

    public C776010UPk() {
        this(false, 3L, 5L);
    }

    public C776010UPk(boolean z, long j, long j2) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = j2;
    }
}
