package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0URn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C776560URn {
    public float LIZ;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C776560URn) {
            return CheckNpe.checkEqual(((C776560URn) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VoiceWaveAnimView$Bar:%s", LIZ());
    }

    public C776560URn(float f) {
        this.LIZ = f;
    }
}
