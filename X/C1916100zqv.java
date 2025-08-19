package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/* renamed from: X.0zqv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1916100zqv {

    @SerializedName("times")
    public long LIZ;

    @SerializedName("total_cost")
    public long LIZIZ;

    @SerializedName("handler_timing")
    public final Map<String, C1916200zr5> LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1916100zqv) {
            return CheckNpe.checkEqual(((C1916100zqv) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ActionTimingInfoStat:%s,%s", LIZIZ());
    }

    public final Map<String, C1916200zr5> LIZ() {
        return this.LIZJ;
    }

    public final long LIZJ() {
        return this.LIZ;
    }

    public final long LIZLLL() {
        return this.LIZIZ;
    }

    public C1916100zqv() {
        this(0L, 0L);
    }

    public final void LJ(long j) {
        this.LIZ = j;
    }

    public final void LJFF(long j) {
        this.LIZIZ = j;
    }

    public C1916100zqv(long j, long j2) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = new LinkedHashMap();
    }
}
