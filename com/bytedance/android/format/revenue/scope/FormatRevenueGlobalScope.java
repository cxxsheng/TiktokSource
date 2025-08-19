package com.bytedance.android.format.revenue.scope;

import X.C21075817Sv;
import X.InterfaceC1530005s7;
import X.InterfaceC21081417Uz;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public interface FormatRevenueGlobalScope extends RevenueGlobalScope {
    public static final C21075817Sv Companion = C21075817Sv.LIZ;

    public static final class __ScopeImpl implements FormatRevenueGlobalScope, InterfaceC21081417Uz<RevenueGlobalScope> {
        public final RevenueGlobalScope parentScope;

        public __ScopeImpl(RevenueGlobalScope parentScope) {
            Intrinsics.checkNotNullParameter(parentScope, "parentScope");
            this.parentScope = parentScope;
        }

        public final FormatRevenueGlobalScope __buildScope() {
            return this;
        }

        @Override // X.InterfaceC21081417Uz
        public final RevenueGlobalScope getParentScope() {
            return this.parentScope;
        }

        @Override // X.InterfaceC21081417Uz
        public /* bridge */ /* synthetic */ InterfaceC1530005s7 getParentScope() {
            return this.parentScope;
        }
    }
}
