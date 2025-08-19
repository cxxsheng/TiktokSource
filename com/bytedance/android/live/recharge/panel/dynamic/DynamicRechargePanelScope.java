package com.bytedance.android.live.recharge.panel.dynamic;

import X.C21101717bA;
import X.C21152417jL;
import X.InterfaceC1530005s7;
import X.InterfaceC21081417Uz;
import com.bytedance.android.live.recharge.core.RechargeScope;
import kotlin.UninitializedPropertyAccessException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public interface DynamicRechargePanelScope extends RechargeScope {
    C21152417jL getPanelContext();

    public static final class __ScopeImpl implements DynamicRechargePanelScope, InterfaceC21081417Uz<RechargeScope> {
        public Object panelContext;
        public final RechargeScope parentScope;

        public __ScopeImpl(RechargeScope parentScope) {
            Intrinsics.checkNotNullParameter(parentScope, "parentScope");
            this.panelContext = C21101717bA.LIZ;
            this.parentScope = parentScope;
        }

        public final DynamicRechargePanelScope __buildScope() {
            if (this.panelContext == C21101717bA.LIZ) {
                throw new UninitializedPropertyAccessException("panelContext");
            }
            return this;
        }

        @Override // com.bytedance.android.live.recharge.panel.dynamic.DynamicRechargePanelScope
        public final C21152417jL getPanelContext() {
            return (C21152417jL) this.panelContext;
        }

        @Override // X.InterfaceC21081417Uz
        public final RechargeScope getParentScope() {
            return this.parentScope;
        }

        public final void setPanelContext(C21152417jL c21152417jL) {
            Intrinsics.checkNotNullParameter(c21152417jL, "<set-?>");
            this.panelContext = c21152417jL;
        }

        @Override // X.InterfaceC21081417Uz
        public /* bridge */ /* synthetic */ InterfaceC1530005s7 getParentScope() {
            return this.parentScope;
        }
    }
}
