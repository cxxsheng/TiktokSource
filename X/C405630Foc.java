package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Foc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C405630Foc {
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C405630Foc) {
            return CheckNpe.checkEqual(((C405630Foc) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FollowStatusChangeEvent:%s", LIZ());
    }

    public C405630Foc(int i) {
        this.LIZ = i;
    }
}
