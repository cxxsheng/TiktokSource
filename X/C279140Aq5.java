package X;

import com.bytedance.android.livelite.param.CoinTaskStatus;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Aq5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C279140Aq5 {
    public final String LIZ;
    public final CoinTaskStatus LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C279140Aq5) {
            return CheckNpe.checkEqual(((C279140Aq5) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EnterForTaskModel:%s,%s", LIZ());
    }

    public C279140Aq5(CoinTaskStatus coinTaskStatus) {
        Intrinsics.checkNotNullParameter(coinTaskStatus, "coinTaskStatus");
        this.LIZ = "164001";
        this.LIZIZ = coinTaskStatus;
    }
}
