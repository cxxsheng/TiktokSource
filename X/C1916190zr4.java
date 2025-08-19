package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0zr4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1916190zr4 {

    @SerializedName("count")
    public long LIZ;

    @SerializedName("cost")
    public long LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1916190zr4) {
            return CheckNpe.checkEqual(((C1916190zr4) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ActionHandlerTimingInfoStat:%s,%s", LIZJ());
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final long LIZIZ() {
        return this.LIZ;
    }

    public C1916190zr4() {
        this(0L, 0L);
    }

    public final void LIZLLL(long j) {
        this.LIZIZ = j;
    }

    public final void LJ(long j) {
        this.LIZ = j;
    }

    public C1916190zr4(long j, long j2) {
        this.LIZ = j;
        this.LIZIZ = j2;
    }
}
