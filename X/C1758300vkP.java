package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0vkP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1758300vkP {
    public final long LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1758300vkP) {
            return CheckNpe.checkEqual(((C1758300vkP) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedMultiMachinePresenter$ReqListParam:%s,%s", LIZ());
    }

    public C1758300vkP(long j, long j2) {
        this.LIZ = j;
        this.LIZIZ = j2;
    }
}
