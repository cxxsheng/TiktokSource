package com.bytedance.android.livesdk.gift.platform.core.scope.service;

import X.AbstractC1934707bC;
import X.C07VH;
import X.C1627510sLS;
import X.C1644030sm6;
import X.C1650630swk;
import X.C17W3;
import X.C183P;
import X.C183Q;
import X.C21234017wV;
import X.C658270Pl8;
import X.InterfaceC1487320ohL;
import X.InterfaceC1640520sgR;
import X.InterfaceC1642330sjM;
import X.InterfaceC1650900sxB;
import X.InterfaceC1650910sxC;
import X.InterfaceC1651040sxP;
import com.bytedance.android.format.revenue.scope.FormatRevenueInstanceScope;
import com.bytedance.android.livesdk.gift.platform.business.toolbar.ToolbarGiftBehavior;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.revenue.toolbar.RevToolbarButton;
import com.bytedance.android.scope.ScopeManager;
import io.reactivex.disposables.Disposable;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftScopeProviderService implements C07VH, C17W3 {
    public final InterfaceC1650900sxB a;
    public final InterfaceC1642330sjM b;
    public final InterfaceC1487320ohL c;
    public Disposable d;

    @Override // X.C17W3
    public final void onP0WidgetLoaded() {
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C17W3
    public final void onWidgetLoaded() {
    }

    @Override // X.C07VH
    public final void onStop() {
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.C17W3
    public final void LIZ() {
        Object objLJFF;
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, ToolbarGiftBehavior.class);
        } else {
            objLJFF = null;
        }
        AbstractC1934707bC abstractC1934707bC = (AbstractC1934707bC) objLJFF;
        if (abstractC1934707bC != null && !C1644030sm6.LIZJ()) {
            ((InterfaceC1640520sgR) C658270Pl8.LIZ(InterfaceC1640520sgR.class)).zt0().LIZ(RevToolbarButton.Gift, abstractC1934707bC);
        }
    }

    @Override // X.C17W3
    public final void LJIILL() {
        Object obj;
        GiftScope.__ScopeImpl __scopeimpl = new GiftScope.__ScopeImpl(this.a.getScope());
        __scopeimpl.setContext(this.b.getContext());
        __scopeimpl.setDataCenter(this.b.getDataCenter());
        __scopeimpl.setRoomContext(this.c.getRoomContext());
        __scopeimpl.__buildScope();
        Pair pairLIZ = C183P.LIZ(new ALambdaS863S0100000_32(__scopeimpl, 178));
        C1627510sLS c1627510sLS = (C1627510sLS) pairLIZ.getFirst();
        this.d = (Disposable) pairLIZ.getSecond();
        if (this.a.getScope() instanceof FormatRevenueInstanceScope) {
            obj = InterfaceC1651040sxP.class;
        } else {
            obj = InterfaceC1650910sxC.class;
        }
        c1627510sLS.getClass();
        C183Q.LIZ(obj, c1627510sLS);
        C21234017wV.LIZ(__scopeimpl);
    }

    public GiftScopeProviderService(InterfaceC1650900sxB parentScopeProvider, InterfaceC1642330sjM roomDataService, InterfaceC1487320ohL roomService) {
        Intrinsics.checkNotNullParameter(parentScopeProvider, "parentScopeProvider");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(roomService, "roomService");
        this.a = parentScopeProvider;
        this.b = roomDataService;
        this.c = roomService;
    }
}
