package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0azH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C960280azH {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C960280azH) {
            return CheckNpe.checkEqual(((C960280azH) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FormatLiveEvent$FormatLiveMuteAllVoiceEvent:%s", LIZ());
    }

    public C960280azH(boolean z) {
        this.LIZ = z;
    }
}
