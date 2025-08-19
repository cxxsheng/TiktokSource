package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0dV1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1056840dV1 extends AbstractC1056970dVE {
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1056840dV1) {
            return CheckNpe.checkEqual(((C1056840dV1) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommentPageEvent$OnNestLayoutHideAnimateStateChange:%s", LIZ());
    }

    public C1056840dV1(int i) {
        this.LIZ = i;
    }
}
