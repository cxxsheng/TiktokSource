package com.bytedance.android.live.broadcast.api.scope;

import X.C21101717bA;
import X.InterfaceC1452270nmo;
import X.InterfaceC1453780npF;
import X.InterfaceC1530005s7;
import X.InterfaceC21081417Uz;
import kotlin.UninitializedPropertyAccessException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public interface BroadcastInLiveInstanceScope extends BroadcastInstanceScope {
    InterfaceC1453780npF getInLiveInstance();

    public static final class __ScopeImpl implements BroadcastInLiveInstanceScope, InterfaceC21081417Uz<BroadcastInstanceScope> {
        public Object broadcastInstance;
        public Object inLiveInstance;
        public final BroadcastInstanceScope parentScope;

        public __ScopeImpl(BroadcastInstanceScope parentScope) {
            Intrinsics.checkNotNullParameter(parentScope, "parentScope");
            this.inLiveInstance = C21101717bA.LIZ;
            this.broadcastInstance = parentScope.getBroadcastInstance();
            this.parentScope = parentScope;
        }

        public final BroadcastInLiveInstanceScope __buildScope() {
            String str;
            Object obj = C21101717bA.LIZ;
            if (this.inLiveInstance == obj) {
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

        @Override // com.bytedance.android.live.broadcast.api.scope.BroadcastInLiveInstanceScope
        public final InterfaceC1453780npF getInLiveInstance() {
            return (InterfaceC1453780npF) this.inLiveInstance;
        }

        @Override // X.InterfaceC21081417Uz
        public final BroadcastInstanceScope getParentScope() {
            return this.parentScope;
        }

        public final void setBroadcastInstance(InterfaceC1452270nmo interfaceC1452270nmo) {
            Intrinsics.checkNotNullParameter(interfaceC1452270nmo, "<set-?>");
            this.broadcastInstance = interfaceC1452270nmo;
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
