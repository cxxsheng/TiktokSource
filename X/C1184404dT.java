package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.04dT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1184404dT {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1184404dT) {
            return CheckNpe.checkEqual(((C1184404dT) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VoiceTalkApplyVerifyModeChangeEvent:%s", LIZ());
    }

    public C1184404dT(boolean z) {
        this.LIZ = z;
    }
}
