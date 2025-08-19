package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0d2K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1039050d2K extends AbstractC1039040d2J {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1039050d2K) {
            return CheckNpe.checkEqual(((C1039050d2K) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommentTitleEvent$ShowTitle:%s", LIZ());
    }

    public C1039050d2K(boolean z) {
        this.LIZ = z;
    }
}
