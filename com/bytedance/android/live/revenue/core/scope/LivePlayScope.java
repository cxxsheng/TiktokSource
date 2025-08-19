package com.bytedance.android.live.revenue.core.scope;

import X.C20897116jG;
import X.C21101717bA;
import X.InterfaceC1530005s7;
import X.InterfaceC21081417Uz;
import kotlin.UninitializedPropertyAccessException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public interface LivePlayScope extends InterfaceC1530005s7 {

    /* loaded from: classes39.dex */
    public static final class __ScopeImpl implements LivePlayScope, InterfaceC21081417Uz<InterfaceC1530005s7> {
        public Object livePlayScopeInstance;
        public final InterfaceC1530005s7 parentScope;

        public __ScopeImpl(InterfaceC1530005s7 parentScope) {
            Intrinsics.checkNotNullParameter(parentScope, "parentScope");
            this.livePlayScopeInstance = C21101717bA.LIZ;
            this.parentScope = parentScope;
        }

        public final LivePlayScope __buildScope() {
            if (this.livePlayScopeInstance == C21101717bA.LIZ) {
                throw new UninitializedPropertyAccessException("livePlayScopeInstance");
            }
            return this;
        }

        @Override // com.bytedance.android.live.revenue.core.scope.LivePlayScope
        public final C20897116jG getLivePlayScopeInstance() {
            return (C20897116jG) this.livePlayScopeInstance;
        }

        @Override // X.InterfaceC21081417Uz
        public final InterfaceC1530005s7 getParentScope() {
            return this.parentScope;
        }

        public final void setLivePlayScopeInstance(C20897116jG c20897116jG) {
            Intrinsics.checkNotNullParameter(c20897116jG, "<set-?>");
            this.livePlayScopeInstance = c20897116jG;
        }
    }

    C20897116jG getLivePlayScopeInstance();
}
