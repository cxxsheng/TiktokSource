package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07my, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2007707my {
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2007707my) {
            return CheckNpe.checkEqual(((C2007707my) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommentMultiPreviewDeleteEvent:%s", LIZ());
    }

    public C2007707my(int i) {
        this.LIZ = i;
    }
}
