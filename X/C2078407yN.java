package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07yN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2078407yN implements InterfaceC1988607jt {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2078407yN) {
            return CheckNpe.checkEqual(((C2078407yN) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MediaInterCommentInviteAction:%s", LIZ());
    }

    public C2078407yN(boolean z) {
        this.LIZ = z;
    }
}
