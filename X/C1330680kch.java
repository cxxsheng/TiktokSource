package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0kch, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1330680kch {
    public boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1330680kch) {
            return CheckNpe.checkEqual(((C1330680kch) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChallengeRecordManager$State:%s", LIZ());
    }

    public C1330680kch() {
        this(true);
    }

    public C1330680kch(boolean z) {
        this.LIZ = z;
    }
}
