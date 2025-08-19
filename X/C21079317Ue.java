package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Ue, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21079317Ue extends AbstractC21079817Uj {
    public final C21072517Ro LIZ;

    @Override // X.AbstractC21079817Uj
    public final C21072517Ro LIZ() {
        return this.LIZ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LotteryIMDataSource$LocalLotteryEvent$LotteryFinished:%s", this.LIZ);
    }

    public C21079317Ue(C21072517Ro info) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.LIZ = info;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21079317Ue)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C21079317Ue) obj).LIZ}, new Object[]{this.LIZ});
    }
}
