package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Ud, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21079217Ud extends AbstractC21079817Uj {
    public final C21072517Ro LIZ;
    public final C21073517Ry LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21079217Ud) {
            return CheckNpe.checkEqual(((C21079217Ud) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LotteryIMDataSource$LocalLotteryEvent$LotteryRejected:%s,%s", LIZIZ());
    }

    @Override // X.AbstractC21079817Uj
    public final C21072517Ro LIZ() {
        return this.LIZ;
    }

    public C21079217Ud(C21072517Ro info, C21073517Ry rejectInfo) {
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(rejectInfo, "rejectInfo");
        this.LIZ = info;
        this.LIZIZ = rejectInfo;
    }
}
