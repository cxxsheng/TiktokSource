package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UT5, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UT5 {
    public final int LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UT5) {
            return CheckNpe.checkEqual(((C0UT5) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("WrapFriendTypeData:%s,%s", LIZ());
    }

    public C0UT5(int i, boolean z) {
        this.LIZ = i;
        this.LIZIZ = z;
    }
}
