package com.bytedance.android.live.revlink.api.scope;

import X.C21101717bA;
import X.InterfaceC1530005s7;
import X.InterfaceC1605870rmY;
import X.InterfaceC1935207bH;
import X.InterfaceC1936107bQ;
import X.InterfaceC21081417Uz;
import com.bytedance.android.live.revenue.core.scope.RevenueDataScope;
import com.bytedance.android.live.revenue.core.scope.RevenueInstanceScope;
import kotlin.UninitializedPropertyAccessException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public interface LinkScope extends RevenueInstanceScope {
    RevenueDataScope getLinkDataScope();

    public static final class __ScopeImpl implements LinkScope, InterfaceC21081417Uz<RevenueInstanceScope> {
        public Object linkDataScope;
        public final RevenueInstanceScope parentScope;
        public Object revenueInstance;
        public Object revenueInstanceExt;
        public Object roomInstance;

        public __ScopeImpl(RevenueInstanceScope parentScope) {
            Intrinsics.checkNotNullParameter(parentScope, "parentScope");
            this.linkDataScope = C21101717bA.LIZ;
            this.revenueInstance = parentScope.getRevenueInstance();
            this.revenueInstanceExt = parentScope.getRevenueInstanceExt();
            this.roomInstance = parentScope.getRoomInstance();
            this.parentScope = parentScope;
        }

        public final LinkScope __buildScope() {
            String str;
            Object obj = C21101717bA.LIZ;
            if (this.linkDataScope == obj) {
                str = "linkDataScope";
            } else if (this.revenueInstance == obj) {
                str = "revenueInstance";
            } else if (this.revenueInstanceExt == obj) {
                str = "revenueInstanceExt";
            } else {
                if (this.roomInstance != obj) {
                    return this;
                }
                str = "roomInstance";
            }
            throw new UninitializedPropertyAccessException(str);
        }

        @Override // com.bytedance.android.live.revlink.api.scope.LinkScope
        public final RevenueDataScope getLinkDataScope() {
            return (RevenueDataScope) this.linkDataScope;
        }

        @Override // X.InterfaceC21081417Uz
        public final RevenueInstanceScope getParentScope() {
            return this.parentScope;
        }

        @Override // com.bytedance.android.live.revenue.core.scope.RevenueInstanceScope
        public final InterfaceC1605870rmY getRevenueInstance() {
            return (InterfaceC1605870rmY) this.revenueInstance;
        }

        @Override // com.bytedance.android.live.revenue.core.scope.RevenueInstanceScopeExt
        public final InterfaceC1936107bQ getRevenueInstanceExt() {
            return (InterfaceC1936107bQ) this.revenueInstanceExt;
        }

        @Override // com.bytedance.android.live.core.scope.LiveRoomScope
        public final InterfaceC1935207bH getRoomInstance() {
            return (InterfaceC1935207bH) this.roomInstance;
        }

        public final void setLinkDataScope(RevenueDataScope revenueDataScope) {
            Intrinsics.checkNotNullParameter(revenueDataScope, "<set-?>");
            this.linkDataScope = revenueDataScope;
        }

        public final void setRevenueInstance(InterfaceC1605870rmY interfaceC1605870rmY) {
            Intrinsics.checkNotNullParameter(interfaceC1605870rmY, "<set-?>");
            this.revenueInstance = interfaceC1605870rmY;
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
