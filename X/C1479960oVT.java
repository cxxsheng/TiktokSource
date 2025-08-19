package X;

import com.bytedance.android.live.profit.lottery.LotteryAction;
import com.bytedance.android.live.profit.lottery.LotteryState;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oVT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1479960oVT {
    public final LotteryState LIZ;
    public final LotteryAction LIZIZ;
    public final LotteryState LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1479960oVT) {
            return CheckNpe.checkEqual(((C1479960oVT) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StateChangeEvent:%s,%s,%s", LIZ());
    }

    public C1479960oVT(LotteryState from, LotteryAction action, LotteryState to) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(to, "to");
        this.LIZ = from;
        this.LIZIZ = action;
        this.LIZJ = to;
    }
}
