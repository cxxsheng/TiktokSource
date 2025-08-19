package X;

import com.bytedance.android.live.profit.lottery.LotteryAction;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17UP, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17UP extends LotteryAction {
    public final C17UZ LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LotteryAction$Refresh:%s", this.LIZ);
    }

    public C17UP(C17UZ refreshInfo) {
        Intrinsics.checkNotNullParameter(refreshInfo, "refreshInfo");
        this.LIZ = refreshInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17UP)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C17UP) obj).LIZ}, new Object[]{this.LIZ});
    }
}
