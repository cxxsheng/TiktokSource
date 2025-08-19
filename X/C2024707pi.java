package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07pi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2024707pi {

    @SerializedName("enable_pad_optimize_phase_one")
    public boolean LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2024707pi) {
            return CheckNpe.checkEqual(((C2024707pi) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("XrtcAndroidDeviceConfig:%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public C2024707pi() {
        this(false);
    }

    public C2024707pi(boolean z) {
        this.LIZ = z;
    }
}
