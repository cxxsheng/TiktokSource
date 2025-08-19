package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01Gn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C347801Gn {
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C347801Gn) {
            return CheckNpe.checkEqual(((C347801Gn) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CloseFriendsUnreadRefreshEvent:%s", LIZ());
    }

    public C347801Gn() {
        this(0);
    }

    public C347801Gn(int i) {
        this.LIZ = i;
    }
}
