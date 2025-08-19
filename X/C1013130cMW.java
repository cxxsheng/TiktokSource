package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0cMW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1013130cMW {

    @SerializedName("enable_report")
    public final boolean LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1013130cMW) {
            return CheckNpe.checkEqual(((C1013130cMW) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PadPythiaFirstFrameExperiment$Config:%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public C1013130cMW() {
        this(true);
    }

    public C1013130cMW(boolean z) {
        this.LIZ = z;
    }
}
