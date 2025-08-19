package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UbP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C779640UbP {
    public final long LIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C779640UbP) {
            return CheckNpe.checkEqual(((C779640UbP) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SleepRemindLaterManager$SleepRemindLaterResult:%s", LIZ());
    }

    public C779640UbP(long j) {
        this.LIZ = j;
    }
}
