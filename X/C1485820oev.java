package X;

import com.bytedance.android.live.profit.lottery.LotteryState;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oev, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1485820oev extends LotteryState {
    public final C21072517Ro LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LotteryState$Drawing:%s", this.LIZ);
    }

    public C1485820oev(C21072517Ro info) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.LIZ = info;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1485820oev)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1485820oev) obj).LIZ}, new Object[]{this.LIZ});
    }
}
