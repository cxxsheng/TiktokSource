package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07yM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2078307yM implements InterfaceC1988307jq {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2078307yM) {
            return CheckNpe.checkEqual(((C2078307yM) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InterCommentInviteAction:%s", LIZ());
    }

    public C2078307yM(boolean z) {
        this.LIZ = z;
    }
}
