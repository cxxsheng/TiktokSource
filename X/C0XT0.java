package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XT0, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XT0 {
    public final boolean LIZ;
    public final String LIZIZ;
    public final C852660XQf LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0XT0) {
            return CheckNpe.checkEqual(((C0XT0) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HomeSyncMsgLog:%s,%s,%s", LIZ());
    }

    public C0XT0(boolean z, String cause, C852660XQf syncMsg) {
        Intrinsics.checkNotNullParameter(cause, "cause");
        Intrinsics.checkNotNullParameter(syncMsg, "syncMsg");
        this.LIZ = z;
        this.LIZIZ = cause;
        this.LIZJ = syncMsg;
    }
}
