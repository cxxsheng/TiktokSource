package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.04dK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1183504dK {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("count")
    public final long LIZIZ;

    @SerializedName("time_diff")
    public final long LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1183504dK) {
            return CheckNpe.checkEqual(((C1183504dK) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DynamicAggregateALogConfig:%s,%s,%s", LIZ());
    }

    public C1183504dK() {
        this(true, 30L, 5000L);
    }

    public C1183504dK(boolean z, long j, long j2) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = j2;
    }
}
