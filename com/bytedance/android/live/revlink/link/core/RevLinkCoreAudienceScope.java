package com.bytedance.android.live.revlink.link.core;

import X.C17F4;
import X.C20974816vn;
import X.C21101717bA;
import X.InterfaceC1530005s7;
import X.InterfaceC1605870rmY;
import X.InterfaceC1935207bH;
import X.InterfaceC1936107bQ;
import X.InterfaceC20896516jA;
import X.InterfaceC21081417Uz;
import com.bytedance.android.live.revenue.core.scope.RevenueDataScope;
import com.bytedance.android.live.revlink.link.infra.RevLinkInfraAudienceScope;
import kotlin.UninitializedPropertyAccessException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public interface RevLinkCoreAudienceScope extends RevLinkInfraAudienceScope {
    C20974816vn getContext();

    public static final class __ScopeImpl implements RevLinkCoreAudienceScope, InterfaceC21081417Uz<RevLinkInfraAudienceScope> {
        public Object context;
        public Object dynamicLayoutClient;
        public Object linkDataScope;
        public Object linkInternalDataSet;
        public final RevLinkInfraAudienceScope parentScope;
        public Object revenueInstance;
        public Object revenueInstanceExt;
        public Object roomInstance;

        public __ScopeImpl(RevLinkInfraAudienceScope parentScope) {
            Intrinsics.checkNotNullParameter(parentScope, "parentScope");
            this.context = C21101717bA.LIZ;
            this.linkInternalDataSet = parentScope.getLinkInternalDataSet();
            this.dynamicLayoutClient = parentScope.getDynamicLayoutClient();
            this.linkDataScope = parentScope.getLinkDataScope();
            this.revenueInstance = parentScope.getRevenueInstance();
            this.revenueInstanceExt = parentScope.getRevenueInstanceExt();
            this.roomInstance = parentScope.getRoomInstance();
            this.parentScope = parentScope;
        }

        public final RevLinkCoreAudienceScope __buildScope() {
            String str;
            Object obj = C21101717bA.LIZ;
            if (this.context == obj) {
                str = "context";
            } else if (this.linkInternalDataSet == obj) {
                str = "linkInternalDataSet";
            } else if (this.dynamicLayoutClient == obj) {
                str = "dynamicLayoutClient";
            } else if (this.linkDataScope == obj) {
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

        @Override // com.bytedance.android.live.revlink.link.core.RevLinkCoreAudienceScope
        public final C20974816vn getContext() {
            return (C20974816vn) this.context;
        }

        @Override // com.bytedance.android.live.revlink.link.infra.RevLinkInfraAudienceScope
        public final C17F4 getDynamicLayoutClient() {
            return (C17F4) this.dynamicLayoutClient;
        }

        @Override // com.bytedance.android.live.revlink.api.scope.LinkScope
        public final RevenueDataScope getLinkDataScope() {
            return (RevenueDataScope) this.linkDataScope;
        }

        @Override // com.bytedance.android.live.revlink.link.infra.RevLinkInfraAudienceScope
        public final InterfaceC20896516jA getLinkInternalDataSet() {
            return (InterfaceC20896516jA) this.linkInternalDataSet;
        }

        @Override // X.InterfaceC21081417Uz
        public final RevLinkInfraAudienceScope getParentScope() {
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

        public final void setContext(C20974816vn c20974816vn) {
            Intrinsics.checkNotNullParameter(c20974816vn, "<set-?>");
            this.context = c20974816vn;
        }

        public final void setDynamicLayoutClient(C17F4 c17f4) {
            Intrinsics.checkNotNullParameter(c17f4, "<set-?>");
            this.dynamicLayoutClient = c17f4;
        }

        public final void setLinkDataScope(RevenueDataScope revenueDataScope) {
            Intrinsics.checkNotNullParameter(revenueDataScope, "<set-?>");
            this.linkDataScope = revenueDataScope;
        }

        public final void setLinkInternalDataSet(InterfaceC20896516jA interfaceC20896516jA) {
            Intrinsics.checkNotNullParameter(interfaceC20896516jA, "<set-?>");
            this.linkInternalDataSet = interfaceC20896516jA;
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
