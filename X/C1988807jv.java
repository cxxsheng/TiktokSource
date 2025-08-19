package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07jv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1988807jv {

    @SerializedName("enable_java_oom")
    public final boolean LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1988807jv) {
            return CheckNpe.checkEqual(((C1988807jv) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SweepCrashConfig:%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public C1988807jv() {
        this(false);
    }

    public C1988807jv(boolean z) {
        this.LIZ = z;
    }
}
