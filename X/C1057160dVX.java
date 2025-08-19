package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0dVX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1057160dVX extends AbstractC1056970dVE {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1057160dVX) {
            return CheckNpe.checkEqual(((C1057160dVX) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommentPageEvent$ExitPanel:%s", LIZ());
    }

    public C1057160dVX(boolean z) {
        this.LIZ = z;
    }
}
