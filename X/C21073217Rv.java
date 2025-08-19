package X;

import com.bytedance.android.live.profit.lottery.LotteryState;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Rv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21073217Rv extends LotteryState {
    public final C21072517Ro LIZ;
    public C17UZ LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21073217Rv) {
            return CheckNpe.checkEqual(((C21073217Rv) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LotteryState$Refresh:%s,%s", LIZ());
    }

    public C21073217Rv(C21072517Ro info, C17UZ refreshInfo) {
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(refreshInfo, "refreshInfo");
        this.LIZ = info;
        this.LIZIZ = refreshInfo;
    }
}
