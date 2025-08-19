package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b1m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961830b1m implements InterfaceC374110Ees {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C961830b1m) {
            return CheckNpe.checkEqual(((C961830b1m) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommentWaterMarkUIState:%s", LIZ());
    }

    public C961830b1m(boolean z) {
        this.LIZ = z;
    }
}
