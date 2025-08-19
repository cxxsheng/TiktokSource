package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel;

import X.AbstractC1652270szO;
import X.AbstractC1652570szs;
import X.AbstractC21113417d3;
import X.AbstractC21117617dj;
import X.C07VH;
import X.C1277710jFG;
import X.C1486800ogV;
import X.C1635900sYz;
import X.C1639930sfU;
import X.C1641400shr;
import X.C1641980sin;
import X.C1643710sla;
import X.C1643770slg;
import X.C1643870slq;
import X.C1644670sn8;
import X.C1645770sou;
import X.C1646440spz;
import X.C1646450sq0;
import X.C1646740sqT;
import X.C1646760sqV;
import X.C1647370srU;
import X.C1647600srr;
import X.C1649250suW;
import X.C1649700svF;
import X.C1650130svw;
import X.C1651550syE;
import X.C1651860syj;
import X.C1651970syu;
import X.C20896016j5;
import X.C21102117bE;
import X.C21102717bK;
import X.C21108117cC;
import X.C21108617cH;
import X.C21108717cI;
import X.C21109317cO;
import X.C21201217rD;
import X.C21201317rE;
import X.C21220917uO;
import X.C21223317um;
import X.C21248617yr;
import X.InterfaceC1162204Zt;
import X.InterfaceC1614080rzn;
import X.InterfaceC1643410sl6;
import X.InterfaceC1643670slW;
import X.InterfaceC1644990sne;
import X.InterfaceC1702306eo;
import X.InterfaceC21102317bG;
import X.InterfaceC21117017dd;
import X.InterfaceC21118117do;
import X.InterfaceC21118517ds;
import X.InterfaceC289520BGh;
import com.bytedance.android.anya.BaseMVIDataStore;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.profit.fansclub.FansClubUserStatus;
import com.bytedance.android.livesdk.gift.model.DIYGiftToolbarInfo;
import com.bytedance.android.livesdk.gift.model.GiftExtraInfo;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftBuffInfo;
import com.bytedance.android.livesdk.gift.model.IGiftMarketingInfo;
import com.bytedance.android.livesdk.gift.model.IGiftTopic;
import com.bytedance.android.livesdk.gift.model.IProp;
import com.bytedance.android.livesdk.gift.model.PageInfo;
import com.bytedance.android.livesdk.gift.model.SeriesGift;
import com.bytedance.android.livesdk.gift.model.SeriesGiftsInfo;
import com.bytedance.android.livesdk.gift.model.SubscribeGiftPackInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftListSortDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftMVICarnivalDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftScrollDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftSearchDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftTopicDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ChangeAllMic;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ClickSearchBack;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ClickTopCloseBtn;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftListBusinessState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftPanelState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftSearchBusinessState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftSearchViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTabBusinessState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTabViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopContractKt;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopVisibleChanged;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.LynxTouchViewVisibleChange;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.PagerListData;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.RefreshGiftExtra;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.SelectedStatus;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.SendGiftSuccess;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.UpdateTopViewSource;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.AssetsUtils;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.giftlist.GiftListRepository;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftMostlyUsedDataStore;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.PropListService;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS341S0000000_43;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.ALambdaS608S0200000_32;
import kotlin.jvm.internal.ALambdaS642S0200000_32;
import kotlin.jvm.internal.ALambdaS969S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftMVITopViewModel extends AbstractC21113417d3<GiftPanelState, GiftTopViewState, GiftAction> implements C07VH, InterfaceC1644990sne {
    public final C1647600srr A;
    public final C1645770sou B;
    public final GiftExtraRepo C;
    public final C1647370srU D;
    public final InterfaceC1643670slW E;
    public final GiftListRepository F;
    public final GiftMVICarnivalDataStore G;
    public final GiftListSortDataStore H;
    public GiftListBusinessState.GiftSelected H0;
    public final GiftTopicDataStore I;

    /* renamed from: J, reason: collision with root package name */
    public final GiftScrollDataStore f6498J;
    public final C1649250suW K;
    public final GiftSearchDataStore L;
    public long L0;
    public final GiftMostlyUsedDataStore M;
    public final PropListService N;

    /* renamed from: O, reason: collision with root package name */
    public final String f6499O;
    public boolean P;
    public HashMap<Integer, Boolean> P0;
    public final Set<BaseMVIDataStore<?>> Q;
    public final InterfaceC1643410sl6 R;
    public String S;
    public final Lazy T;
    public PageInfo U;
    public int V;
    public boolean V0;
    public boolean W;

    /* renamed from: X, reason: collision with root package name */
    public GiftTabViewState f6500X;

    /* renamed from: Y, reason: collision with root package name */
    public Pair<Long, ? extends IGiftTopic> f6501Y;
    public IGift Z;
    public final boolean b1;
    public final DataCenter z;

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final Set<BaseMVIDataStore<?>> LJIIIIZZ() {
        return this.Q;
    }

    public final boolean LJJJIL() {
        return ((Boolean) this.T.getValue()).booleanValue();
    }

    @Override // X.C07VH
    public final void onStart() {
        InterfaceC1702306eo<Set<InterfaceC1644990sne>> interfaceC1702306eoQl1;
        Set<InterfaceC1644990sne> value;
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ != null && (interfaceC1702306eoQl1 = giftContextLIZIZ.ql1()) != null && (value = interfaceC1702306eoQl1.getValue()) != null) {
            value.add(this);
        }
    }

    @Override // X.C07VH
    public final void onStop() {
        InterfaceC1702306eo<Set<InterfaceC1644990sne>> interfaceC1702306eoQl1;
        Set<InterfaceC1644990sne> value;
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ != null && (interfaceC1702306eoQl1 = giftContextLIZIZ.ql1()) != null && (value = interfaceC1702306eoQl1.getValue()) != null) {
            value.remove(this);
        }
    }

    @Override // X.InterfaceC21107017c1
    public final void LIZ(C21108617cH<GiftPanelState, GiftAction> c21108617cH) {
        Intrinsics.checkNotNullParameter(c21108617cH, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(89);
        ((ArrayList) c21108617cH.LIZ).add(new C21108717cI(this, aFLambdaS458S0000000_43, GiftAction.class));
    }

    public final boolean LJJJJI(int i) {
        List<IProp> list = this.N.b;
        if (i != 5 || !LJJJIL() || (list != null && !list.isEmpty())) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1644990sne
    public final void LIZIZ(C20896016j5 result) {
        Set<Long> set;
        Set<Long> set2;
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.LIZJ && (set = result.LIZ) != null && set.size() == 1 && (set2 = result.LIZ) != null) {
            Iterator<T> it = set2.iterator();
            while (it.hasNext()) {
                LJJIIJZLJL(new SendGiftSuccess(((Number) it.next()).longValue(), result.LIZIZ));
            }
        }
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final MVIState LJII(C1651970syu c1651970syu) {
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        GiftTopViewState giftTopViewState = new GiftTopViewState();
        if (C1646760sqV.LIZLLL()) {
            InterfaceC21118517ds<GiftTopViewState, GiftTopViewState.Mode> mode = giftTopViewState.getMode();
            GiftTopViewState.Mode mode2 = GiftTopViewState.Mode.Collection;
            c1651970syu.getClass();
            C1651970syu.LJIIIZ(mode, mode2);
            return giftTopViewState;
        }
        InterfaceC21118517ds<GiftTopViewState, GiftTopViewState.Mode> mode3 = giftTopViewState.getMode();
        GiftTopViewState.Mode mode4 = GiftTopViewState.Mode.Banner;
        c1651970syu.getClass();
        C1651970syu.LJIIIZ(mode3, mode4);
        return giftTopViewState;
    }

    public final void LJJJ(UpdateTopViewSource updateTopViewSource) {
        if (LJJJIL()) {
            if (Intrinsics.areEqual(this.P0.get(Integer.valueOf(this.V)), Boolean.FALSE)) {
                if (updateTopViewSource == null) {
                    updateTopViewSource = UpdateTopViewSource.OTHERS;
                }
                LJJJJJL(false, updateTopViewSource, this.Z);
            } else {
                if (updateTopViewSource == null) {
                    updateTopViewSource = UpdateTopViewSource.OTHERS;
                }
                LJJJJJL(true, updateTopViewSource, this.Z);
            }
        }
    }

    public final boolean LJJJJLI(int i) {
        boolean zIsMember;
        if (((Boolean) this.z.get("data_is_anchor", (String) Boolean.FALSE)).booleanValue()) {
            return false;
        }
        InterfaceC1614080rzn interfaceC1614080rznLIZJ = C1635900sYz.LIZJ();
        if (interfaceC1614080rznLIZJ != null) {
            zIsMember = interfaceC1614080rznLIZJ.isMember();
        } else {
            zIsMember = false;
        }
        if (i != 2) {
            return false;
        }
        if (zIsMember && !this.b1 && !((Boolean) C1646440spz.LJJJJZI.getValue(null, C1646440spz.LIZ[51])).booleanValue()) {
            return false;
        }
        return true;
    }

    public static boolean LJJJI(IGift iGift, GiftExtraInfo giftExtraInfo) {
        String bannerGiftInfo;
        if (C1639930sfU.LIZ(iGift.getBannerScheme()) && C1646760sqV.LIZLLL()) {
            if (giftExtraInfo != null) {
                bannerGiftInfo = giftExtraInfo.getBannerGiftInfo();
            } else {
                bannerGiftInfo = null;
            }
            if (C1639930sfU.LIZ(bannerGiftInfo)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJJJJJ(String str, String str2) {
        if (!Intrinsics.areEqual(this.S, str2)) {
            String str3 = this.f6499O;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("state after ");
            sb.append(str);
            sb.append(": ");
            sb.append(str2);
            C21223317um.LIZLLL(str3, StringBuilderCache.release(sb));
            this.S = str2;
        }
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJJIIJ(C21109317cO c21109317cO, MVIState mVIState) {
        GiftTopViewState state = (GiftTopViewState) mVIState;
        Intrinsics.checkNotNullParameter(c21109317cO, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        c21109317cO.LJ(this.C.LJIJ(), new ALambdaS608S0200000_32(state, this, 18));
        c21109317cO.LJ(this.I.LJIILIIL(), new ALambdaS608S0200000_32(this, state, 19));
        c21109317cO.LIZLLL(this.f6498J.LJIIIIZZ(), this.f6498J.LJIIIZ(), new ALambdaS642S0200000_32(this, state, 6));
        c21109317cO.LJ(this.L.LJIIJ(), new ALambdaS969S0100000_32(this, 37));
        c21109317cO.LJ(this.M.LJIILIIL(), new ALambdaS608S0200000_32(this, state, 20));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002d A[PHI: r4
      0x002d: PHI (r4v3 java.lang.String) = (r4v0 java.lang.String), (r4v4 java.lang.String) binds: [B:14:0x002b, B:12:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0033 A[PHI: r4
      0x0033: PHI (r4v2 java.lang.String) = (r4v0 java.lang.String), (r4v3 java.lang.String) binds: [B:14:0x002b, B:16:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJIZL(com.bytedance.android.livesdk.gift.model.PageInfo r9, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState.Mode r10) {
        /*
            r8 = this;
            com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState$Mode r0 = com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState.Mode.Activity
            r6 = 1
            if (r10 != r0) goto L1c
            if (r9 == 0) goto L67
            com.bytedance.android.livesdk.gift.model.PageInfo r0 = r8.U
            if (r0 == 0) goto L67
            java.lang.String r4 = r0.getTitle()
            java.lang.String r3 = r9.getTitle()
            r2 = 0
            r1 = 2
            r0 = 0
            boolean r0 = kotlin.text.StringsKt.equals$default(r4, r3, r2, r1, r0)
            if (r0 != 0) goto L67
        L1c:
            r8.U = r9
            X.0sou r7 = r8.B
            java.lang.String r5 = ""
            if (r9 == 0) goto L2a
            java.lang.String r4 = r9.getTitle()
            if (r4 != 0) goto L2d
        L2a:
            r4 = r5
            if (r9 == 0) goto L33
        L2d:
            java.util.Map r3 = r9.getExtra()
            if (r3 != 0) goto L37
        L33:
            java.util.Map r3 = kotlin.collections.MapsKt.emptyMap()
        L37:
            r7.getClass()
            java.lang.String r2 = "doudi"
            java.lang.String r0 = "extra"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            java.lang.String r0 = "top_scene_type"
            r1.put(r0, r2)
            java.lang.String r0 = "top_scene_title"
            r1.put(r0, r4)
            java.lang.String r0 = "top_scene_sub_type"
            r1.put(r0, r5)
            java.lang.String r0 = "top_scene_icon_gift_id"
            r1.put(r0, r5)
            java.lang.String r0 = "top_scene_gift_list"
            r1.put(r0, r5)
            r1.putAll(r3)
            java.lang.String r0 = "gift_top_scene_show"
            r7.LJJLI(r0, r1, r6)
        L67:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVITopViewModel.LJJJJIZL(com.bytedance.android.livesdk.gift.model.PageInfo, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState$Mode):void");
    }

    public final void LJJJJJL(boolean z, UpdateTopViewSource updateTopViewSource, IGift iGift) {
        int selectedPosition;
        Object objValueOf;
        SelectedStatus selectedStatus;
        if ((!LJJJIL() && !this.L.LJIILIIL()) || C1646760sqV.LIZ()) {
            return;
        }
        if (updateTopViewSource == UpdateTopViewSource.SELECT_GIFT) {
            if (iGift != null) {
                objValueOf = Long.valueOf(iGift.getReqExtraType());
            } else {
                objValueOf = 0;
            }
            if (Intrinsics.areEqual(objValueOf, (Object) 2L)) {
                GiftListBusinessState.GiftSelected giftSelected = this.H0;
                if (giftSelected != null) {
                    selectedStatus = giftSelected.getSelectedStatus();
                } else {
                    selectedStatus = null;
                }
                if (selectedStatus != SelectedStatus.GROUP) {
                    return;
                }
            }
        }
        int i = this.V;
        GiftListBusinessState.GiftSelected giftSelected2 = this.H0;
        if (giftSelected2 != null) {
            selectedPosition = giftSelected2.getSelectedPosition();
        } else {
            selectedPosition = -1;
        }
        LJJIIJZLJL(new GiftTopVisibleChanged(z, i, selectedPosition, updateTopViewSource, this.L.LJIILIIL()));
    }

    @Override // com.bytedance.android.anya.BaseMVIComposableViewModel
    public final void LJJIJLIJ(C1651970syu c1651970syu, MVIState mVIState, InterfaceC289520BGh interfaceC289520BGh, Function1 dispatchReduce) {
        IGift iGift;
        boolean needMarketingAnim;
        InterfaceC21118517ds<GiftTabViewState, Integer> tabType;
        GiftTopViewState state = (GiftTopViewState) mVIState;
        GiftAction action = (GiftAction) interfaceC289520BGh;
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(dispatchReduce, "dispatchReduce");
        boolean z = false;
        if (action instanceof LynxTouchViewVisibleChange) {
            LynxTouchViewVisibleChange lynxTouchViewVisibleChange = (LynxTouchViewVisibleChange) action;
            if (lynxTouchViewVisibleChange.getTopDetailVisible() && !C1646760sqV.LIZLLL()) {
                z = true;
            }
            this.P = z;
            InterfaceC21118517ds<GiftTopViewState, GiftTopViewState.Mode> mode = state.getMode();
            c1651970syu.getClass();
            if (AbstractC1652570szs.LIZIZ(mode) == GiftTopViewState.Mode.BuffCard || AbstractC1652570szs.LIZIZ(state.getMode()) == GiftTopViewState.Mode.DIY || AbstractC1652570szs.LIZIZ(state.getMode()) == GiftTopViewState.Mode.FansClub || AbstractC1652570szs.LIZIZ(state.getMode()) == GiftTopViewState.Mode.Activity || AbstractC1652570szs.LIZIZ(state.getMode()) == GiftTopViewState.Mode.BuffContainer || AbstractC1652570szs.LIZIZ(state.getMode()) == GiftTopViewState.Mode.DIYContainer || AbstractC1652570szs.LIZIZ(state.getMode()) == GiftTopViewState.Mode.GroupContainer || AbstractC1652570szs.LIZIZ(state.getMode()) == GiftTopViewState.Mode.Banner || AbstractC1652570szs.LIZIZ(state.getMode()) == GiftTopViewState.Mode.Collection || (AbstractC1652570szs.LIZIZ(state.getMode()) == GiftTopViewState.Mode.Group && C1646760sqV.LIZLLL())) {
                String str = this.f6499O;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("intercept ");
                sb.append(action);
                sb.append(" since ");
                sb.append(GiftTopContractKt.simpleStateString(c1651970syu, state));
                C21223317um.LIZLLL(str, StringBuilderCache.release(sb));
                return;
            }
            if (lynxTouchViewVisibleChange.getLynxTouchViewVisible()) {
                C1651970syu.LJIIIZ(state.getMode(), GiftTopViewState.Mode.LynxGrowthTouch);
                InterfaceC21118517ds<GiftTopViewState, Boolean> showAnim = state.getShowAnim();
                Boolean bool = Boolean.TRUE;
                C1651970syu.LJIIIZ(showAnim, bool);
                C1651970syu.LJIIIZ(state.getShowDetail(), Boolean.valueOf(lynxTouchViewVisibleChange.getTopDetailVisible()));
                C1651970syu.LJIIIZ(state.getVisibility(), bool);
                if (LJJJIL()) {
                    LJJJJJL(true, UpdateTopViewSource.OTHERS, this.Z);
                }
            }
            LJJJJJ(lynxTouchViewVisibleChange.toString(), GiftTopContractKt.simpleStateString(c1651970syu, state));
        } else if (action instanceof ClickTopCloseBtn) {
            C1647600srr.LIZJ(this.A, 0L, null, 3);
        } else {
            boolean z2 = action instanceof RefreshGiftExtra;
            if (!z2 && !(action instanceof ChangeAllMic)) {
                if (action instanceof ClickSearchBack) {
                    this.Z = null;
                    this.H0 = null;
                    LJJIL(c1651970syu, this.f6500X, state, this.f6501Y, false, UpdateTopViewSource.OTHERS);
                }
            } else {
                InterfaceC21118517ds<GiftTopViewState, GiftTopViewState.Mode> mode2 = state.getMode();
                c1651970syu.getClass();
                if (!GiftTopContractKt.isGroupMode((GiftTopViewState.Mode) AbstractC1652570szs.LIZIZ(mode2)) && (iGift = this.Z) != null) {
                    if (z2) {
                        needMarketingAnim = ((RefreshGiftExtra) action).getNeedMarketingAnim();
                    } else {
                        needMarketingAnim = false;
                    }
                    GiftTabViewState giftTabViewState = this.f6500X;
                    if (giftTabViewState != null && (tabType = giftTabViewState.getTabType()) != null) {
                        ((Number) AbstractC1652570szs.LIZIZ(tabType)).intValue();
                    }
                    LJJJJLL(c1651970syu, iGift, giftTabViewState, state, needMarketingAnim, UpdateTopViewSource.EXTRA_UPDATE);
                    LJJJJJ(action.toString(), GiftTopContractKt.simpleStateString(c1651970syu, state));
                }
            }
        }
        dispatchReduce.invoke(action);
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00db, code lost:
    
        if (((java.lang.Number) X.AbstractC1652570szs.LIZIZ(r0)).intValue() == 3) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJJJL(X.C1651970syu<com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState> r7, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState r8, boolean r9, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTabViewState r10) {
        /*
            Method dump skipped, instructions count: 401
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVITopViewModel.LJJJJL(X.0syu, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState, boolean, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTabViewState):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v11, types: [com.bytedance.android.livesdk.gift.model.IGift, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftListBusinessState$GiftSelected] */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v14 */
    @Override // com.bytedance.android.anya.BaseMVIComposableViewModel
    public final void LJJIJL(C21102717bK c21102717bK, MVIState mVIState, InterfaceC289520BGh action, Function2 dispatchPostReduce) throws Throwable {
        boolean z;
        C1651970syu c1651970syu;
        boolean z2;
        boolean z3;
        boolean z4;
        ?? r10;
        boolean z5;
        GiftTopViewState state = (GiftTopViewState) mVIState;
        Intrinsics.checkNotNullParameter(c21102717bK, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(dispatchPostReduce, "dispatchPostReduce");
        C21108117cC c21108117cCLIZ = c21102717bK.LIZ();
        Object obj = 0;
        InterfaceC21117017dd interfaceC21117017dd = (InterfaceC21117017dd) c21108117cCLIZ.LIZIZ(c21108117cCLIZ.LIZJ(GiftPanelState.class), AFLambdaS402S0000000_43.get$arr$(132)).LIZ.invoke();
        if (interfaceC21117017dd != null) {
            AbstractC21117617dj abstractC21117617dj = (AbstractC21117617dj) interfaceC21117017dd;
            try {
                Object objLIZJ = ((AbstractC21117617dj) interfaceC21117017dd).LIZJ();
                int i = ((AbstractC21117617dj) interfaceC21117017dd).c;
                Object obj2 = ((LinkedHashMap) c21102717bK.LIZLLL).get(interfaceC21117017dd);
                if (obj2 == null) {
                    obj2 = obj;
                }
                if (i > ((Number) obj2).intValue()) {
                    C21102117bE c21102117bE = C21102117bE.LIZ;
                    GiftTabViewState giftTabViewState = (GiftTabViewState) objLIZJ;
                    c21102117bE.getClass();
                    InterfaceC21102317bG businessState = giftTabViewState.toBusinessState(c21102117bE);
                    this.f6500X = giftTabViewState;
                    C1651970syu<STATE> c1651970syu2 = c21102717bK.LJI;
                    if ((businessState instanceof GiftTabBusinessState.TabSelected) && ((GiftTabBusinessState.TabSelected) businessState).getPosition() != this.V) {
                        this.V = ((GiftTabBusinessState.TabSelected) businessState).getPosition();
                        LJJIL(c1651970syu2, giftTabViewState, state, this.f6501Y, false, UpdateTopViewSource.OTHERS);
                    }
                    c21102717bK.LIZIZ();
                }
                c21102717bK.LIZJ.put(interfaceC21117017dd, Integer.valueOf(abstractC21117617dj.c));
            } finally {
            }
        }
        C21108117cC c21108117cCLIZ2 = c21102717bK.LIZ();
        InterfaceC21117017dd interfaceC21117017dd2 = (InterfaceC21117017dd) c21108117cCLIZ2.LIZ(c21108117cCLIZ2.LIZIZ(c21108117cCLIZ2.LIZJ(GiftPanelState.class), AFLambdaS402S0000000_43.get$arr$(133)), AFLambdaS402S0000000_43.get$arr$(134)).LIZ.invoke();
        if (interfaceC21117017dd2 == null) {
            r10 = 0;
        } else {
            AbstractC21117617dj abstractC21117617dj2 = (AbstractC21117617dj) interfaceC21117017dd2;
            try {
                Object objLIZJ2 = ((AbstractC21117617dj) interfaceC21117017dd2).LIZJ();
                int i2 = ((AbstractC21117617dj) interfaceC21117017dd2).c;
                Object obj3 = ((LinkedHashMap) c21102717bK.LIZLLL).get(interfaceC21117017dd2);
                if (obj3 == null) {
                    obj3 = obj;
                }
                if (i2 > ((Number) obj3).intValue()) {
                    C21102117bE c21102117bE2 = C21102117bE.LIZ;
                    GiftVerticalState giftVerticalState = (GiftVerticalState) objLIZJ2;
                    c21102117bE2.getClass();
                    InterfaceC21102317bG businessState2 = giftVerticalState.toBusinessState((AbstractC1652270szO) c21102117bE2);
                    C1651970syu c1651970syu3 = c21102717bK.LJI;
                    try {
                        if ((businessState2 instanceof GiftListBusinessState.GiftSelected) && ((GiftListBusinessState.GiftSelected) businessState2).getIconModel() != null) {
                            this.H0 = (GiftListBusinessState.GiftSelected) businessState2;
                            this.Z = ((GiftListBusinessState.GiftSelected) businessState2).getIconModel().LIZ;
                            AbstractC1652570szs abstractC1652570szs = c1651970syu3.LIZIZ;
                            InterfaceC21118117do<GiftVerticalState, PagerListData> panelList = giftVerticalState.getPanelList();
                            int selectedPagePosition = ((GiftListBusinessState.GiftSelected) businessState2).getSelectedPagePosition();
                            abstractC1652570szs.getClass();
                            int iIntValue = ((Number) AbstractC1652570szs.LIZIZ(((PagerListData) AbstractC1652270szO.LIZLLL(panelList, selectedPagePosition)).getTabType())).intValue();
                            if (this.L0 != ((GiftListBusinessState.GiftSelected) businessState2).getIconModel().LIZ.getId()) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            this.L0 = ((GiftListBusinessState.GiftSelected) businessState2).getIconModel().LIZ.getId();
                            c1651970syu = c1651970syu3;
                            z2 = false;
                            LJJJJ(c1651970syu3, (GiftListBusinessState.GiftSelected) businessState2, state, this.f6500X, iIntValue, UpdateTopViewSource.SELECT_GIFT, z4);
                        } else {
                            c1651970syu = c1651970syu3;
                            z2 = false;
                            z2 = false;
                            if (businessState2 instanceof GiftListBusinessState.Idle) {
                                this.H0 = null;
                                this.Z = null;
                                LJJIL(c1651970syu3, this.f6500X, state, this.f6501Y, false, UpdateTopViewSource.OTHERS);
                            }
                        }
                        AbstractC1652570szs abstractC1652570szs2 = c1651970syu.LIZIZ;
                        InterfaceC21118117do<GiftVerticalState, PagerListData> panelList2 = giftVerticalState.getPanelList();
                        InterfaceC21118517ds<GiftVerticalState, Integer> currentPagePosition = giftVerticalState.getCurrentPagePosition();
                        abstractC1652570szs2.getClass();
                        if (AbstractC1652570szs.LIZ(((PagerListData) AbstractC1652270szO.LIZLLL(panelList2, ((Number) AbstractC1652570szs.LIZIZ(currentPagePosition)).intValue())).getItemDataList()) <= 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        this.W = Boolean.valueOf(z3).booleanValue();
                        c21102717bK.LIZIZ();
                        z = z2;
                    } catch (Throwable th) {
                        th = th;
                        throw th;
                    }
                } else {
                    z = false;
                }
                c21102717bK.LIZJ.put(interfaceC21117017dd2, Integer.valueOf(abstractC21117617dj2.c));
                r10 = z;
            } catch (Throwable th2) {
                th = th2;
            }
        }
        C21108117cC c21108117cCLIZ3 = c21102717bK.LIZ();
        InterfaceC21117017dd interfaceC21117017dd3 = (InterfaceC21117017dd) c21108117cCLIZ3.LIZIZ(c21108117cCLIZ3.LIZJ(GiftPanelState.class), AFLambdaS402S0000000_43.get$arr$(135)).LIZ.invoke();
        if (interfaceC21117017dd3 != null) {
            AbstractC21117617dj abstractC21117617dj3 = (AbstractC21117617dj) interfaceC21117017dd3;
            try {
                Object objLIZJ3 = ((AbstractC21117617dj) interfaceC21117017dd3).LIZJ();
                int i3 = ((AbstractC21117617dj) interfaceC21117017dd3).c;
                Object obj4 = ((LinkedHashMap) c21102717bK.LIZLLL).get(interfaceC21117017dd3);
                if (obj4 != null) {
                    obj = obj4;
                }
                if (i3 > ((Number) obj).intValue()) {
                    C21102117bE c21102117bE3 = C21102117bE.LIZ;
                    c21102117bE3.getClass();
                    InterfaceC21102317bG businessState3 = ((GiftSearchViewState) objLIZJ3).toBusinessState((AbstractC1652270szO) c21102117bE3);
                    C1651970syu<STATE> c1651970syu4 = c21102717bK.LJI;
                    if ((businessState3 instanceof GiftSearchBusinessState.GiftSelected) && ((GiftSearchBusinessState.GiftSelected) businessState3).getIconModel() != null) {
                        this.Z = ((GiftSearchBusinessState.GiftSelected) businessState3).getIconModel().LIZ;
                        if (this.L0 != ((GiftSearchBusinessState.GiftSelected) businessState3).getIconModel().LIZ.getId()) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        this.L0 = ((GiftSearchBusinessState.GiftSelected) businessState3).getIconModel().LIZ.getId();
                        GiftListBusinessState.GiftSelected giftSelected = new GiftListBusinessState.GiftSelected(-1, ((GiftSearchBusinessState.GiftSelected) businessState3).getSelectedPosition(), ((GiftSearchBusinessState.GiftSelected) businessState3).getIconModel(), ((GiftSearchBusinessState.GiftSelected) businessState3).getSelectedStatus(), -1, -1, -1L);
                        this.H0 = giftSelected;
                        LJJJJ(c1651970syu4, giftSelected, state, this.f6500X, 0, UpdateTopViewSource.SELECT_GIFT, z5);
                    } else if (businessState3 instanceof GiftSearchBusinessState.Idle) {
                        this.H0 = r10;
                        this.Z = r10;
                        LJJJJJL(false, UpdateTopViewSource.SELECT_GIFT, r10);
                    }
                    c21102717bK.LIZIZ();
                }
            } finally {
            }
        }
        dispatchPostReduce.invoke(c21102717bK, action);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIL(X.C1651970syu<com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState> r10, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTabViewState r11, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState r12, kotlin.Pair<java.lang.Long, ? extends com.bytedance.android.livesdk.gift.model.IGiftTopic> r13, boolean r14, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.UpdateTopViewSource r15) {
        /*
            Method dump skipped, instructions count: 638
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVITopViewModel.LJJIL(X.0syu, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTabViewState, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState, kotlin.Pair, boolean, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.UpdateTopViewSource):void");
    }

    public final void LJJJJLL(C1651970syu c1651970syu, IGift iGift, GiftTabViewState giftTabViewState, GiftTopViewState giftTopViewState, boolean z, UpdateTopViewSource updateTopViewSource) {
        DIYGiftToolbarInfo diyGiftToolbarInfo;
        GiftExtraInfo giftExtraInfoLJIIJ;
        long relatedGiftId;
        SubscribeGiftPackInfo subscribeGiftPackInfo;
        GiftExtraInfo giftExtraInfoLJIIJ2;
        SeriesGiftsInfo seriesGift;
        List<C1649700svF> list;
        List<SeriesGift> seriesGiftList;
        IGiftMarketingInfo giftMarketingInfo;
        InterfaceC21118517ds<GiftTabViewState, Integer> tabType;
        GiftExtraInfo giftExtraInfoLJIIJ3;
        List<IGiftBuffInfo> giftBuffInfos;
        UpdateTopViewSource updateTopViewSource2 = updateTopViewSource;
        InterfaceC21118517ds<GiftTopViewState, Boolean> visibility = giftTopViewState.getVisibility();
        Boolean bool = Boolean.TRUE;
        c1651970syu.getClass();
        C1651970syu.LJIIIZ(visibility, bool);
        GiftExtraInfo giftExtraInfoLJIIJ4 = this.C.LJIIJ(iGift.getId());
        if (giftExtraInfoLJIIJ4 != null) {
            giftExtraInfoLJIIJ4.getGiftMarketingInfo();
        }
        GiftExtraInfo giftExtraInfoLJIIJ5 = this.C.LJIIJ(iGift.getId());
        if (giftExtraInfoLJIIJ5 != null) {
            diyGiftToolbarInfo = giftExtraInfoLJIIJ5.getDiyGiftToolbarInfo();
        } else {
            diyGiftToolbarInfo = null;
        }
        if (diyGiftToolbarInfo != null) {
            if (C1646450sq0.LJII().LIZLLL()) {
                C1651970syu.LJIIIZ(giftTopViewState.getMode(), GiftTopViewState.Mode.DIYContainer);
            } else {
                C1651970syu.LJIIIZ(giftTopViewState.getMode(), GiftTopViewState.Mode.DIY);
            }
            C1651970syu.LJIIIZ(giftTopViewState.getShowDetail(), Boolean.FALSE);
            C1651970syu.LJIIIZ(giftTopViewState.getMarketingHiddenAnim(), Boolean.valueOf(z));
            LJJJJJL(true, updateTopViewSource2, iGift);
            return;
        }
        boolean z2 = AssetsUtils.LIZIZ;
        boolean zLIZIZ = AssetsUtils.LIZIZ(C1641980sin.LJII());
        if (GiftManagerKt.LJIIIIZZ(iGift.getId(), null) != null && ((C1641980sin.LJIIIIZZ(iGift.getPrimaryEffectId()) || C21201317rE.LIZIZ() || this.R.getEnable() || zLIZIZ) && (giftExtraInfoLJIIJ3 = this.C.LJIIJ(iGift.getId())) != null && (giftBuffInfos = giftExtraInfoLJIIJ3.getGiftBuffInfos()) != null && !giftBuffInfos.isEmpty())) {
            if (C1646450sq0.LJII().LIZJ()) {
                C1651970syu.LJIIIZ(giftTopViewState.getMode(), GiftTopViewState.Mode.BuffContainer);
            } else {
                C1651970syu.LJIIIZ(giftTopViewState.getMode(), GiftTopViewState.Mode.BuffCard);
            }
            C1651970syu.LJIIIZ(giftTopViewState.getShowDetail(), Boolean.FALSE);
            C1651970syu.LJIIIZ(giftTopViewState.getMarketingHiddenAnim(), Boolean.valueOf(z));
            LJJJJJL(true, updateTopViewSource2, iGift);
            return;
        }
        if (C1651550syE.LIZ(this.H.k, this.H.LJIIJ(iGift.getId())) && this.H.LJIIJJI() && giftTabViewState != null && (tabType = giftTabViewState.getTabType()) != null && ((Number) AbstractC1652570szs.LIZIZ(tabType)).intValue() == 1) {
            if (LJJJI(iGift, this.C.LJIIJ(iGift.getId()))) {
                C1651970syu.LJIIIZ(giftTopViewState.getMode(), GiftTopViewState.Mode.Banner);
            } else {
                C1651970syu.LJIIIZ(giftTopViewState.getMode(), GiftTopViewState.Mode.Marketing);
            }
            C1651970syu.LJIIIZ(giftTopViewState.getShowDetail(), Boolean.FALSE);
            C1651970syu.LJIIIZ(giftTopViewState.getMarketingHiddenAnim(), Boolean.valueOf(z));
            LJJJJJL(true, updateTopViewSource2, iGift);
            return;
        }
        GiftExtraInfo giftExtraInfoLJIIJ6 = this.C.LJIIJ(iGift.getId());
        if (giftExtraInfoLJIIJ6 != null && (giftMarketingInfo = giftExtraInfoLJIIJ6.getGiftMarketingInfo()) != null && C1646760sqV.LIZLLL() && !this.D.LJIIIIZZ() && C1651550syE.LJ(giftMarketingInfo)) {
            if (LJJJI(iGift, this.C.LJIIJ(iGift.getId()))) {
                C1651970syu.LJIIIZ(giftTopViewState.getMode(), GiftTopViewState.Mode.Banner);
            } else {
                C1651970syu.LJIIIZ(giftTopViewState.getMode(), GiftTopViewState.Mode.Marketing);
            }
            C1651970syu.LJIIIZ(giftTopViewState.getShowDetail(), Boolean.FALSE);
            C1651970syu.LJIIIZ(giftTopViewState.getMarketingHiddenAnim(), Boolean.valueOf(z));
            LJJJJJL(true, updateTopViewSource2, iGift);
            return;
        }
        if (GiftManagerKt.LJIIIIZZ(iGift.getId(), null) != null && !this.D.LJIIIIZZ() && !this.L.LJIILIIL() && ((C1646740sqT) C1646450sq0.LJJ.getValue(null, C1646450sq0.LIZ[22])).LIZ() && (giftExtraInfoLJIIJ2 = this.C.LJIIJ(iGift.getId())) != null && (seriesGift = giftExtraInfoLJIIJ2.getSeriesGift()) != null) {
            List<SeriesGift> seriesGiftList2 = seriesGift.getSeriesGiftList();
            if (seriesGiftList2 == null) {
                seriesGiftList2 = CollectionsKt__CollectionsKt.emptyList();
            }
            C1643710sla c1643710sla = this.E.gu0().get(this.K.i);
            if (c1643710sla != null) {
                list = c1643710sla.LIZ;
            } else {
                list = null;
            }
            Map mapLIZ = C1643870slq.LIZ(seriesGiftList2, list, this.F);
            List<SeriesGift> seriesGiftList3 = seriesGift.getSeriesGiftList();
            if (seriesGiftList3 == null) {
                seriesGiftList3 = CollectionsKt__CollectionsKt.emptyList();
            }
            Iterator<SeriesGift> it = seriesGiftList3.iterator();
            while (it.hasNext()) {
                IGift iGift2 = (IGift) ((LinkedHashMap) mapLIZ).get(Long.valueOf(it.next().getGiftId()));
                if (iGift2 == null || !C1641980sin.LJIIIIZZ(iGift2.getPrimaryEffectId())) {
                    if (this.R.getEnable() || zLIZIZ) {
                        seriesGiftList = seriesGift.getSeriesGiftList();
                        if (seriesGiftList != null && mapLIZ.size() == seriesGiftList.size()) {
                            C1651970syu.LJIIIZ(giftTopViewState.getMode(), GiftTopViewState.Mode.Series);
                            C1651970syu.LJIIIZ(giftTopViewState.getShowDetail(), Boolean.FALSE);
                            C1651970syu.LJIIIZ(giftTopViewState.getMarketingHiddenAnim(), Boolean.valueOf(z));
                            LJJJJJL(true, updateTopViewSource2, iGift);
                            return;
                        }
                    }
                }
            }
            seriesGiftList = seriesGift.getSeriesGiftList();
            if (seriesGiftList != null) {
                C1651970syu.LJIIIZ(giftTopViewState.getMode(), GiftTopViewState.Mode.Series);
                C1651970syu.LJIIIZ(giftTopViewState.getShowDetail(), Boolean.FALSE);
                C1651970syu.LJIIIZ(giftTopViewState.getMarketingHiddenAnim(), Boolean.valueOf(z));
                LJJJJJL(true, updateTopViewSource2, iGift);
                return;
            }
        }
        if (LJJJI(iGift, this.C.LJIIJ(iGift.getId()))) {
            C1651970syu.LJIIIZ(giftTopViewState.getMode(), GiftTopViewState.Mode.Banner);
            C1651970syu.LJIIIZ(giftTopViewState.getShowDetail(), Boolean.FALSE);
            C1651970syu.LJIIIZ(giftTopViewState.getMarketingHiddenAnim(), Boolean.valueOf(z));
            LJJJJJL(true, updateTopViewSource2, iGift);
            return;
        }
        if (GiftManagerKt.LJIIIIZZ(iGift.getId(), null) != null && (giftExtraInfoLJIIJ = this.C.LJIIJ(iGift.getId())) != null && giftExtraInfoLJIIJ.getSubscribeGiftPackInfo() != null) {
            GiftExtraInfo giftExtraInfoLJIIJ7 = this.C.LJIIJ(iGift.getId());
            if (giftExtraInfoLJIIJ7 != null && (subscribeGiftPackInfo = giftExtraInfoLJIIJ7.getSubscribeGiftPackInfo()) != null) {
                relatedGiftId = subscribeGiftPackInfo.getRelatedGiftId();
            } else {
                relatedGiftId = 0;
            }
            if (GiftManagerKt.LJIIIIZZ(relatedGiftId, null) != null) {
                C1651970syu.LJIIIZ(giftTopViewState.getMode(), GiftTopViewState.Mode.CustomGiftBagEntrance);
                C1651970syu.LJIIIZ(giftTopViewState.getShowDetail(), Boolean.FALSE);
                C1651970syu.LJIIIZ(giftTopViewState.getMarketingHiddenAnim(), Boolean.valueOf(z));
                LJJJJJL(true, updateTopViewSource2, iGift);
                return;
            }
        }
        if (this.L.LJIILIIL()) {
            LJJJJJL(false, updateTopViewSource2, iGift);
            return;
        }
        Pair<Long, ? extends IGiftTopic> pair = this.f6501Y;
        if (!this.M.LJIIJJI()) {
            updateTopViewSource2 = null;
        }
        LJJIL(c1651970syu, giftTabViewState, giftTopViewState, pair, z, updateTopViewSource2);
    }

    public final void LJJJJ(C1651970syu<GiftTopViewState> c1651970syu, GiftListBusinessState.GiftSelected giftSelected, GiftTopViewState giftTopViewState, GiftTabViewState giftTabViewState, int i, UpdateTopViewSource updateTopViewSource, boolean z) {
        int iIntValue;
        String value;
        InterfaceC1162204Zt<String> interfaceC1162204ZtMl1;
        InterfaceC21118517ds<GiftTabViewState, Integer> tabType;
        C1651860syj iconModel = giftSelected.getIconModel();
        if (iconModel == null) {
            iconModel = new C1651860syj((IGift) ((FlexModel) C21248617yr.LIZLLL(IGift.class)), 0L, null, 0L, false, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, 67108862);
        }
        if (giftSelected.getSelectedStatus() == SelectedStatus.GROUP && (this.M.LJIIJJI() || (C21220917uO.LIZ(iconModel.LIZ) && iconModel.LIZ.getType() != 5))) {
            if (C1646760sqV.LIZLLL()) {
                InterfaceC21118517ds<GiftTopViewState, Boolean> visibility = giftTopViewState.getVisibility();
                Boolean bool = Boolean.TRUE;
                c1651970syu.getClass();
                C1651970syu.LJIIIZ(visibility, bool);
                if (C1646760sqV.LIZLLL()) {
                    C1651970syu.LJIIIZ(giftTopViewState.getMode(), GiftTopViewState.Mode.Group);
                } else {
                    C1651970syu.LJIIIZ(giftTopViewState.getMode(), GiftTopViewState.Mode.GroupContainer);
                }
                C1645770sou c1645770sou = this.B;
                long id = iconModel.LIZ.getId();
                int selectedPosition = giftSelected.getSelectedPosition();
                int selectedPagePosition = giftSelected.getSelectedPagePosition();
                boolean z2 = false;
                if (giftTabViewState != null && (tabType = giftTabViewState.getTabType()) != null) {
                    iIntValue = ((Number) AbstractC1652570szs.LIZIZ(tabType)).intValue();
                } else {
                    iIntValue = 0;
                }
                c1645770sou.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("gift_id", String.valueOf(id));
                GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
                if (giftContextLIZIZ == null || (interfaceC1162204ZtMl1 = giftContextLIZIZ.ml1()) == null || (value = interfaceC1162204ZtMl1.getValue()) == null) {
                    value = "";
                }
                linkedHashMap.put("gift_dialog_request_id", value);
                linkedHashMap.put("tab_location", String.valueOf(selectedPagePosition + 1));
                int i2 = 8;
                int i3 = (selectedPosition + 1) % 8;
                if (i3 != 0) {
                    z2 = true;
                }
                int[] iArr = c1645770sou.s;
                if (z2) {
                    i2 = i3;
                }
                linkedHashMap.put("gift_location", String.valueOf(iArr[i2]));
                linkedHashMap.put("tab_name", ((C1643770slg) C1486800ogV.LIZ(C1643770slg.class)).A1(iIntValue));
                c1645770sou.LJJLI("livesdk_giftgroup_show", linkedHashMap, true);
                if (LJJJIL() || this.L.LJIILIIL()) {
                    LJJJJJL(true, updateTopViewSource, this.Z);
                }
            } else {
                InterfaceC21118517ds<GiftTopViewState, GiftTopViewState.Mode> mode = giftTopViewState.getMode();
                GiftTopViewState.Mode mode2 = GiftTopViewState.Mode.Group;
                c1651970syu.getClass();
                C1651970syu.LJIIIZ(mode, mode2);
                if (this.L.LJIILIIL()) {
                    LJJJJJL(true, updateTopViewSource, this.Z);
                }
            }
            InterfaceC21118517ds<GiftTopViewState, Boolean> showDetail = giftTopViewState.getShowDetail();
            Boolean bool2 = Boolean.FALSE;
            c1651970syu.getClass();
            C1651970syu.LJIIIZ(showDetail, bool2);
            return;
        }
        LJJJJLL(c1651970syu, iconModel.LIZ, giftTabViewState, giftTopViewState, false, updateTopViewSource);
        LJJJJJ("handleSelected", GiftTopContractKt.simpleStateString(c1651970syu, giftTopViewState));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftMVITopViewModel(C1277710jFG topViewModels, DataCenter dataCenter, C1647600srr dialogService, C1645770sou giftPanelLogService, C1643770slg giftListService, GiftExtraRepo giftExtraRepo, C1641400shr giftPanelListTempRepo, C1647370srU giftAllMicService, InterfaceC1643670slW giftListPanelRepository, GiftListRepository giftListRepository, C1650130svw giftDiyDataStore, GiftMVICarnivalDataStore giftMVICarnivalDataStore, GiftListSortDataStore listSortDataStore, GiftTopicDataStore giftTopicDataStore, GiftScrollDataStore giftScrollDataStore, C1649250suW receiverService, GiftSearchDataStore giftSearchDataStore, GiftMostlyUsedDataStore giftMostlyUsedDataStore, PropListService propListService) {
        super(topViewModels);
        Intrinsics.checkNotNullParameter(topViewModels, "topViewModels");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(dialogService, "dialogService");
        Intrinsics.checkNotNullParameter(giftPanelLogService, "giftPanelLogService");
        Intrinsics.checkNotNullParameter(giftListService, "giftListService");
        Intrinsics.checkNotNullParameter(giftExtraRepo, "giftExtraRepo");
        Intrinsics.checkNotNullParameter(giftPanelListTempRepo, "giftPanelListTempRepo");
        Intrinsics.checkNotNullParameter(giftAllMicService, "giftAllMicService");
        Intrinsics.checkNotNullParameter(giftListPanelRepository, "giftListPanelRepository");
        Intrinsics.checkNotNullParameter(giftListRepository, "giftListRepository");
        Intrinsics.checkNotNullParameter(giftDiyDataStore, "giftDiyDataStore");
        Intrinsics.checkNotNullParameter(giftMVICarnivalDataStore, "giftMVICarnivalDataStore");
        Intrinsics.checkNotNullParameter(listSortDataStore, "listSortDataStore");
        Intrinsics.checkNotNullParameter(giftTopicDataStore, "giftTopicDataStore");
        Intrinsics.checkNotNullParameter(giftScrollDataStore, "giftScrollDataStore");
        Intrinsics.checkNotNullParameter(receiverService, "receiverService");
        Intrinsics.checkNotNullParameter(giftSearchDataStore, "giftSearchDataStore");
        Intrinsics.checkNotNullParameter(giftMostlyUsedDataStore, "giftMostlyUsedDataStore");
        Intrinsics.checkNotNullParameter(propListService, "propListService");
        this.z = dataCenter;
        this.A = dialogService;
        this.B = giftPanelLogService;
        this.C = giftExtraRepo;
        this.D = giftAllMicService;
        this.E = giftListPanelRepository;
        this.F = giftListRepository;
        this.G = giftMVICarnivalDataStore;
        this.H = listSortDataStore;
        this.I = giftTopicDataStore;
        this.f6498J = giftScrollDataStore;
        this.K = receiverService;
        this.L = giftSearchDataStore;
        this.M = giftMostlyUsedDataStore;
        this.N = propListService;
        this.f6499O = "ttlive_gift_panel_top";
        this.P = !C1646760sqV.LIZLLL();
        this.Q = SetsKt__SetsKt.setOf((Object[]) new BaseMVIDataStore[]{giftExtraRepo, giftTopicDataStore, giftScrollDataStore, giftSearchDataStore, giftMostlyUsedDataStore});
        this.R = C21201217rD.LJIIIIZZ();
        this.S = "";
        this.T = LazyKt__LazyJVMKt.lazy(AFLambdaS341S0000000_43.get$arr$(71));
        this.P0 = new HashMap<>();
        this.V0 = true;
        InterfaceC1614080rzn interfaceC1614080rznLIZJ = C1635900sYz.LIZJ();
        this.b1 = interfaceC1614080rznLIZJ != null && interfaceC1614080rznLIZJ.Cp() == FansClubUserStatus.Inactive.getValue();
    }
}
