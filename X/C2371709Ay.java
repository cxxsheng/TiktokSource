package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.09Ay, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2371709Ay {

    @SerializedName("poll_interval")
    public final long LIZ;

    @SerializedName("max_waiting_time")
    public final long LIZIZ;

    @SerializedName("progress_waiting_time")
    public final long LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2371709Ay) {
            return CheckNpe.checkEqual(((C2371709Ay) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FormatPublishConfig:%s,%s,%s", LIZIZ());
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final long LIZJ() {
        return this.LIZ;
    }

    public final long LIZLLL() {
        return this.LIZJ;
    }

    public C2371709Ay() {
        this(5L, 120L, 30L);
    }

    public C2371709Ay(long j, long j2, long j3) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
    }
}
