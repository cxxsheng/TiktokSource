package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UPT, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UPT {
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UPT) {
            return CheckNpe.checkEqual(((C0UPT) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DidLoadFinishMethod$Event:%s", LIZ());
    }

    public C0UPT() {
        this(0);
    }

    public C0UPT(int i) {
        this.LIZ = i;
    }
}
