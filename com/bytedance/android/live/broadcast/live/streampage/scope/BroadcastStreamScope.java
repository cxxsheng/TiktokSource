package com.bytedance.android.live.broadcast.live.streampage.scope;

import X.C21101717bA;
import X.InterfaceC1452270nmo;
import X.InterfaceC1453140noD;
import X.InterfaceC1453780npF;
import X.InterfaceC1530005s7;
import X.InterfaceC21081417Uz;
import com.bytedance.android.live.broadcast.api.scope.BroadcastInLiveInstanceScope;
import kotlin.UninitializedPropertyAccessException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public interface BroadcastStreamScope extends BroadcastInLiveInstanceScope {
    InterfaceC1453140noD getStreamInstance();

    public static final class __ScopeImpl implements BroadcastStreamScope, InterfaceC21081417Uz<BroadcastInLiveInstanceScope> {
        public Object broadcastInstance;
        public Object inLiveInstance;
        public final BroadcastInLiveInstanceScope parentScope;
        public Object streamInstance;

        public __ScopeImpl(BroadcastInLiveInstanceScope parentScope) {
            Intrinsics.checkNotNullParameter(parentScope, "parentScope");
            this.streamInstance = C21101717bA.LIZ;
            this.inLiveInstance = parentScope.getInLiveInstance();
            this.broadcastInstance = parentScope.getBroadcastInstance();
            this.parentScope = parentScope;
        }

        public final BroadcastStreamScope __buildScope() {
            String str;
            Object obj = C21101717bA.LIZ;
            if (this.streamInstance == obj) {
                str = "streamInstance";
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

        @Override // com.bytedance.android.live.broadcast.api.scope.BroadcastInLiveInstanceScope
        public final InterfaceC1453780npF getInLiveInstance() {
            return (InterfaceC1453780npF) this.inLiveInstance;
        }

        @Override // X.InterfaceC21081417Uz
        public final BroadcastInLiveInstanceScope getParentScope() {
            return this.parentScope;
        }

        @Override // com.bytedance.android.live.broadcast.live.streampage.scope.BroadcastStreamScope
        public final InterfaceC1453140noD getStreamInstance() {
            return (InterfaceC1453140noD) this.streamInstance;
        }

        public final void setBroadcastInstance(InterfaceC1452270nmo interfaceC1452270nmo) {
            Intrinsics.checkNotNullParameter(interfaceC1452270nmo, "<set-?>");
            this.broadcastInstance = interfaceC1452270nmo;
        }

        public final void setInLiveInstance(InterfaceC1453780npF interfaceC1453780npF) {
            Intrinsics.checkNotNullParameter(interfaceC1453780npF, "<set-?>");
            this.inLiveInstance = interfaceC1453780npF;
        }

        public final void setStreamInstance(InterfaceC1453140noD interfaceC1453140noD) {
            Intrinsics.checkNotNullParameter(interfaceC1453140noD, "<set-?>");
            this.streamInstance = interfaceC1453140noD;
        }

        @Override // X.InterfaceC21081417Uz
        public /* bridge */ /* synthetic */ InterfaceC1530005s7 getParentScope() {
            return this.parentScope;
        }
    }
}
