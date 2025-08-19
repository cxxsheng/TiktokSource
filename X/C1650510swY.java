package X;

import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revenue.core.scope.RevenueInstanceScope;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0swY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1650510swY implements InterfaceC1650900sxB, C07VH {
    public final RevenueInstanceScope a;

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

    public C1650510swY(RevenueInstanceScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.a = scope;
    }
}
