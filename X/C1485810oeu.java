package X;

import com.bytedance.android.live.profit.lottery.LotteryState;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oeu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1485810oeu extends LotteryState {
    public final C21072517Ro LIZ;
    public final C17S0 LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1485810oeu) {
            return CheckNpe.checkEqual(((C1485810oeu) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LotteryState$Finished:%s,%s", LIZ());
    }

    public C1485810oeu(C21072517Ro info, C17S0 finishInfo) {
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(finishInfo, "finishInfo");
        this.LIZ = info;
        this.LIZIZ = finishInfo;
    }
}
