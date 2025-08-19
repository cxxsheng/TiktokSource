package com.bytedance.android.live.revlink.link.streaminteract;

import X.C17F4;
import X.C20974716vm;
import X.C21101717bA;
import X.InterfaceC1530005s7;
import X.InterfaceC1605870rmY;
import X.InterfaceC1935207bH;
import X.InterfaceC1936107bQ;
import X.InterfaceC20878716gI;
import X.InterfaceC20896516jA;
import X.InterfaceC20901816k1;
import X.InterfaceC20923716nY;
import X.InterfaceC20961816th;
import X.InterfaceC21081417Uz;
import com.bytedance.android.live.revenue.core.scope.RevenueDataScope;
import com.bytedance.android.live.revlink.link.infra.RevLinkInfraAnchorScope;
import kotlin.UninitializedPropertyAccessException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public interface RevLinkStreamInteractScope extends RevLinkInfraAnchorScope {
    C20974716vm getContext();

    public static final class __ScopeImpl implements RevLinkStreamInteractScope, InterfaceC21081417Uz<RevLinkInfraAnchorScope> {
        public Object anchorRtcManager;
        public Object context;
        public Object dynamicLayoutClient;
        public Object linkDataScope;
        public Object linkInstanceService;
        public Object linkInternalDataSet;
        public Object linkOutManager;
        public final RevLinkInfraAnchorScope parentScope;
        public Object revLinkHostService;
        public Object revenueInstance;
        public Object revenueInstanceExt;
        public Object roomInstance;

        public __ScopeImpl(RevLinkInfraAnchorScope parentScope) {
            Intrinsics.checkNotNullParameter(parentScope, "parentScope");
            this.context = C21101717bA.LIZ;
            this.dynamicLayoutClient = parentScope.getDynamicLayoutClient();
            this.linkInternalDataSet = parentScope.getLinkInternalDataSet();
            this.linkInstanceService = parentScope.getLinkInstanceService();
            this.anchorRtcManager = parentScope.getAnchorRtcManager();
            this.linkOutManager = parentScope.getLinkOutManager();
            this.revLinkHostService = parentScope.getRevLinkHostService();
            this.linkDataScope = parentScope.getLinkDataScope();
            this.revenueInstance = parentScope.getRevenueInstance();
            this.revenueInstanceExt = parentScope.getRevenueInstanceExt();
            this.roomInstance = parentScope.getRoomInstance();
            this.parentScope = parentScope;
        }

        public final RevLinkStreamInteractScope __buildScope() {
            String str;
            Object obj = C21101717bA.LIZ;
            if (this.context == obj) {
                str = "context";
            } else if (this.dynamicLayoutClient == obj) {
                str = "dynamicLayoutClient";
            } else if (this.linkInternalDataSet == obj) {
                str = "linkInternalDataSet";
            } else if (this.linkInstanceService == obj) {
                str = "linkInstanceService";
            } else if (this.anchorRtcManager == obj) {
                str = "anchorRtcManager";
            } else if (this.linkOutManager == obj) {
                str = "linkOutManager";
            } else if (this.revLinkHostService == obj) {
                str = "revLinkHostService";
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

        @Override // com.bytedance.android.live.revlink.link.infra.RevLinkInfraAnchorScope
        public final InterfaceC20923716nY getAnchorRtcManager() {
            return (InterfaceC20923716nY) this.anchorRtcManager;
        }

        @Override // com.bytedance.android.live.revlink.link.streaminteract.RevLinkStreamInteractScope
        public final C20974716vm getContext() {
            return (C20974716vm) this.context;
        }

        @Override // com.bytedance.android.live.revlink.link.infra.RevLinkInfraAnchorScope
        public final C17F4 getDynamicLayoutClient() {
            return (C17F4) this.dynamicLayoutClient;
        }

        @Override // com.bytedance.android.live.revlink.api.scope.LinkScope
        public final RevenueDataScope getLinkDataScope() {
            return (RevenueDataScope) this.linkDataScope;
        }

        @Override // com.bytedance.android.live.revlink.link.infra.RevLinkInfraAnchorScope
        public final InterfaceC20901816k1 getLinkInstanceService() {
            return (InterfaceC20901816k1) this.linkInstanceService;
        }

        @Override // com.bytedance.android.live.revlink.link.infra.RevLinkInfraAnchorScope
        public final InterfaceC20896516jA getLinkInternalDataSet() {
            return (InterfaceC20896516jA) this.linkInternalDataSet;
        }

        @Override // com.bytedance.android.live.revlink.link.infra.RevLinkInfraAnchorScope
        public final InterfaceC20961816th getLinkOutManager() {
            return (InterfaceC20961816th) this.linkOutManager;
        }

        @Override // X.InterfaceC21081417Uz
        public final RevLinkInfraAnchorScope getParentScope() {
            return this.parentScope;
        }

        @Override // com.bytedance.android.live.revlink.link.infra.RevLinkInfraAnchorScope
        public final InterfaceC20878716gI getRevLinkHostService() {
            return (InterfaceC20878716gI) this.revLinkHostService;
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

        public final void setAnchorRtcManager(InterfaceC20923716nY interfaceC20923716nY) {
            Intrinsics.checkNotNullParameter(interfaceC20923716nY, "<set-?>");
            this.anchorRtcManager = interfaceC20923716nY;
        }

        public final void setContext(C20974716vm c20974716vm) {
            Intrinsics.checkNotNullParameter(c20974716vm, "<set-?>");
            this.context = c20974716vm;
        }

        public final void setDynamicLayoutClient(C17F4 c17f4) {
            Intrinsics.checkNotNullParameter(c17f4, "<set-?>");
            this.dynamicLayoutClient = c17f4;
        }

        public final void setLinkDataScope(RevenueDataScope revenueDataScope) {
            Intrinsics.checkNotNullParameter(revenueDataScope, "<set-?>");
            this.linkDataScope = revenueDataScope;
        }

        public final void setLinkInstanceService(InterfaceC20901816k1 interfaceC20901816k1) {
            Intrinsics.checkNotNullParameter(interfaceC20901816k1, "<set-?>");
            this.linkInstanceService = interfaceC20901816k1;
        }

        public final void setLinkInternalDataSet(InterfaceC20896516jA interfaceC20896516jA) {
            Intrinsics.checkNotNullParameter(interfaceC20896516jA, "<set-?>");
            this.linkInternalDataSet = interfaceC20896516jA;
        }

        public final void setLinkOutManager(InterfaceC20961816th interfaceC20961816th) {
            Intrinsics.checkNotNullParameter(interfaceC20961816th, "<set-?>");
            this.linkOutManager = interfaceC20961816th;
        }

        public final void setRevLinkHostService(InterfaceC20878716gI interfaceC20878716gI) {
            Intrinsics.checkNotNullParameter(interfaceC20878716gI, "<set-?>");
            this.revLinkHostService = interfaceC20878716gI;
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
