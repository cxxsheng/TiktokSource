package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UPX, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UPX {
    public final boolean LIZ = true;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UPX) {
            return CheckNpe.checkEqual(((C0UPX) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PhotosStateDetailConfig:%s", LIZ());
    }
}
