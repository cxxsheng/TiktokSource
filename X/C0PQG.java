package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0PQG, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PQG {

    @SerializedName("ntp")
    public long LIZ;

    @SerializedName("pos")
    public long LIZIZ;

    @SerializedName("br_st")
    public long LIZJ;

    @SerializedName("index")
    public long LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0PQG) {
            return CheckNpe.checkEqual(((C0PQG) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RealTimeChorusBgmSyncInfo:%s,%s,%s,%s", LIZIZ());
    }

    public final long LIZ() {
        return this.LIZ;
    }

    public final long LIZJ() {
        return this.LIZIZ;
    }

    public final long LIZLLL() {
        return this.LIZJ;
    }

    public C0PQG() {
        this(0L, 0L, 0L, 0L);
    }

    public C0PQG(long j, long j2, long j3, long j4) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
        this.LIZLLL = j4;
    }
}
