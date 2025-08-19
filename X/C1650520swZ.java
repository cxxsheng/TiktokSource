package X;

import com.bytedance.android.format.revenue.scope.FormatRevenueInstanceScope;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0swZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1650520swZ implements InterfaceC1650900sxB, C07VH {
    public final FormatRevenueInstanceScope a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1650900sxB
    public final RevenueGlobalScope getScope() {
        return this.a;
    }

    public C1650520swZ(FormatRevenueInstanceScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.a = scope;
    }
}
