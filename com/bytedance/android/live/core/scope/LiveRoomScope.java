package com.bytedance.android.live.core.scope;

import X.C21101717bA;
import X.InterfaceC1530005s7;
import X.InterfaceC1935207bH;
import X.InterfaceC21081417Uz;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import kotlin.UninitializedPropertyAccessException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public interface LiveRoomScope extends RevenueGlobalScope {
    InterfaceC1935207bH getRoomInstance();

    /* loaded from: classes39.dex */
    public static final class __ScopeImpl implements LiveRoomScope, InterfaceC21081417Uz<RevenueGlobalScope> {
        public final RevenueGlobalScope parentScope;
        public Object roomInstance;

        public __ScopeImpl(RevenueGlobalScope parentScope) {
            Intrinsics.checkNotNullParameter(parentScope, "parentScope");
            this.roomInstance = C21101717bA.LIZ;
            this.parentScope = parentScope;
        }

        public final LiveRoomScope __buildScope() {
            if (this.roomInstance == C21101717bA.LIZ) {
                throw new UninitializedPropertyAccessException("roomInstance");
            }
            return this;
        }

        @Override // X.InterfaceC21081417Uz
        public final RevenueGlobalScope getParentScope() {
            return this.parentScope;
        }

        @Override // com.bytedance.android.live.core.scope.LiveRoomScope
        public final InterfaceC1935207bH getRoomInstance() {
            return (InterfaceC1935207bH) this.roomInstance;
        }

        public final void setRoomInstance(InterfaceC1935207bH interfaceC1935207bH) {
            Intrinsics.checkNotNullParameter(interfaceC1935207bH, "<set-?>");
            this.roomInstance = interfaceC1935207bH;
        }

        @Override // X.InterfaceC21081417Uz
        public /* bridge */ /* synthetic */ InterfaceC1530005s7 getParentScope() {
            return this.parentScope;
        }
    }
}
