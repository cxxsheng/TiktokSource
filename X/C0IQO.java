package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0IQO, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IQO {

    @SerializedName("start_time")
    public final long LIZ;

    @SerializedName("end_time")
    public final long LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0IQO) {
            return CheckNpe.checkEqual(((C0IQO) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BigAwardTaskAvailableTime:%s,%s", LIZIZ());
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final long LIZJ() {
        return this.LIZ;
    }

    public C0IQO() {
        this(0L, 0L);
    }

    public C0IQO(long j, long j2) {
        this.LIZ = j;
        this.LIZIZ = j2;
    }
}
