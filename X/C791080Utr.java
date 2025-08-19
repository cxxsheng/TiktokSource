package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Utr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C791080Utr {

    @SerializedName("day")
    public final long LIZ;

    @SerializedName("count")
    public long LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C791080Utr) {
            return CheckNpe.checkEqual(((C791080Utr) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DayUseCount:%s,%s", LIZJ());
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final long LIZIZ() {
        return this.LIZ;
    }

    public final void LIZLLL(long j) {
        this.LIZIZ = j;
    }

    public C791080Utr(long j, long j2) {
        this.LIZ = j;
        this.LIZIZ = j2;
    }
}
