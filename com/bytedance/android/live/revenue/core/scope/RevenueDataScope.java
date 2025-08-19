package com.bytedance.android.live.revenue.core.scope;

import X.C21041217Fn;
import X.C21101717bA;
import X.InterfaceC1530005s7;
import X.InterfaceC21081417Uz;
import kotlin.UninitializedPropertyAccessException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public interface RevenueDataScope extends InterfaceC1530005s7 {

    /* loaded from: classes39.dex */
    public static final class __ScopeImpl implements RevenueDataScope, InterfaceC21081417Uz<InterfaceC1530005s7> {
        public Object linkDataScopeInstance;
        public final InterfaceC1530005s7 parentScope;

        public __ScopeImpl(InterfaceC1530005s7 parentScope) {
            Intrinsics.checkNotNullParameter(parentScope, "parentScope");
            this.linkDataScopeInstance = C21101717bA.LIZ;
            this.parentScope = parentScope;
        }

        public final RevenueDataScope __buildScope() {
            if (this.linkDataScopeInstance == C21101717bA.LIZ) {
                throw new UninitializedPropertyAccessException("linkDataScopeInstance");
            }
            return this;
        }

        @Override // com.bytedance.android.live.revenue.core.scope.RevenueDataScope
        public final C21041217Fn getLinkDataScopeInstance() {
            return (C21041217Fn) this.linkDataScopeInstance;
        }

        @Override // X.InterfaceC21081417Uz
        public final InterfaceC1530005s7 getParentScope() {
            return this.parentScope;
        }

        public final void setLinkDataScopeInstance(C21041217Fn c21041217Fn) {
            Intrinsics.checkNotNullParameter(c21041217Fn, "<set-?>");
            this.linkDataScopeInstance = c21041217Fn;
        }
    }

    C21041217Fn getLinkDataScopeInstance();
}
