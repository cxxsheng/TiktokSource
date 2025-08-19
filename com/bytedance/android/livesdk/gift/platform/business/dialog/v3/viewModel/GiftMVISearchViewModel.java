package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel;

import X.AbstractC1652270szO;
import X.AbstractC1652570szs;
import X.AbstractC21113517d4;
import X.AbstractC21117617dj;
import X.C07VH;
import X.C1621630sBy;
import X.C1643770slg;
import X.C1644440sml;
import X.C1644670sn8;
import X.C1645770sou;
import X.C1646400spv;
import X.C1646450sq0;
import X.C1646760sqV;
import X.C1647180srB;
import X.C1647370srU;
import X.C1647460srd;
import X.C1647600srr;
import X.C1649020su9;
import X.C1649250suW;
import X.C1650130svw;
import X.C1650530swa;
import X.C1651830syg;
import X.C1651860syj;
import X.C1651930syq;
import X.C1651970syu;
import X.C1652140szB;
import X.C1652180szF;
import X.C1652290szQ;
import X.C1652300szR;
import X.C1652520szn;
import X.C21108617cH;
import X.C21108717cI;
import X.C21109317cO;
import X.C21116517dY;
import X.C21116617dZ;
import X.C21120317eA;
import X.C21221017uP;
import X.InterfaceC1162204Zt;
import X.InterfaceC1642330sjM;
import X.InterfaceC1643320skx;
import X.InterfaceC1647930ssO;
import X.InterfaceC21102317bG;
import X.InterfaceC21117017dd;
import X.InterfaceC21118117do;
import X.InterfaceC21118217dp;
import X.InterfaceC21118617dt;
import X.InterfaceC21218017tv;
import com.bytedance.android.anya.BaseMVIDataStore;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftBuffInfo;
import com.bytedance.android.livesdk.gift.model.PluginInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftCardDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftDialogStateDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftGroupCardDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftListSortDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftMVICarnivalDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftSearchDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.helper.GiftBuffCardHelper;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.helper.GiftLongComboHelper;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.model.ImageType;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.CardStatus;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ClearGiftSource;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ComboState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftComboState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftPanelState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftSearchBusinessState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftSearchViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ItemListData;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ItemStatus;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.SelectedStatus;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ShakeGiftIcon;
import com.bytedance.android.livesdk.gift.platform.business.sendGift.GiftTransaction;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.giftlist.GiftListPanelRepository;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftConfirmService;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.SendGiftService;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.kmp.livesdk.gift.platform.aio.model.containermodel.ComboStatus;
import com.bytedance.kmp.livesdk.gift.platform.aio.model.containermodel.SelectStatus;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS351S0000000_53;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.ALambdaS317S0300000_43;
import kotlin.jvm.internal.ALambdaS608S0200000_32;
import kotlin.jvm.internal.ALambdaS642S0200000_32;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* loaded from: classes27.dex */
public final class GiftMVISearchViewModel extends AbstractC21113517d4<GiftPanelState, GiftSearchViewState, GiftAction> implements C07VH {
    public final C1643770slg A;
    public final InterfaceC1642330sjM B;
    public final C1649020su9 C;
    public final GiftDialogStateDataStore D;
    public final C1647460srd E;
    public final InterfaceC1647930ssO F;
    public final C1645770sou G;
    public final C1647370srU H;
    public final CompositeDisposable H0;
    public final SendGiftService I;

    /* renamed from: J, reason: collision with root package name */
    public final C1646400spv f6493J;
    public final GiftGroupCardDataStore K;
    public final GiftConfirmService L;
    public IntRange L0;
    public final C1650530swa M;
    public final GiftMVICarnivalDataStore N;

    /* renamed from: O, reason: collision with root package name */
    public final GiftListSortDataStore f6494O;
    public final GiftListPanelRepository P;
    public final Set<BaseMVIDataStore<?>> P0;
    public final C1647180srB Q;
    public final C1647600srr R;
    public final InterfaceC21218017tv S;
    public final boolean T;
    public final IRoom U;
    public final GiftLongComboHelper V;
    public C1652290szQ W;

    /* renamed from: X, reason: collision with root package name */
    public C1652520szn f6495X;

    /* renamed from: Y, reason: collision with root package name */
    public long f6496Y;
    public final GiftTopViewState.Mode Z;
    public final GiftSearchDataStore u;
    public final C1649250suW v;
    public final GiftExtraRepo w;
    public final C1650130svw x;
    public final GiftCardDataStore y;
    public final InterfaceC1643320skx z;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final Set<BaseMVIDataStore<?>> LJIIIIZZ() {
        return this.P0;
    }

    @Override // X.C07VH
    public final void onStop() {
        this.H0.clear();
        this.f6496Y = -1L;
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final MVIState LJII(C1651970syu c1651970syu) {
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        return new GiftSearchViewState();
    }

    @Override // X.InterfaceC21107017c1
    public final void LIZ(C21108617cH<GiftPanelState, GiftAction> c21108617cH) {
        Intrinsics.checkNotNullParameter(c21108617cH, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(85);
        ((ArrayList) c21108617cH.LIZ).add(new C21108717cI(this, aFLambdaS458S0000000_43, GiftAction.class));
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LIZLLL(C21116517dY<GiftSearchViewState, InterfaceC21102317bG, GiftAction> c21116517dY) {
        Intrinsics.checkNotNullParameter(c21116517dY, "<this>");
        ALambdaS927S0100000_43 aLambdaS927S0100000_43 = new ALambdaS927S0100000_43(this, 337);
        HashMap map = c21116517dY.LIZ;
        C21116617dZ c21116617dZ = new C21116617dZ();
        aLambdaS927S0100000_43.invoke(c21116617dZ);
        map.put(GiftSearchBusinessState.Idle.class, c21116617dZ.LIZ);
        ALambdaS927S0100000_43 aLambdaS927S0100000_432 = new ALambdaS927S0100000_43(this, 338);
        HashMap map2 = c21116517dY.LIZ;
        C21116617dZ c21116617dZ2 = new C21116617dZ();
        aLambdaS927S0100000_432.invoke(c21116617dZ2);
        map2.put(GiftSearchBusinessState.GiftSelected.class, c21116617dZ2.LIZ);
        ALambdaS927S0100000_43 aLambdaS927S0100000_433 = new ALambdaS927S0100000_43(this, 339);
        HashMap map3 = c21116517dY.LIZ;
        C21116617dZ c21116617dZ3 = new C21116617dZ();
        aLambdaS927S0100000_433.invoke(c21116617dZ3);
        map3.put(GiftSearchBusinessState.GiftCombo.class, c21116617dZ3.LIZ);
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJJIIJ(C21109317cO c21109317cO, MVIState mVIState) {
        GiftSearchViewState state = (GiftSearchViewState) mVIState;
        Intrinsics.checkNotNullParameter(c21109317cO, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        c21109317cO.LJ(this.u.LJIIIZ(), new ALambdaS608S0200000_32(this, state, 13));
        c21109317cO.LJ(this.u.LJIIJ(), new ALambdaS608S0200000_32(this, state, 14));
        if (C1646760sqV.LIZLLL()) {
            c21109317cO.LJ(this.K.LJIIIZ(), new ALambdaS608S0200000_32(this, state, 15));
        }
        c21109317cO.LJ(this.y.LJIIIZ(), new ALambdaS608S0200000_32(this, state, 16));
        InterfaceC21118217dp<GiftCardDataStore, DIYGiftCardInfo> interfaceC21118217dpLJIIJ = this.y.LJIIJ();
        GiftCardDataStore giftCardDataStore = this.y;
        c21109317cO.LIZLLL(interfaceC21118217dpLJIIJ, (InterfaceC21118217dp) giftCardDataStore.n.getValue(giftCardDataStore, GiftCardDataStore.u[4]), new ALambdaS642S0200000_32(this, state, 3));
    }

    public final void LJJIJL(C1651970syu<GiftSearchViewState> c1651970syu, GiftSearchViewState giftSearchViewState) {
        InterfaceC21117017dd comboState = giftSearchViewState.getComboState();
        new C1651970syu(0);
        GiftComboState giftComboState = (GiftComboState) ((AbstractC21117617dj) comboState).LIZJ();
        C1651970syu.LJIIIZ(giftComboState.getComboNum(), 0);
        C1651970syu.LJIIIZ(giftComboState.getComboStatus(), ComboState.IDLE);
        C1651970syu.LJIIIZ(giftComboState.getPositionX(), 0);
        C1651970syu.LJIIIZ(giftComboState.getPositionY(), 0);
        ALambdaS608S0200000_32 aLambdaS608S0200000_32 = new ALambdaS608S0200000_32(c1651970syu, giftSearchViewState, 10);
        AbstractC1652570szs abstractC1652570szs = c1651970syu.LIZIZ;
        InterfaceC21118117do<GiftSearchViewState, ItemListData> searchItemDataList = giftSearchViewState.getSearchItemDataList();
        abstractC1652570szs.getClass();
        int i = 0;
        for (Object obj : AbstractC1652270szO.LIZJ(searchItemDataList)) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ItemListData itemListData = (ItemListData) obj;
            if (AbstractC1652570szs.LIZIZ(itemListData.getItemStatus()) == ItemStatus.GONE) {
                aLambdaS608S0200000_32.invoke(itemListData, Integer.valueOf(i));
            }
            i = i2;
        }
        this.V.LIZ();
        C1649020su9 c1649020su9 = this.C;
        GiftTransaction giftTransaction = c1649020su9.i;
        if (giftTransaction != null) {
            giftTransaction.finish();
        }
        c1649020su9.i = null;
        this.D.LJIJI(ComboStatus.IDLE);
    }

    public final void LJJIJLIJ(final C1651970syu<GiftSearchViewState> c1651970syu, final GiftSearchViewState giftSearchViewState, ClearGiftSource clearGiftSource) {
        C1651830syg.LIZJ(this.D, this.E, clearGiftSource, new Runnable() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVISearchViewModel$clearSelected$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1651970syu<GiftSearchViewState> c1651970syu2 = c1651970syu;
                GiftSearchViewState giftSearchViewState2 = giftSearchViewState;
                ALambdaS608S0200000_32 aLambdaS608S0200000_32 = new ALambdaS608S0200000_32(c1651970syu2, giftSearchViewState2, 11);
                AbstractC1652570szs abstractC1652570szs = c1651970syu2.LIZIZ;
                InterfaceC21118117do<GiftSearchViewState, ItemListData> searchItemDataList = giftSearchViewState2.getSearchItemDataList();
                abstractC1652570szs.getClass();
                int i = 0;
                for (Object obj : AbstractC1652270szO.LIZJ(searchItemDataList)) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    ItemListData itemListData = (ItemListData) obj;
                    if (AbstractC1652570szs.LIZIZ(itemListData.getItemStatus()) != ItemStatus.IDLE) {
                        aLambdaS608S0200000_32.invoke(itemListData, Integer.valueOf(i));
                    }
                    i = i2;
                }
                C1651970syu<GiftSearchViewState> c1651970syu3 = c1651970syu;
                GiftSearchViewState giftSearchViewState3 = giftSearchViewState;
                ALambdaS608S0200000_32 aLambdaS608S0200000_322 = new ALambdaS608S0200000_32(c1651970syu3, giftSearchViewState3, 12);
                AbstractC1652570szs abstractC1652570szs2 = c1651970syu3.LIZIZ;
                InterfaceC21118117do<GiftSearchViewState, ItemListData> searchItemDataList2 = giftSearchViewState3.getSearchItemDataList();
                abstractC1652570szs2.getClass();
                int i3 = 0;
                for (Object obj2 : AbstractC1652270szO.LIZJ(searchItemDataList2)) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    ItemListData itemListData2 = (ItemListData) obj2;
                    if (AbstractC1652570szs.LIZIZ(itemListData2.getSelectedStatus()) != SelectedStatus.IDLE) {
                        aLambdaS608S0200000_322.invoke(itemListData2, Integer.valueOf(i3));
                    }
                    i3 = i4;
                }
            }
        });
    }

    public final void LJJJI(C1651970syu<GiftSearchViewState> c1651970syu, GiftSearchViewState state, int i) {
        String strLJIJ;
        GiftSearchBusinessState.GiftSelected giftSelected;
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC21118117do<GiftSearchViewState, ItemListData> searchItemDataList = state.getSearchItemDataList();
        c1651970syu.getClass();
        SelectedStatus selectedStatus = null;
        if (AbstractC1652570szs.LIZ(searchItemDataList) > i && i >= 0) {
            AbstractC21117617dj abstractC21117617dj = (AbstractC21117617dj) state.getSearchItemDataList();
            MVIState mVIState = (MVIState) ((List) abstractC21117617dj.LIZJ()).get(i);
            try {
                new C1651970syu(0);
                ItemListData itemListData = (ItemListData) mVIState;
                if (itemListData != null) {
                    InterfaceC21102317bG interfaceC21102317bGLJIIJ = c1651970syu.LJIIJ(state);
                    if ((interfaceC21102317bGLJIIJ instanceof GiftSearchBusinessState.GiftSelected) && (giftSelected = (GiftSearchBusinessState.GiftSelected) interfaceC21102317bGLJIIJ) != null) {
                        selectedStatus = giftSelected.getSelectedStatus();
                    }
                    if (C21221017uP.LIZ((C1651860syj) AbstractC1652570szs.LIZIZ(itemListData.getItemData()))) {
                        SelectedStatus selectedStatus2 = SelectedStatus.GROUP;
                        if (selectedStatus == selectedStatus2) {
                            return;
                        }
                        LJJJIL(this, c1651970syu, state, i, selectedStatus2, null, 8);
                        this.D.LJIJJ(SelectStatus.LONG_PRESS);
                        this.G.LJJIJLIJ(((C1651860syj) AbstractC1652570szs.LIZIZ(itemListData.getItemData())).LIZ.getId(), "bunching_panel", 0, -1, (i / 4) + 1, (i % 4) + 1, true, this.u.LJIIJJI(), this.u.j, (C1651860syj) AbstractC1652570szs.LIZIZ(itemListData.getItemData()));
                        return;
                    }
                    LJJIJL(c1651970syu, state);
                    LJJIJLIJ(c1651970syu, state, ClearGiftSource.GroupCancel);
                    if (this.H.LJIIIIZZ()) {
                        strLJIJ = C1621630sBy.LJJIII(R.string.__res_0x7f11998e);
                    } else if (((C1651860syj) AbstractC1652570szs.LIZIZ(itemListData.getItemData())).LIZ.getBizType() == 1) {
                        strLJIJ = C1621630sBy.LJJIII(R.string.__res_0x7f11998f);
                    } else {
                        strLJIJ = C1646450sq0.LJIJ();
                    }
                    this.G.LJJIJLIJ(((C1651860syj) AbstractC1652570szs.LIZIZ(itemListData.getItemData())).LIZ.getId(), "toast", 0, -1, (i / 4) + 1, (i % 4) + 1, true, this.u.LJIIJJI(), this.u.j, (C1651860syj) AbstractC1652570szs.LIZIZ(itemListData.getItemData()));
                    Intrinsics.checkNotNull(strLJIJ);
                    LJJIIJZLJL(new ShakeGiftIcon(-1, i, strLJIJ, -1, -1));
                }
            } finally {
                if (!mVIState.modifiedProperties.isEmpty()) {
                    ((C21120317eA) abstractC21117617dj.LIZJ()).LJ(i);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x043d  */
    @Override // com.bytedance.android.anya.BaseMVIViewModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJII(X.C1651970syu r62, com.bytedance.android.anya.MVIState r63, X.InterfaceC289520BGh r64) {
        /*
            Method dump skipped, instructions count: 1133
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVISearchViewModel.LJJII(X.0syu, com.bytedance.android.anya.MVIState, X.0BGh):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0102, code lost:
    
        r8 = ((java.lang.Number) X.AbstractC1652570szs.LIZIZ(r11.getVisualStatus())).intValue();
        r1 = com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.VisualStatus.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x011b, code lost:
    
        if ((r8 & r1.getDISABLE()) == r1.getDISABLE()) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x011d, code lost:
    
        r8 = ((X.C1651860syj) X.AbstractC1652570szs.LIZIZ(r11.getItemData())).LIZ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0131, code lost:
    
        if (r19.f6496Y == r8.getId()) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0135, code lost:
    
        if (r9 == com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.SelectedStatus.GROUP) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0141, code lost:
    
        if ((r8.getReqExtraType() & 2) != 2) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0143, code lost:
    
        r19.F.LIZ();
        r14 = r19.w;
        r12 = kotlin.collections.CollectionsKt__CollectionsJVMKt.listOf(java.lang.Long.valueOf(r8.getId()));
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("setSelected_");
        r1.append(r13);
        r14.LJJ(r12, com.bytedance.memoryx.StringBuilderCache.release(r1), null, kotlin.jvm.internal.AFLambdaS330S0000000_32.get$arr$(139));
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0172, code lost:
    
        X.C1651970syu.LJIIIZ(r11.getItemStatus(), com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ItemStatus.SELECTED);
        X.C1651970syu.LJIIIZ(r11.getSelectedStatus(), r9);
        r19.D.LJIJJ(com.bytedance.kmp.livesdk.gift.platform.aio.model.containermodel.SelectStatus.SELECT);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0199, code lost:
    
        if (((X.C1651860syj) X.AbstractC1652570szs.LIZIZ(r11.getItemData())).LIZ.getMysteryShopStatus() == 0) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x019b, code lost:
    
        r12 = r19.G;
        r0 = ((X.C1651860syj) X.AbstractC1652570szs.LIZIZ(r11.getItemData())).LIZ.getId();
        r13 = ((X.C1651860syj) X.AbstractC1652570szs.LIZIZ(r11.getItemData())).LIZ.getMysteryShopStatus();
        r12.getClass();
        r12.LJJLI("livesdk_distinct_mystery_gift_click", X.C1645770sou.LJIJJ(r13, r0), true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x01cb, code lost:
    
        if (r9 == com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.SelectedStatus.CLICK) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x01cf, code lost:
    
        if (r9 == com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.SelectedStatus.GROUP) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01d1, code lost:
    
        r19.LJJIIJZLJL(new com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ScrollToPositionInSearch(r22));
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x01d9, code lost:
    
        r9 = new java.util.LinkedHashMap();
        r10 = ((X.C1651860syj) X.AbstractC1652570szs.LIZIZ(r11.getItemData())).LIZ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x01ee, code lost:
    
        if (r10.getBizType() == 0) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x01f1, code lost:
    
        r19.LJJIIJZLJL(new com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.SmoothScrollInSearch(r22));
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x01fa, code lost:
    
        r12 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x01fc, code lost:
    
        r12 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0209, code lost:
    
        if (((X.C1651860syj) X.AbstractC1652570szs.LIZIZ(r11.getItemData())).LJ == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x020b, code lost:
    
        r12 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x020c, code lost:
    
        r9.put("gift_id", java.lang.String.valueOf(r10.getId()));
        r9.put("gift_name", r10.getName());
        r9.put("gift_price", java.lang.String.valueOf(r10.getDiamondCount()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0231, code lost:
    
        if (r12 == false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0233, code lost:
    
        r0 = com.bytedance.common.profilesdk.ProfileManager.VERSION;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0235, code lost:
    
        r9.put("is_normal_gift", r0);
        r9.put("diamond_count", java.lang.String.valueOf(((com.bytedance.android.live.recharge.IRechargeService) com.bytedance.android.live.utility.ServiceManager.LJIIJ(com.bytedance.android.live.recharge.IRechargeService.class)).rechargeCenter().getAvailableDiamonds()));
        ((X.C17AI) X.C1486800ogV.LIZ(X.C17AI.class)).sendEventToAllJsBridges("giftPanelSelectEvent", r9);
        r0 = X.C1644670sn8.LIZIZ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0262, code lost:
    
        if (r0 == null) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0264, code lost:
    
        r1 = r0.dl1();
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0268, code lost:
    
        if (r1 == null) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x026a, code lost:
    
        r1.setValue(java.lang.Integer.valueOf(r22));
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0271, code lost:
    
        r19.f6496Y = r8.getId();
        r19.D.LJIILLIIL(r8, r22, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x027d, code lost:
    
        r0 = "0";
     */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0371 A[PHI: r12
      0x0371: PHI (r12v1 boolean) = (r12v0 boolean), (r12v3 boolean) binds: [B:113:0x0334, B:115:0x0338] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJJIL(com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVISearchViewModel r19, X.C1651970syu r20, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftSearchViewState r21, int r22, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.SelectedStatus r23, java.lang.String r24, int r25) {
        /*
            Method dump skipped, instructions count: 884
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVISearchViewModel.LJJJIL(com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVISearchViewModel, X.0syu, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftSearchViewState, int, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.SelectedStatus, java.lang.String, int):void");
    }

    public final void LJJIZ(C1651970syu<GiftSearchViewState> c1651970syu, GiftSearchViewState giftSearchViewState, int i, int i2, int i3, int i4, C1651860syj c1651860syj, C1644440sml c1644440sml) {
        IGift iGift;
        InterfaceC21118617dt<GiftSearchViewState, GiftComboState> comboState = giftSearchViewState.getComboState();
        c1651970syu.getClass();
        int iIntValue = i4 - ((Number) AbstractC1652570szs.LIZIZ(((GiftComboState) AbstractC1652570szs.LIZIZ(comboState)).getComboNum())).intValue();
        if (AbstractC1652570szs.LIZ(giftSearchViewState.getSearchItemDataList()) > i && i >= 0) {
            AbstractC21117617dj abstractC21117617dj = (AbstractC21117617dj) giftSearchViewState.getSearchItemDataList();
            MVIState mVIState = (MVIState) ((List) abstractC21117617dj.LIZJ()).get(i);
            try {
                new C1651970syu(0);
                C1651970syu.LJIIIZ(((ItemListData) mVIState).getItemStatus(), ItemStatus.GONE);
            } finally {
                if (!mVIState.modifiedProperties.isEmpty()) {
                    ((C21120317eA) abstractC21117617dj.LIZJ()).LJ(i);
                }
            }
        }
        InterfaceC21117017dd comboState2 = giftSearchViewState.getComboState();
        new C1651970syu(0);
        GiftComboState giftComboState = (GiftComboState) ((AbstractC21117617dj) comboState2).LIZJ();
        C1651970syu.LJIIIZ(giftComboState.getComboNum(), Integer.valueOf(i4));
        C1651970syu.LJIIIZ(giftComboState.getComboStatus(), ComboState.ON_LONG_CLICK);
        C1651970syu.LJIIIZ(giftComboState.getPositionX(), Integer.valueOf(i2));
        C1651970syu.LJIIIZ(giftComboState.getPositionY(), Integer.valueOf(i3));
        IGiftBuffInfo iGiftBuffInfoLJIIJJI = this.y.LJIIJJI();
        IGift iGift2 = null;
        if (c1651860syj != null) {
            iGift = c1651860syj.LIZ;
        } else {
            iGift = null;
        }
        this.W = GiftBuffCardHelper.Companion.LJII(iGiftBuffInfoLJIIJJI, iGift);
        DIYGiftCardInfo dIYGiftCardInfoLJIIIIZZ = this.y.LJIIIIZZ();
        if (c1651860syj != null) {
            iGift2 = c1651860syj.LIZ;
        }
        C1652520szn c1652520sznLJIIIIZZ = GiftBuffCardHelper.Companion.LJIIIIZZ(dIYGiftCardInfoLJIIIIZZ, iGift2);
        this.f6495X = c1652520sznLJIIIIZZ;
        LJJJ(c1651970syu, giftSearchViewState, iIntValue, 3, c1651860syj, this.W, c1652520sznLJIIIIZZ, c1644440sml);
    }

    public final void LJJJ(C1651970syu<GiftSearchViewState> c1651970syu, GiftSearchViewState giftSearchViewState, int i, int i2, C1651860syj c1651860syj, C1652290szQ c1652290szQ, C1652520szn c1652520szn, C1644440sml c1644440sml) {
        int buffLevel;
        long configId;
        DIYGiftCardInfo dIYGiftCardInfo;
        IGiftBuffInfo iGiftBuffInfo;
        IGiftBuffInfo iGiftBuffInfo2;
        int iLJFF = C1651830syg.LJFF(c1651860syj, this.K);
        if (c1651860syj != null) {
            ArrayList<PluginInfo> arrayListLJFF = null;
            DIYGiftCardInfo dIYGiftCardInfo2 = null;
            arrayListLJFF = null;
            if (iLJFF > 1) {
                if (C1646450sq0.LJI()) {
                    C1649020su9 c1649020su9 = this.C;
                    if (c1652290szQ != null) {
                        iGiftBuffInfo2 = c1652290szQ.LIZ;
                    } else {
                        iGiftBuffInfo2 = null;
                    }
                    if (c1652520szn != null) {
                        dIYGiftCardInfo2 = c1652520szn.LIZ;
                    }
                    c1649020su9.LIZIZ(iLJFF, c1651860syj, c1644440sml, iGiftBuffInfo2, dIYGiftCardInfo2, null, C1651830syg.LJIIIIZZ(c1651860syj.LIZIZ, this.w, this.f6494O, this.Z), AFLambdaS351S0000000_53.get$arr$(6));
                    return;
                }
                this.C.LIZ(iLJFF, c1651860syj, c1644440sml, null, C1651830syg.LJIIIIZZ(c1651860syj.LIZIZ, this.w, this.f6494O, this.Z), AFLambdaS351S0000000_53.get$arr$(7));
                return;
            }
            C1649020su9 c1649020su92 = this.C;
            boolean z = false;
            if (c1652290szQ != null && (iGiftBuffInfo = c1652290szQ.LIZ) != null) {
                buffLevel = iGiftBuffInfo.getBuffLevel();
            } else {
                buffLevel = 0;
            }
            if (c1652520szn != null) {
                DIYGiftCardInfo dIYGiftCardInfo3 = c1652520szn.LIZ;
                if (dIYGiftCardInfo3 != null) {
                    arrayListLJFF = C1651930syq.LJFF(dIYGiftCardInfo3);
                }
                z = true;
            }
            ALambdaS317S0300000_43 aLambdaS317S0300000_43 = new ALambdaS317S0300000_43(this, (GiftMVISearchViewModel) c1651970syu, (C1651970syu<GiftSearchViewState>) giftSearchViewState, (GiftSearchViewState) 2);
            if (c1652520szn != null && (dIYGiftCardInfo = c1652520szn.LIZ) != null) {
                configId = dIYGiftCardInfo.getConfigId();
            } else {
                configId = 0;
            }
            c1649020su92.LIZLLL(i, i2, c1651860syj, buffLevel, arrayListLJFF, z, aLambdaS317S0300000_43, configId, 0, c1644440sml, this.G.u, null, C1651830syg.LJIIIIZZ(c1651860syj.LIZIZ, this.w, this.f6494O, this.Z));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIL(final X.C1651970syu<com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftSearchViewState> r43, final com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftSearchViewState r44, final int r45, final int r46, final int r47, final int r48, final X.C1651860syj r49, final X.C1644440sml r50) {
        /*
            Method dump skipped, instructions count: 573
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVISearchViewModel.LJJIL(X.0syu, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftSearchViewState, int, int, int, int, X.0syj, X.0sml):void");
    }

    public static void LJJIJIL(GiftMVISearchViewModel giftMVISearchViewModel, C1651970syu c1651970syu, GiftSearchViewState giftSearchViewState, C1652300szR c1652300szR, int i, boolean z, String str, int i2, IGiftBuffInfo iGiftBuffInfo, DIYGiftCardInfo dIYGiftCardInfo, int i3) {
        int selectedPosition;
        int unlock;
        String sendButtonText;
        IImageModel iImageModel;
        IGiftBuffInfo iGiftBuffInfo2 = iGiftBuffInfo;
        DIYGiftCardInfo dIYGiftCardInfo2 = null;
        if ((i3 & 64) != 0) {
            iGiftBuffInfo2 = null;
        }
        if ((i3 & 128) == 0) {
            dIYGiftCardInfo2 = dIYGiftCardInfo;
        }
        giftMVISearchViewModel.getClass();
        InterfaceC21102317bG interfaceC21102317bGLJIIJ = c1651970syu.LJIIJ(giftSearchViewState);
        if ((interfaceC21102317bGLJIIJ instanceof GiftSearchBusinessState.GiftSelected) && AbstractC1652570szs.LIZ(giftSearchViewState.getSearchItemDataList()) > (selectedPosition = ((GiftSearchBusinessState.GiftSelected) interfaceC21102317bGLJIIJ).getSelectedPosition()) && selectedPosition >= 0) {
            AbstractC21117617dj abstractC21117617dj = (AbstractC21117617dj) giftSearchViewState.getSearchItemDataList();
            MVIState mVIState = (MVIState) ((List) abstractC21117617dj.LIZJ()).get(selectedPosition);
            try {
                new C1651970syu(0);
                ItemListData itemListData = (ItemListData) mVIState;
                if (z) {
                    unlock = CardStatus.INSTANCE.getLOCK();
                } else {
                    unlock = CardStatus.INSTANCE.getUNLOCK();
                }
                if (dIYGiftCardInfo2 == null || (sendButtonText = dIYGiftCardInfo2.getSendButtonText()) == null) {
                    sendButtonText = "";
                }
                C1652180szF c1652180szF = new C1652180szF(unlock, str, i2, sendButtonText, false, null, null, C1651830syg.LJII(((C1651860syj) AbstractC1652570szs.LIZIZ(itemListData.getItemData())).LIZIZ, iGiftBuffInfo2, dIYGiftCardInfo2, giftMVISearchViewModel.w), 112);
                if (c1652300szR == null || ((c1652300szR.LIZ == ImageType.ImageModel && ((iImageModel = c1652300szR.LIZIZ) == null || !iImageModel.isValid())) || (c1652300szR.LIZ == ImageType.BitMap && c1652300szR.LIZLLL == null))) {
                    C1651970syu.LJIIIZ(itemListData.getItemData(), C1651860syj.LIZ((C1651860syj) AbstractC1652570szs.LIZIZ(itemListData.getItemData()), TuplesKt.to(Integer.valueOf(i), new C1652300szR(null, ((C1651860syj) AbstractC1652570szs.LIZIZ(itemListData.getItemData())).LIZ.getImage(), null, null, 13)), 0L, 0, 0, c1652180szF, 66060283));
                } else {
                    C1651970syu.LJIIIZ(itemListData.getItemData(), C1651860syj.LIZ((C1651860syj) AbstractC1652570szs.LIZIZ(itemListData.getItemData()), TuplesKt.to(Integer.valueOf(i), c1652300szR), 0L, 0, 0, c1652180szF, 66060283));
                }
            } finally {
                if (!mVIState.modifiedProperties.isEmpty()) {
                    ((C21120317eA) abstractC21117617dj.LIZJ()).LJ(selectedPosition);
                }
            }
        }
    }

    public GiftMVISearchViewModel(GiftSearchDataStore giftSearchDataStore, C1649250suW receiverService, GiftExtraRepo giftExtraRepo, C1650130svw giftDIYDataStore, GiftCardDataStore cardDataStore, InterfaceC1643320skx giftListRepository, C1643770slg giftListService, InterfaceC1642330sjM roomDataService, C1649020su9 panelSendGiftRepo, GiftDialogStateDataStore giftDialogStateDataStore, C1647460srd internalScopeService, InterfaceC1647930ssO giftExtraInterfaceMonitor, C1645770sou giftPanelLogService, C1647370srU allMicService, SendGiftService giftSendService, C1646400spv sendPreCheckService, GiftGroupCardDataStore giftGroupCardDataStore, GiftConfirmService giftConfirmService, C1650530swa buffRepository, GiftMVICarnivalDataStore giftMVICarnivalDataStore, GiftListSortDataStore listSortDataStore, GiftListPanelRepository listPanelRepository, C1647180srB giftSelectReceiverService, C1647600srr openDialogService) {
        boolean z;
        GiftContext giftContextLIZIZ;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtKl1;
        Intrinsics.checkNotNullParameter(giftSearchDataStore, "giftSearchDataStore");
        Intrinsics.checkNotNullParameter(receiverService, "receiverService");
        Intrinsics.checkNotNullParameter(giftExtraRepo, "giftExtraRepo");
        Intrinsics.checkNotNullParameter(giftDIYDataStore, "giftDIYDataStore");
        Intrinsics.checkNotNullParameter(cardDataStore, "cardDataStore");
        Intrinsics.checkNotNullParameter(giftListRepository, "giftListRepository");
        Intrinsics.checkNotNullParameter(giftListService, "giftListService");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(panelSendGiftRepo, "panelSendGiftRepo");
        Intrinsics.checkNotNullParameter(giftDialogStateDataStore, "giftDialogStateDataStore");
        Intrinsics.checkNotNullParameter(internalScopeService, "internalScopeService");
        Intrinsics.checkNotNullParameter(giftExtraInterfaceMonitor, "giftExtraInterfaceMonitor");
        Intrinsics.checkNotNullParameter(giftPanelLogService, "giftPanelLogService");
        Intrinsics.checkNotNullParameter(allMicService, "allMicService");
        Intrinsics.checkNotNullParameter(giftSendService, "giftSendService");
        Intrinsics.checkNotNullParameter(sendPreCheckService, "sendPreCheckService");
        Intrinsics.checkNotNullParameter(giftGroupCardDataStore, "giftGroupCardDataStore");
        Intrinsics.checkNotNullParameter(giftConfirmService, "giftConfirmService");
        Intrinsics.checkNotNullParameter(buffRepository, "buffRepository");
        Intrinsics.checkNotNullParameter(giftMVICarnivalDataStore, "giftMVICarnivalDataStore");
        Intrinsics.checkNotNullParameter(listSortDataStore, "listSortDataStore");
        Intrinsics.checkNotNullParameter(listPanelRepository, "listPanelRepository");
        Intrinsics.checkNotNullParameter(giftSelectReceiverService, "giftSelectReceiverService");
        Intrinsics.checkNotNullParameter(openDialogService, "openDialogService");
        this.u = giftSearchDataStore;
        this.v = receiverService;
        this.w = giftExtraRepo;
        this.x = giftDIYDataStore;
        this.y = cardDataStore;
        this.z = giftListRepository;
        this.A = giftListService;
        this.B = roomDataService;
        this.C = panelSendGiftRepo;
        this.D = giftDialogStateDataStore;
        this.E = internalScopeService;
        this.F = giftExtraInterfaceMonitor;
        this.G = giftPanelLogService;
        this.H = allMicService;
        this.I = giftSendService;
        this.f6493J = sendPreCheckService;
        this.K = giftGroupCardDataStore;
        this.L = giftConfirmService;
        this.M = buffRepository;
        this.N = giftMVICarnivalDataStore;
        this.f6494O = listSortDataStore;
        this.P = listPanelRepository;
        this.Q = giftSelectReceiverService;
        this.R = openDialogService;
        this.S = C1652140szB.LIZ();
        if (GiftUtilsKt.LJIJJLI() || ((giftContextLIZIZ = C1644670sn8.LIZIZ()) != null && (interfaceC1162204ZtKl1 = giftContextLIZIZ.Kl1()) != null && interfaceC1162204ZtKl1.getValue().booleanValue())) {
            z = true;
        } else {
            z = false;
        }
        this.T = z;
        this.U = roomDataService.k6();
        this.V = new GiftLongComboHelper();
        this.f6496Y = -1L;
        this.Z = GiftTopViewState.Mode.Default;
        this.H0 = new CompositeDisposable();
        this.P0 = SetsKt__SetsKt.setOf((Object[]) new BaseMVIDataStore[]{giftSearchDataStore, cardDataStore, giftExtraRepo, giftGroupCardDataStore, giftDialogStateDataStore});
    }
}
