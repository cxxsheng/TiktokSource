package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07x3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2070207x3 {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("boost_duration")
    public long LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2070207x3) {
            return CheckNpe.checkEqual(((C2070207x3) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BoostCpuConfig:%s,%s", LIZJ());
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C2070207x3() {
        this(false, 0L);
    }

    public C2070207x3(boolean z, long j) {
        this.LIZ = z;
        this.LIZIZ = j;
    }
}
