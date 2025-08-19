package com.bytedance.android.live.multilink.external.api.core.scope;

import X.C21101717bA;
import X.InterfaceC1530005s7;
import X.InterfaceC1935207bH;
import X.InterfaceC21081417Uz;
import com.bytedance.android.live.core.scope.LiveRoomScope;
import kotlin.UninitializedPropertyAccessException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public interface MultiLinkRoomScope extends LiveRoomScope {

    public static final class __ScopeImpl implements MultiLinkRoomScope, InterfaceC21081417Uz<LiveRoomScope> {
        public final LiveRoomScope parentScope;
        public Object roomInstance;

        public __ScopeImpl(LiveRoomScope parentScope) {
            Intrinsics.checkNotNullParameter(parentScope, "parentScope");
            this.roomInstance = parentScope.getRoomInstance();
            this.parentScope = parentScope;
        }

        public final MultiLinkRoomScope __buildScope() {
            if (this.roomInstance == C21101717bA.LIZ) {
                throw new UninitializedPropertyAccessException("roomInstance");
            }
            return this;
        }

        @Override // X.InterfaceC21081417Uz
        public final LiveRoomScope getParentScope() {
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
