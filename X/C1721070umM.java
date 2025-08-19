package X;

import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0umM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1721070umM implements InterfaceC1709380uTV {
    public final InterfaceC1728110uxi a;
    public final Function2<SessionInfo, Map<String, AbstractC1855430yH4>, Boolean> b;

    public final Object[] LIZ() {
        return new Object[]{this.a, this.b};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1721070umM) {
            return CheckNpe.checkEqual(((C1721070umM) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IncentiveIcon2Config:%s,%s", LIZ());
    }

    @Override // com.ss.android.ugc.aweme.rips.DI
    public final InjectionAware getInjectionAware() {
        return this.a.LJI();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1721070umM(InterfaceC1728110uxi ripsContext, Function2<? super SessionInfo, ? super Map<String, AbstractC1855430yH4>, Boolean> shouldHideIncentive) {
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        Intrinsics.checkNotNullParameter(shouldHideIncentive, "shouldHideIncentive");
        this.a = ripsContext;
        this.b = shouldHideIncentive;
    }
}
