package X;

import com.bytedance.android.live.profit.lottery.LotteryAction;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17UQ, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17UQ extends LotteryAction {
    public final C17S0 LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LotteryAction$Finish:%s", this.LIZ);
    }

    public C17UQ(C17S0 finishInfo) {
        Intrinsics.checkNotNullParameter(finishInfo, "finishInfo");
        this.LIZ = finishInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17UQ)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C17UQ) obj).LIZ}, new Object[]{this.LIZ});
    }
}
