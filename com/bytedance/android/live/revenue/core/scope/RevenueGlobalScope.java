package com.bytedance.android.live.revenue.core.scope;

import X.InterfaceC1530005s7;
import X.InterfaceC21081417Uz;
import com.bytedance.android.scope.ScopeManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public interface RevenueGlobalScope extends InterfaceC1530005s7 {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class __ScopeImpl implements RevenueGlobalScope, InterfaceC21081417Uz<InterfaceC1530005s7> {
        public final InterfaceC1530005s7 parentScope;

        public __ScopeImpl(InterfaceC1530005s7 parentScope) {
            Intrinsics.checkNotNullParameter(parentScope, "parentScope");
            this.parentScope = parentScope;
        }

        public final RevenueGlobalScope __buildScope() {
            return this;
        }

        @Override // X.InterfaceC21081417Uz
        public final InterfaceC1530005s7 getParentScope() {
            return this.parentScope;
        }
    }

    public static final class Companion implements RevenueGlobalScope {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public final /* synthetic */ RevenueGlobalScope $$delegate_0;

        public Companion() {
            ScopeManager.LIZ.getClass();
            __ScopeImpl __scopeimpl = new __ScopeImpl(ScopeManager.LJ);
            __scopeimpl.__buildScope();
            this.$$delegate_0 = __scopeimpl;
        }
    }
}
