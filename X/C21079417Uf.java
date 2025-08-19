package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Uf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21079417Uf extends AbstractC21079817Uj {
    public final C21072517Ro LIZ;

    @Override // X.AbstractC21079817Uj
    public final C21072517Ro LIZ() {
        return this.LIZ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LotteryIMDataSource$LocalLotteryEvent$LotteryOngoing:%s", this.LIZ);
    }

    public C21079417Uf(C21072517Ro info) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.LIZ = info;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21079417Uf)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C21079417Uf) obj).LIZ}, new Object[]{this.LIZ});
    }
}
