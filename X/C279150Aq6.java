package X;

import com.bytedance.android.livesdkapi.coin.CoinTaskStatus;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Aq6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C279150Aq6 {
    public final String LIZ;
    public final CoinTaskStatus LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C279150Aq6) {
            return CheckNpe.checkEqual(((C279150Aq6) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EnterForTaskModel:%s,%s", LIZ());
    }

    public C279150Aq6(CoinTaskStatus coinTaskStatus) {
        Intrinsics.checkNotNullParameter(coinTaskStatus, "coinTaskStatus");
        this.LIZ = "164001";
        this.LIZIZ = coinTaskStatus;
    }
}
