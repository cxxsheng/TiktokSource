package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.094k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23547094k {
    public final boolean LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C23547094k) {
            return CheckNpe.checkEqual(((C23547094k) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedFollowLiveModel:%s,%s", LIZ());
    }

    public C23547094k(boolean z, int i) {
        this.LIZ = z;
        this.LIZIZ = i;
    }
}
