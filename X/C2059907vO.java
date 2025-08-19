package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07vO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2059907vO {

    @SerializedName("enable")
    public int LIZ;

    @SerializedName("intercept_mills")
    public long LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2059907vO) {
            return CheckNpe.checkEqual(((C2059907vO) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NAMallStopFlingOpt$NAMallStopFlingOptConfig:%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public C2059907vO() {
        this(0, 500L);
    }

    public C2059907vO(int i, long j) {
        this.LIZ = i;
        this.LIZIZ = j;
    }
}
