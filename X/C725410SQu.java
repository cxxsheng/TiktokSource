package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0SQu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C725410SQu {
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C725410SQu) {
            return CheckNpe.checkEqual(((C725410SQu) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TransactionConfig:%s", LIZ());
    }

    public C725410SQu() {
        this(4);
    }

    public C725410SQu(int i) {
        this.LIZ = i;
    }
}
