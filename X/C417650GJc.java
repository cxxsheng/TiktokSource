package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0GJc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C417650GJc {

    @SerializedName("start_delay")
    public final long LIZ;

    @SerializedName("total_duration")
    public final long LIZIZ;

    @SerializedName("query_period")
    public final long LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C417650GJc) {
            return CheckNpe.checkEqual(((C417650GJc) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AIGCPrefetchTimeConfig:%s,%s,%s", LIZ());
    }

    public final long LIZIZ() {
        return this.LIZJ;
    }

    public final long LIZJ() {
        return this.LIZ;
    }

    public final long LIZLLL() {
        return this.LIZIZ;
    }

    public C417650GJc() {
        this(1000L, 5000L, 2000L);
    }

    public C417650GJc(long j, long j2, long j3) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
    }
}
