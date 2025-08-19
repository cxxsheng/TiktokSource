package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0r3y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1578230r3y {
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1578230r3y) {
            return CheckNpe.checkEqual(((C1578230r3y) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ITextMessageListener$ExtraUnloadInfo:%s", LIZ());
    }

    public C1578230r3y(int i) {
        this.LIZ = i;
    }
}
