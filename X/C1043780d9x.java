package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0d9x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1043780d9x extends AbstractC1044730dBU {
    public final int LIZ;

    public C1043780d9x() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1043780d9x) {
            return CheckNpe.checkEqual(((C1043780d9x) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommentListEvent$CollapseFoldComments:%s", LIZ());
    }

    public C1043780d9x(int i) {
        this.LIZ = 0;
    }
}
