package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0326, reason: invalid class name */
/* loaded from: classes12.dex */
public final class AnonymousClass0326 {
    public final long LIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AnonymousClass0326) {
            return CheckNpe.checkEqual(((AnonymousClass0326) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LoadInfo:%s", LIZ());
    }

    public AnonymousClass0326(long j) {
        this.LIZ = j;
    }
}
