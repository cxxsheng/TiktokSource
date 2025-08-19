package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07tN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2047407tN {

    @SerializedName("type")
    public final long LIZ;

    @SerializedName("min_price")
    public final long LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2047407tN) {
            return CheckNpe.checkEqual(((C2047407tN) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Price:%s,%s", LIZIZ());
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public C2047407tN() {
        this(0L, 0L);
    }

    public C2047407tN(long j, long j2) {
        this.LIZ = j;
        this.LIZIZ = j2;
    }
}
