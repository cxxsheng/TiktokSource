package com.bytedance.android.live.broadcast.api.scope;

import X.C21101717bA;
import X.InterfaceC1452270nmo;
import X.InterfaceC1530005s7;
import X.InterfaceC21081417Uz;
import kotlin.UninitializedPropertyAccessException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public interface BroadcastInstanceScope extends BroadcastOnlyGlobalScope {
    InterfaceC1452270nmo getBroadcastInstance();

    public static final class __ScopeImpl implements BroadcastInstanceScope, InterfaceC21081417Uz<BroadcastOnlyGlobalScope> {
        public Object broadcastInstance;
        public final BroadcastOnlyGlobalScope parentScope;

        public __ScopeImpl(BroadcastOnlyGlobalScope parentScope) {
            Intrinsics.checkNotNullParameter(parentScope, "parentScope");
            this.broadcastInstance = C21101717bA.LIZ;
            this.parentScope = parentScope;
        }

        public final BroadcastInstanceScope __buildScope() {
            if (this.broadcastInstance == C21101717bA.LIZ) {
                throw new UninitializedPropertyAccessException("broadcastInstance");
            }
            return this;
        }

        @Override // com.bytedance.android.live.broadcast.api.scope.BroadcastInstanceScope
        public final InterfaceC1452270nmo getBroadcastInstance() {
            return (InterfaceC1452270nmo) this.broadcastInstance;
        }

        @Override // X.InterfaceC21081417Uz
        public final BroadcastOnlyGlobalScope getParentScope() {
            return this.parentScope;
        }

        public final void setBroadcastInstance(InterfaceC1452270nmo interfaceC1452270nmo) {
            Intrinsics.checkNotNullParameter(interfaceC1452270nmo, "<set-?>");
            this.broadcastInstance = interfaceC1452270nmo;
        }

        @Override // X.InterfaceC21081417Uz
        public /* bridge */ /* synthetic */ InterfaceC1530005s7 getParentScope() {
            return this.parentScope;
        }
    }
}
