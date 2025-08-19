package com.bytedance.android.live.broadcast.api.scope;

import X.C21101717bA;
import X.InterfaceC1452270nmo;
import X.InterfaceC1453780npF;
import X.InterfaceC1454150npq;
import X.InterfaceC1530005s7;
import X.InterfaceC21081417Uz;
import kotlin.UninitializedPropertyAccessException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public interface BroadcastInteractionScope extends BroadcastInLiveInstanceScope {
    InterfaceC1454150npq getBroadcastInteractionInstance();

    public static final class __ScopeImpl implements BroadcastInteractionScope, InterfaceC21081417Uz<BroadcastInLiveInstanceScope> {
        public Object broadcastInstance;
        public Object broadcastInteractionInstance;
        public Object inLiveInstance;
        public final BroadcastInLiveInstanceScope parentScope;

        public __ScopeImpl(BroadcastInLiveInstanceScope parentScope) {
            Intrinsics.checkNotNullParameter(parentScope, "parentScope");
            this.broadcastInteractionInstance = C21101717bA.LIZ;
            this.inLiveInstance = parentScope.getInLiveInstance();
            this.broadcastInstance = parentScope.getBroadcastInstance();
            this.parentScope = parentScope;
        }

        public final BroadcastInteractionScope __buildScope() {
            String str;
            Object obj = C21101717bA.LIZ;
            if (this.broadcastInteractionInstance == obj) {
                str = "broadcastInteractionInstance";
            } else if (this.inLiveInstance == obj) {
                str = "inLiveInstance";
            } else {
                if (this.broadcastInstance != obj) {
                    return this;
                }
                str = "broadcastInstance";
            }
            throw new UninitializedPropertyAccessException(str);
        }

        @Override // com.bytedance.android.live.broadcast.api.scope.BroadcastInstanceScope
        public final InterfaceC1452270nmo getBroadcastInstance() {
            return (InterfaceC1452270nmo) this.broadcastInstance;
        }

        @Override // com.bytedance.android.live.broadcast.api.scope.BroadcastInteractionScope
        public final InterfaceC1454150npq getBroadcastInteractionInstance() {
            return (InterfaceC1454150npq) this.broadcastInteractionInstance;
        }

        @Override // com.bytedance.android.live.broadcast.api.scope.BroadcastInLiveInstanceScope
        public final InterfaceC1453780npF getInLiveInstance() {
            return (InterfaceC1453780npF) this.inLiveInstance;
        }

        @Override // X.InterfaceC21081417Uz
        public final BroadcastInLiveInstanceScope getParentScope() {
            return this.parentScope;
        }

        public final void setBroadcastInstance(InterfaceC1452270nmo interfaceC1452270nmo) {
            Intrinsics.checkNotNullParameter(interfaceC1452270nmo, "<set-?>");
            this.broadcastInstance = interfaceC1452270nmo;
        }

        public final void setBroadcastInteractionInstance(InterfaceC1454150npq interfaceC1454150npq) {
            Intrinsics.checkNotNullParameter(interfaceC1454150npq, "<set-?>");
            this.broadcastInteractionInstance = interfaceC1454150npq;
        }

        public final void setInLiveInstance(InterfaceC1453780npF interfaceC1453780npF) {
            Intrinsics.checkNotNullParameter(interfaceC1453780npF, "<set-?>");
            this.inLiveInstance = interfaceC1453780npF;
        }

        @Override // X.InterfaceC21081417Uz
        public /* bridge */ /* synthetic */ InterfaceC1530005s7 getParentScope() {
            return this.parentScope;
        }
    }
}
