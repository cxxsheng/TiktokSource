package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.autounlock.model.IAPAutoUnlockOrderBuyResponse;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u5B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1694300u5B {
    public final String LIZ;
    public final Aweme LIZIZ;
    public final IAPAutoUnlockOrderBuyResponse LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1694300u5B) {
            return CheckNpe.checkEqual(((C1694300u5B) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OrderBuyResultData:%s,%s,%s", LIZ());
    }

    public C1694300u5B(String containerId, Aweme aweme, IAPAutoUnlockOrderBuyResponse orderBuyResponse) {
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(orderBuyResponse, "orderBuyResponse");
        this.LIZ = containerId;
        this.LIZIZ = aweme;
        this.LIZJ = orderBuyResponse;
    }
}
