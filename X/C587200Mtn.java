package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Mtn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C587200Mtn {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C587200Mtn) {
            return CheckNpe.checkEqual(((C587200Mtn) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ScrollToSectionParams:%s", LIZ());
    }

    public C587200Mtn(boolean z) {
        this.LIZ = z;
    }
}
