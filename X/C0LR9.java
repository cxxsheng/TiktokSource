package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0LR9, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LR9 implements C0LRA {
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0LR9) {
            return CheckNpe.checkEqual(((C0LR9) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CenterStatusState:%s", LIZ());
    }

    public C0LR9() {
        this(-1);
    }

    public C0LR9(int i) {
        this.LIZ = i;
    }
}
