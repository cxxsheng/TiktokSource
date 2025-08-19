package com.bytedance.android.format.revenue.scope;

import X.C21101717bA;
import X.InterfaceC1530005s7;
import X.InterfaceC1634720sX5;
import X.InterfaceC21081417Uz;
import kotlin.UninitializedPropertyAccessException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public interface FormatRevenueInstanceScope extends FormatRevenueGlobalScope {
    InterfaceC1634720sX5 getInstance();

    /* loaded from: classes39.dex */
    public static final class __ScopeImpl implements FormatRevenueInstanceScope, InterfaceC21081417Uz<FormatRevenueGlobalScope> {
        public Object instance;
        public final FormatRevenueGlobalScope parentScope;

        public __ScopeImpl(FormatRevenueGlobalScope parentScope) {
            Intrinsics.checkNotNullParameter(parentScope, "parentScope");
            this.instance = C21101717bA.LIZ;
            this.parentScope = parentScope;
        }

        public final FormatRevenueInstanceScope __buildScope() {
            if (this.instance == C21101717bA.LIZ) {
                throw new UninitializedPropertyAccessException("instance");
            }
            return this;
        }

        @Override // com.bytedance.android.format.revenue.scope.FormatRevenueInstanceScope
        public final InterfaceC1634720sX5 getInstance() {
            return (InterfaceC1634720sX5) this.instance;
        }

        @Override // X.InterfaceC21081417Uz
        public final FormatRevenueGlobalScope getParentScope() {
            return this.parentScope;
        }

        public final void setInstance(InterfaceC1634720sX5 interfaceC1634720sX5) {
            Intrinsics.checkNotNullParameter(interfaceC1634720sX5, "<set-?>");
            this.instance = interfaceC1634720sX5;
        }

        @Override // X.InterfaceC21081417Uz
        public /* bridge */ /* synthetic */ InterfaceC1530005s7 getParentScope() {
            return this.parentScope;
        }
    }
}
