package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UPn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C776040UPn {
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C776040UPn) {
            return CheckNpe.checkEqual(((C776040UPn) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FollowingGroupSelectState:%s", LIZ());
    }

    public C776040UPn() {
        this(0);
    }

    public C776040UPn(int i) {
        this.LIZ = i;
    }
}
