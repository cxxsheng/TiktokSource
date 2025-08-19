package com.bytedance.android.live.revenue.core.scope;

import X.C21101717bA;
import X.InterfaceC1530005s7;
import X.InterfaceC1935207bH;
import X.InterfaceC1936107bQ;
import X.InterfaceC21081417Uz;
import com.bytedance.android.live.core.scope.LiveRoomScope;
import kotlin.UninitializedPropertyAccessException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public interface RevenueInstanceScopeExt extends LiveRoomScope {
    InterfaceC1936107bQ getRevenueInstanceExt();

    /* loaded from: classes39.dex */
    public static final class __ScopeImpl implements RevenueInstanceScopeExt, InterfaceC21081417Uz<LiveRoomScope> {
        public final LiveRoomScope parentScope;
        public Object revenueInstanceExt;
        public Object roomInstance;

        public __ScopeImpl(LiveRoomScope parentScope) {
            Intrinsics.checkNotNullParameter(parentScope, "parentScope");
            this.revenueInstanceExt = C21101717bA.LIZ;
            this.roomInstance = parentScope.getRoomInstance();
            this.parentScope = parentScope;
        }

        public final RevenueInstanceScopeExt __buildScope() {
            String str;
            Object obj = C21101717bA.LIZ;
            if (this.revenueInstanceExt == obj) {
                str = "revenueInstanceExt";
            } else {
                if (this.roomInstance != obj) {
                    return this;
                }
                str = "roomInstance";
            }
            throw new UninitializedPropertyAccessException(str);
        }

        @Override // X.InterfaceC21081417Uz
        public final LiveRoomScope getParentScope() {
            return this.parentScope;
        }

        @Override // com.bytedance.android.live.revenue.core.scope.RevenueInstanceScopeExt
        public final InterfaceC1936107bQ getRevenueInstanceExt() {
            return (InterfaceC1936107bQ) this.revenueInstanceExt;
        }

        @Override // com.bytedance.android.live.core.scope.LiveRoomScope
        public final InterfaceC1935207bH getRoomInstance() {
            return (InterfaceC1935207bH) this.roomInstance;
        }

        public final void setRevenueInstanceExt(InterfaceC1936107bQ interfaceC1936107bQ) {
            Intrinsics.checkNotNullParameter(interfaceC1936107bQ, "<set-?>");
            this.revenueInstanceExt = interfaceC1936107bQ;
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
