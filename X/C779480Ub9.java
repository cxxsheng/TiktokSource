package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Ub9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C779480Ub9 {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("trim_size")
    public final int LIZIZ;

    @SerializedName("trim_timeout")
    public final long LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C779480Ub9) {
            return CheckNpe.checkEqual(((C779480Ub9) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AwemePreloadMemoryOptConfig:%s,%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final long LIZLLL() {
        return this.LIZJ;
    }

    public C779480Ub9() {
        this(false, 10, 60000L);
    }

    public C779480Ub9(boolean z, int i, long j) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = j;
    }
}
