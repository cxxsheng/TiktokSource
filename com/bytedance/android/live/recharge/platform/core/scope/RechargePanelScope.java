package com.bytedance.android.live.recharge.platform.core.scope;

import X.C21101717bA;
import X.InterfaceC1530005s7;
import X.InterfaceC21081417Uz;
import X.InterfaceC21157517kA;
import com.bytedance.android.live.recharge.core.RechargeScope;
import kotlin.UninitializedPropertyAccessException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public interface RechargePanelScope extends RechargeScope {
    InterfaceC21157517kA getPanelContext();

    public static final class __ScopeImpl implements RechargePanelScope, InterfaceC21081417Uz<RechargeScope> {
        public Object panelContext;
        public final RechargeScope parentScope;

        public __ScopeImpl(RechargeScope parentScope) {
            Intrinsics.checkNotNullParameter(parentScope, "parentScope");
            this.panelContext = C21101717bA.LIZ;
            this.parentScope = parentScope;
        }

        public final RechargePanelScope __buildScope() {
            if (this.panelContext == C21101717bA.LIZ) {
                throw new UninitializedPropertyAccessException("panelContext");
            }
            return this;
        }

        @Override // com.bytedance.android.live.recharge.platform.core.scope.RechargePanelScope
        public final InterfaceC21157517kA getPanelContext() {
            return (InterfaceC21157517kA) this.panelContext;
        }

        @Override // X.InterfaceC21081417Uz
        public final RechargeScope getParentScope() {
            return this.parentScope;
        }

        public final void setPanelContext(InterfaceC21157517kA interfaceC21157517kA) {
            Intrinsics.checkNotNullParameter(interfaceC21157517kA, "<set-?>");
            this.panelContext = interfaceC21157517kA;
        }

        @Override // X.InterfaceC21081417Uz
        public /* bridge */ /* synthetic */ InterfaceC1530005s7 getParentScope() {
            return this.parentScope;
        }
    }
}
