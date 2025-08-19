package com.bytedance.android.live.profit.format;

import X.InterfaceC1530005s7;
import X.InterfaceC21081417Uz;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public interface ProfitFormatScope extends RevenueGlobalScope {

    public static final class __ScopeImpl implements ProfitFormatScope, InterfaceC21081417Uz<RevenueGlobalScope> {
        public final RevenueGlobalScope parentScope;

        public __ScopeImpl(RevenueGlobalScope parentScope) {
            Intrinsics.checkNotNullParameter(parentScope, "parentScope");
            this.parentScope = parentScope;
        }

        public final ProfitFormatScope __buildScope() {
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
