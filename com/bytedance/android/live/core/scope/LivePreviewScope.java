package com.bytedance.android.live.core.scope;

import X.C0ZT2;
import X.C21101717bA;
import X.InterfaceC1530005s7;
import X.InterfaceC21081417Uz;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import kotlin.UninitializedPropertyAccessException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public interface LivePreviewScope extends RevenueGlobalScope {
    C0ZT2 getPreviewDependencyResolver();

    /* loaded from: classes39.dex */
    public static final class __ScopeImpl implements LivePreviewScope, InterfaceC21081417Uz<RevenueGlobalScope> {
        public final RevenueGlobalScope parentScope;
        public Object previewDependencyResolver;

        public __ScopeImpl(RevenueGlobalScope parentScope) {
            Intrinsics.checkNotNullParameter(parentScope, "parentScope");
            this.previewDependencyResolver = C21101717bA.LIZ;
            this.parentScope = parentScope;
        }

        public final LivePreviewScope __buildScope() {
            if (this.previewDependencyResolver == C21101717bA.LIZ) {
                throw new UninitializedPropertyAccessException("previewDependencyResolver");
            }
            return this;
        }

        @Override // X.InterfaceC21081417Uz
        public final RevenueGlobalScope getParentScope() {
            return this.parentScope;
        }

        @Override // com.bytedance.android.live.core.scope.LivePreviewScope
        public final C0ZT2 getPreviewDependencyResolver() {
            return (C0ZT2) this.previewDependencyResolver;
        }

        public final void setPreviewDependencyResolver(C0ZT2 c0zt2) {
            Intrinsics.checkNotNullParameter(c0zt2, "<set-?>");
            this.previewDependencyResolver = c0zt2;
        }

        @Override // X.InterfaceC21081417Uz
        public /* bridge */ /* synthetic */ InterfaceC1530005s7 getParentScope() {
            return this.parentScope;
        }
    }
}
