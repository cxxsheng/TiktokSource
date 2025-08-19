package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ayN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959720ayN {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("monitor_use_trace")
    public final boolean LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C959720ayN) {
            return CheckNpe.checkEqual(((C959720ayN) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CloudGameTraceConfig:%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public C959720ayN() {
        this(true, true);
    }

    public C959720ayN(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
