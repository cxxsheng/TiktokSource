package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01J4, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01J4 {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01J4) {
            return CheckNpe.checkEqual(((C01J4) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChatMessageModelIsInForegroundEvent:%s", LIZ());
    }

    public C01J4(boolean z) {
        this.LIZ = z;
    }
}
