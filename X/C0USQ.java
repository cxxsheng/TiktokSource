package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0USQ, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0USQ {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0USQ) {
            return CheckNpe.checkEqual(((C0USQ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FormatLiveEvent$FormatLiveInterruptSEIVoiceEvent:%s", LIZ());
    }

    public C0USQ(boolean z) {
        this.LIZ = z;
    }
}
