package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel;

import X.AbstractC21113517d4;
import X.AbstractC21117617dj;
import X.C07VH;
import X.C1643770slg;
import X.C1645770sou;
import X.C1651970syu;
import X.C21102717bK;
import X.C21108117cC;
import X.C21108617cH;
import X.C21108717cI;
import X.C21109317cO;
import X.InterfaceC1643320skx;
import X.InterfaceC21107317c4;
import X.InterfaceC21117017dd;
import X.InterfaceC289520BGh;
import com.bytedance.android.anya.BaseMVIDataStore;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.livesdk.gift.model.IGiftTopic;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftMVICarnivalDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftTopicDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftPanelState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTabViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopActivityState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.ALambdaS608S0200000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GIftMVIActivityViewModel extends AbstractC21113517d4<GiftTopViewState, GiftTopActivityState, GiftAction> implements C07VH, InterfaceC21107317c4<GiftTopActivityState, GiftAction> {
    public final InterfaceC1643320skx u;
    public final GiftMVICarnivalDataStore v;
    public final GiftTopicDataStore w;
    public final C1645770sou x;
    public GiftTabViewState y;
    public Pair<Long, ? extends IGiftTopic> z;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final Set<BaseMVIDataStore<?>> LJIIIIZZ() {
        return SetsKt__SetsJVMKt.setOf(this.w);
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final MVIState LJII(C1651970syu c1651970syu) {
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        return new GiftTopActivityState();
    }

    @Override // X.InterfaceC21107017c1
    public final void LIZ(C21108617cH<GiftTopViewState, GiftAction> c21108617cH) {
        Intrinsics.checkNotNullParameter(c21108617cH, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(93);
        ((ArrayList) c21108617cH.LIZ).add(new C21108717cI(this, aFLambdaS458S0000000_43, GiftAction.class));
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJJIIJ(C21109317cO c21109317cO, MVIState mVIState) {
        GiftTopActivityState state = (GiftTopActivityState) mVIState;
        Intrinsics.checkNotNullParameter(c21109317cO, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        c21109317cO.LJ(this.w.LJIILIIL(), new ALambdaS608S0200000_32(this, state, 28));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJJI(C21102717bK c21102717bK, MVIState mVIState, InterfaceC289520BGh action) {
        GiftTopActivityState state = (GiftTopActivityState) mVIState;
        Intrinsics.checkNotNullParameter(c21102717bK, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(action, "action");
        C21108117cC c21108117cCLIZ = c21102717bK.LIZ();
        Object obj = 0;
        InterfaceC21117017dd interfaceC21117017dd = (InterfaceC21117017dd) c21108117cCLIZ.LIZIZ(c21108117cCLIZ.LIZJ(GiftPanelState.class), AFLambdaS402S0000000_43.get$arr$(141)).LIZ.invoke();
        if (interfaceC21117017dd != null) {
            AbstractC21117617dj abstractC21117617dj = (AbstractC21117617dj) interfaceC21117017dd;
            try {
                Object objLIZJ = ((AbstractC21117617dj) interfaceC21117017dd).LIZJ();
                int i = ((AbstractC21117617dj) interfaceC21117017dd).c;
                Object obj2 = ((LinkedHashMap) c21102717bK.LIZLLL).get(interfaceC21117017dd);
                if (obj2 != null) {
                    obj = obj2;
                }
                if (i > ((Number) obj).intValue()) {
                    GiftTabViewState giftTabViewState = (GiftTabViewState) objLIZJ;
                    this.y = giftTabViewState;
                    C1651970syu<STATE> c1651970syu = c21102717bK.LJI;
                    LJJIJIL(c1651970syu, giftTabViewState, state, this.z);
                }
            } finally {
                c21102717bK.LIZJ.put(interfaceC21117017dd, Integer.valueOf(abstractC21117617dj.c));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x009f A[PHI: r4
      0x009f: PHI (r4v3 java.lang.String) = (r4v0 java.lang.String), (r4v4 java.lang.String) binds: [B:30:0x009d, B:28:0x009a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a5 A[PHI: r4
      0x00a5: PHI (r4v2 java.lang.String) = (r4v0 java.lang.String), (r4v3 java.lang.String) binds: [B:30:0x009d, B:32:0x00a3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d7  */
    @Override // com.bytedance.android.anya.BaseMVIViewModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJII(X.C1651970syu r8, com.bytedance.android.anya.MVIState r9, X.InterfaceC289520BGh r10) {
        /*
            r7 = this;
            com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopActivityState r9 = (com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopActivityState) r9
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "state"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "action"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            boolean r0 = r10 instanceof com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ClickActivityBtn
            if (r0 == 0) goto L3e
            java.lang.Class<X.0ogW> r0 = X.InterfaceC1486810ogW.class
            X.06Cg r0 = X.C1486800ogV.LIZ(r0)
            X.0ogW r0 = (X.InterfaceC1486810ogW) r0
            boolean r0 = r0.isLogin()
            r2 = 0
            if (r0 != 0) goto L48
            com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope r3 = X.C1650630swk.LIZIZ()
            if (r3 == 0) goto L35
            com.bytedance.android.scope.ScopeManager r1 = com.bytedance.android.scope.ScopeManager.LIZ
            java.lang.Class<com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftInRoomService> r0 = com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftInRoomService.class
            r1.getClass()
            java.lang.Object r2 = com.bytedance.android.scope.ScopeManager.LJFF(r3, r0)
        L35:
            com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftInRoomService r2 = (com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftInRoomService) r2
            r1 = 1001(0x3e9, float:1.403E-42)
            if (r2 == 0) goto L3f
            r2.LIZ(r1)
        L3e:
            return
        L3f:
            X.0ssl r0 = new X.0ssl
            r0.<init>(r1)
            X.C1644670sn8.LJFF(r0)
            return
        L48:
            java.lang.Class<X.0WEg> r0 = X.InterfaceC824070WEg.class
            X.06Cg r3 = X.C1486800ogV.LIZ(r0)
            X.0WEg r3 = (X.InterfaceC824070WEg) r3
            android.content.Context r1 = X.C1621630sBy.LJI()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            X.17ds r0 = r9.getSchemeUrl()
            r8.getClass()
            java.lang.Object r0 = X.AbstractC1652570szs.LIZIZ(r0)
            java.lang.String r0 = (java.lang.String) r0
            r3.S(r1, r0)
            X.0szO<STATE extends com.bytedance.android.anya.MVIState<?>, ?> r1 = r8.LIZIZ
            com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTabViewState r0 = r7.y
            if (r0 == 0) goto Ld7
            X.17ds r0 = r0.getTabType()
            if (r0 == 0) goto Ld7
            r1.getClass()
            java.lang.Object r0 = X.AbstractC1652570szs.LIZIZ(r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto Ld7
            int r1 = r0.intValue()
        L84:
            X.0skx r0 = r7.u
            com.bytedance.android.livesdk.gift.model.IGiftPage r0 = r0.LLZL(r1)
            if (r0 == 0) goto L90
            com.bytedance.android.livesdk.gift.model.PageInfo r2 = r0.getPageInfo()
        L90:
            X.0sou r6 = r7.x
            java.lang.String r5 = ""
            if (r2 == 0) goto L9c
            java.lang.String r4 = r2.getTitle()
            if (r4 != 0) goto L9f
        L9c:
            r4 = r5
            if (r2 == 0) goto La5
        L9f:
            java.util.Map r3 = r2.getExtra()
            if (r3 != 0) goto Laa
        La5:
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
        Laa:
            r6.getClass()
            java.lang.String r1 = "doudi"
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            java.lang.String r0 = "top_scene_type"
            r2.put(r0, r1)
            java.lang.String r0 = "top_scene_title"
            r2.put(r0, r4)
            r2.putAll(r3)
            java.lang.String r0 = "top_scene_sub_type"
            r2.put(r0, r5)
            java.lang.String r0 = "top_scene_icon_gift_id"
            r2.put(r0, r5)
            java.lang.String r0 = "top_scene_gift_list"
            r2.put(r0, r5)
            r1 = 1
            java.lang.String r0 = "gift_top_scene_click"
            r6.LJJLI(r0, r2, r1)
            return
        Ld7:
            r1 = -1
            goto L84
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel.GIftMVIActivityViewModel.LJJII(X.0syu, com.bytedance.android.anya.MVIState, X.0BGh):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0153  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJIL(X.C1651970syu<com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopActivityState> r11, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTabViewState r12, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopActivityState r13, kotlin.Pair<java.lang.Long, ? extends com.bytedance.android.livesdk.gift.model.IGiftTopic> r14) {
        /*
            Method dump skipped, instructions count: 425
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel.GIftMVIActivityViewModel.LJJIJIL(X.0syu, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTabViewState, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopActivityState, kotlin.Pair):void");
    }

    public GIftMVIActivityViewModel(C1643770slg giftListService, InterfaceC1643320skx giftListRepository, GiftMVICarnivalDataStore giftMVICarnivalDataStore, GiftTopicDataStore giftTopicDataStore, C1645770sou giftPanelLogService) {
        Intrinsics.checkNotNullParameter(giftListService, "giftListService");
        Intrinsics.checkNotNullParameter(giftListRepository, "giftListRepository");
        Intrinsics.checkNotNullParameter(giftMVICarnivalDataStore, "giftMVICarnivalDataStore");
        Intrinsics.checkNotNullParameter(giftTopicDataStore, "giftTopicDataStore");
        Intrinsics.checkNotNullParameter(giftPanelLogService, "giftPanelLogService");
        this.u = giftListRepository;
        this.v = giftMVICarnivalDataStore;
        this.w = giftTopicDataStore;
        this.x = giftPanelLogService;
    }
}
