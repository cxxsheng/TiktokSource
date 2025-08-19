package X;

import com.bytedance.android.live.profit.lottery.LotteryAction;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17US, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17US extends LotteryAction {
    public final C21072517Ro LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LotteryAction$Approve:%s", this.LIZ);
    }

    public C17US(C21072517Ro info) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.LIZ = info;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17US)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C17US) obj).LIZ}, new Object[]{this.LIZ});
    }
}
