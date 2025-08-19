package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01FZ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01FZ {
    public final long LIZ = 0;
    public final int LIZIZ = 0;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01FZ) {
            return CheckNpe.checkEqual(((C01FZ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CloseFriendNoticeShowData:%s,%s", LIZ());
    }
}
