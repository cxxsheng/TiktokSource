package com.bytedance.android.live.broadcast.api.scope;

import X.InterfaceC1530005s7;
import X.InterfaceC21081417Uz;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public interface BroadcastOnlyGlobalScope extends BroadcastGlobalScope {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class __ScopeImpl implements BroadcastOnlyGlobalScope, InterfaceC21081417Uz<BroadcastGlobalScope> {
        public final BroadcastGlobalScope parentScope;

        public __ScopeImpl(BroadcastGlobalScope parentScope) {
            Intrinsics.checkNotNullParameter(parentScope, "parentScope");
            this.parentScope = parentScope;
        }

        public final BroadcastOnlyGlobalScope __buildScope() {
            return this;
        }

        @Override // X.InterfaceC21081417Uz
        public final BroadcastGlobalScope getParentScope() {
            return this.parentScope;
        }

        @Override // X.InterfaceC21081417Uz
        public /* bridge */ /* synthetic */ InterfaceC1530005s7 getParentScope() {
            return this.parentScope;
        }
    }

    public static final class Companion implements BroadcastOnlyGlobalScope {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public final /* synthetic */ BroadcastOnlyGlobalScope $$delegate_0;

        public Companion() {
            __ScopeImpl __scopeimpl = new __ScopeImpl(BroadcastGlobalScope.Companion);
            __scopeimpl.__buildScope();
            this.$$delegate_0 = __scopeimpl;
        }
    }
}
