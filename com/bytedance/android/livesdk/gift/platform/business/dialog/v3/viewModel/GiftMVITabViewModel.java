package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel;

import X.AbstractC1652270szO;
import X.AbstractC1652570szs;
import X.AbstractC21113517d4;
import X.AbstractC21117617dj;
import X.C07VH;
import X.C1641850sia;
import X.C1642350sjO;
import X.C1643680slX;
import X.C1643770slg;
import X.C1643860slp;
import X.C1644670sn8;
import X.C1645770sou;
import X.C1646420spx;
import X.C1646440spz;
import X.C1646480sq3;
import X.C1646760sqV;
import X.C1646970sqq;
import X.C1649250suW;
import X.C1649330sue;
import X.C1650630swk;
import X.C1651970syu;
import X.C1652790t0E;
import X.C21102717bK;
import X.C21108117cC;
import X.C21108617cH;
import X.C21108717cI;
import X.C21109317cO;
import X.C21116517dY;
import X.C21116617dZ;
import X.C21120317eA;
import X.InterfaceC1162204Zt;
import X.InterfaceC1642330sjM;
import X.InterfaceC1643670slW;
import X.InterfaceC21102317bG;
import X.InterfaceC21117017dd;
import X.InterfaceC21118117do;
import X.InterfaceC21118217dp;
import X.InterfaceC21118517ds;
import com.bytedance.android.anya.BaseMVIDataStore;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.chatroom.event.LocateGiftInfo;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftPage;
import com.bytedance.android.livesdk.gift.model.IScrollPageNameInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftDialogStateDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftExpansionControlsDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftSearchDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftTopicDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver.GiftReceiverRepoService;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftListBusinessState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftPanelState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftSearchConfigData;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTabBusinessState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTabItem;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTabViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ScrollGuideState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ScrollGuideStatus;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.SelectedStatus;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.TopicLabelStatus;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.giftlist.GiftListRepository;
import com.bytedance.android.livesdk.gift.platform.core.model.GiftSearchConfig;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftDataStorageService;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftLogService;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.PropListService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.ALambdaS608S0200000_32;
import kotlin.jvm.internal.ALambdaS642S0200000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.json.JSONException;

/* loaded from: classes27.dex */
public final class GiftMVITabViewModel extends AbstractC21113517d4<GiftPanelState, GiftTabViewState, GiftAction> implements C07VH {
    public final InterfaceC1643670slW A;
    public final GiftListRepository B;
    public final GiftDialogStateDataStore C;
    public final GiftDataStorageService D;
    public final GiftExpansionControlsDataStore E;
    public final GiftTopicDataStore F;
    public final C1643860slp G;
    public final C1649250suW H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f6497J;
    public final int K;
    public final Map<Integer, Integer> L;
    public final Set<Integer> M;
    public final Set<BaseMVIDataStore<?>> N;
    public final DataCenter u;
    public final C1645770sou v;
    public final GiftLogService w;
    public final C1643770slg x;
    public final LocateGiftInfo y;
    public final InterfaceC1642330sjM z;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final Set<BaseMVIDataStore<?>> LJIIIIZZ() {
        return this.N;
    }

    @Override // X.InterfaceC21107017c1
    public final void LIZ(C21108617cH<GiftPanelState, GiftAction> c21108617cH) {
        Intrinsics.checkNotNullParameter(c21108617cH, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(86);
        ((ArrayList) c21108617cH.LIZ).add(new C21108717cI(this, aFLambdaS458S0000000_43, GiftAction.class));
    }

    public final int LJJIZ(int i) {
        Integer num = (Integer) ((LinkedHashMap) this.x.d).get(Integer.valueOf(i));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LIZLLL(C21116517dY<GiftTabViewState, InterfaceC21102317bG, GiftAction> c21116517dY) {
        Intrinsics.checkNotNullParameter(c21116517dY, "<this>");
        if (C1646760sqV.LJ()) {
            return;
        }
        ALambdaS916S0100000_32 aLambdaS916S0100000_32 = new ALambdaS916S0100000_32(this, 352);
        HashMap map = c21116517dY.LIZ;
        C21116617dZ c21116617dZ = new C21116617dZ();
        aLambdaS916S0100000_32.invoke(c21116617dZ);
        map.put(GiftTabBusinessState.Idle.class, c21116617dZ.LIZ);
        ALambdaS916S0100000_32 aLambdaS916S0100000_322 = new ALambdaS916S0100000_32(this, 353);
        HashMap map2 = c21116517dY.LIZ;
        C21116617dZ c21116617dZ2 = new C21116617dZ();
        aLambdaS916S0100000_322.invoke(c21116617dZ2);
        map2.put(GiftTabBusinessState.TabSelected.class, c21116617dZ2.LIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ScrollGuideState LJJIJL(int i) {
        if (i == 15) {
            GiftTopicDataStore giftTopicDataStore = this.F;
            return new ScrollGuideState((ScrollGuideStatus) giftTopicDataStore.u.getValue(giftTopicDataStore, GiftTopicDataStore.z[10]), this.F.LJIILLIIL(), Long.valueOf(this.F.w));
        }
        return new ScrollGuideState(ScrollGuideStatus.IDLE, null, null);
    }

    public final int LJJIJLIJ(int i) {
        Iterator it = ((LinkedHashMap) this.x.d).keySet().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            Integer num = (Integer) ((LinkedHashMap) this.x.d).get(Integer.valueOf(iIntValue));
            if (num != null && num.intValue() == i) {
                return iIntValue;
            }
        }
        return -1;
    }

    public final int LJJIL(int i) {
        if (C1646440spz.LJIILIIL().LJ()) {
            GiftDataStorageService giftDataStorageService = this.D;
            if (giftDataStorageService == null) {
                return 0;
            }
            Integer num = (Integer) ((LinkedHashMap) giftDataStorageService.h).get(Integer.valueOf(i));
            if (num == null) {
                return 0;
            }
            return num.intValue();
        }
        Integer num2 = (Integer) ((LinkedHashMap) this.L).get(Integer.valueOf(i));
        if (num2 == null) {
            return 0;
        }
        return num2.intValue();
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final MVIState LJII(C1651970syu c1651970syu) throws JSONException {
        GiftSearchConfig giftSearchConfig;
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        GiftTabViewState giftTabViewState = new GiftTabViewState();
        List<IGiftPage> list = this.A.Wh1(this.H.i).LIZ;
        boolean zBooleanValue2 = false;
        if (list != null && !list.isEmpty()) {
            LJJJJ(c1651970syu, list, giftTabViewState);
            LJJJIL(c1651970syu, giftTabViewState, 0);
        }
        C1643680slX c1643680slX = this.B.f6545m;
        if (c1643680slX != null && (giftSearchConfig = c1643680slX.LIZLLL) != null) {
            InterfaceC21118517ds<GiftTabViewState, GiftSearchConfigData> giftSearchConfig2 = giftTabViewState.getGiftSearchConfig();
            IImageModel icon = giftSearchConfig.getIcon();
            String schema = giftSearchConfig.getSchema();
            Boolean closeGiftPanel = giftSearchConfig.getCloseGiftPanel();
            if (closeGiftPanel != null) {
                zBooleanValue = closeGiftPanel.booleanValue();
            } else {
                zBooleanValue = false;
            }
            Boolean boolIsNormalSearch = giftSearchConfig.isNormalSearch();
            if (boolIsNormalSearch != null) {
                zBooleanValue2 = boolIsNormalSearch.booleanValue();
            }
            GiftSearchConfigData giftSearchConfigData = new GiftSearchConfigData(icon, schema, zBooleanValue, zBooleanValue2);
            c1651970syu.getClass();
            C1651970syu.LJIIIZ(giftSearchConfig2, giftSearchConfigData);
        }
        return giftTabViewState;
    }

    public final TopicLabelStatus LJJIJIL(List list, boolean z) {
        if (list != null && !list.isEmpty() && C1646760sqV.LJFF()) {
            if (!z) {
                return TopicLabelStatus.ARROW_DOWN;
            }
            if (this.F.LJIJJ()) {
                return TopicLabelStatus.ARROW_UP;
            }
            return TopicLabelStatus.ARROW_DOWN;
        }
        return TopicLabelStatus.ARROW_GONE;
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJJIIJ(C21109317cO c21109317cO, MVIState mVIState) {
        GiftTabViewState state = (GiftTabViewState) mVIState;
        Intrinsics.checkNotNullParameter(c21109317cO, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        if (C1646760sqV.LIZLLL()) {
            GiftExpansionControlsDataStore giftExpansionControlsDataStore = this.E;
            c21109317cO.LJ((InterfaceC21118217dp) giftExpansionControlsDataStore.f.getValue(giftExpansionControlsDataStore, GiftExpansionControlsDataStore.j[0]), new ALambdaS608S0200000_32(this, state, 17));
        }
        if (C1646760sqV.LJFF()) {
            c21109317cO.LIZLLL(this.F.LJIIZILJ(), this.F.LJIILJJIL(), new ALambdaS642S0200000_32(state, this, 4));
            GiftTopicDataStore giftTopicDataStore = this.F;
            ReadOnlyProperty readOnlyProperty = giftTopicDataStore.f6484t;
            KProperty<?>[] kPropertyArr = GiftTopicDataStore.z;
            InterfaceC21118217dp interfaceC21118217dp = (InterfaceC21118217dp) readOnlyProperty.getValue(giftTopicDataStore, kPropertyArr[9]);
            GiftTopicDataStore giftTopicDataStore2 = this.F;
            c21109317cO.LIZLLL(interfaceC21118217dp, (InterfaceC21118217dp) giftTopicDataStore2.s.getValue(giftTopicDataStore2, kPropertyArr[8]), new ALambdaS642S0200000_32(state, this, 5));
        }
    }

    public final int LJJJI(int i, boolean z, Integer num) {
        Map<Integer, Integer> map = C1646480sq3.LIZ;
        if (!C1646480sq3.LIZLLL(LJJIZ(i))) {
            return 0;
        }
        if (!z || num == null || num.intValue() == 0) {
            return R.drawable.__res_0x7f08683a;
        }
        if (num.intValue() == 1) {
            return R.drawable.__res_0x7f086829;
        }
        if (num.intValue() != 2) {
            return R.drawable.__res_0x7f08683a;
        }
        return R.drawable.__res_0x7f08683b;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0143  */
    @Override // com.bytedance.android.anya.BaseMVIViewModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJII(X.C1651970syu r15, com.bytedance.android.anya.MVIState r16, X.InterfaceC289520BGh r17) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 452
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVITabViewModel.LJJII(X.0syu, com.bytedance.android.anya.MVIState, X.0BGh):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.anya.BaseMVIViewModel
    /* renamed from: LJJJ, reason: merged with bridge method [inline-methods] */
    public final void LJJI(C21102717bK<GiftTabViewState> c21102717bK, GiftTabViewState state, GiftAction action) {
        int position;
        boolean z;
        IScrollPageNameInfo scrollGuideInfo;
        Intrinsics.checkNotNullParameter(c21102717bK, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(action, "action");
        if (C1646760sqV.LJ()) {
            return;
        }
        C21108117cC c21108117cCLIZ = c21102717bK.LIZ();
        InterfaceC21117017dd interfaceC21117017dd = (InterfaceC21117017dd) c21108117cCLIZ.LIZ(c21108117cCLIZ.LIZIZ(c21108117cCLIZ.LIZJ(GiftPanelState.class), AFLambdaS402S0000000_43.get$arr$(128)), AFLambdaS402S0000000_43.get$arr$(129)).LIZ.invoke();
        if (interfaceC21117017dd != null) {
            AbstractC21117617dj abstractC21117617dj = (AbstractC21117617dj) interfaceC21117017dd;
            try {
                Object objLIZJ = ((AbstractC21117617dj) interfaceC21117017dd).LIZJ();
                int i = ((AbstractC21117617dj) interfaceC21117017dd).c;
                Object obj = ((LinkedHashMap) c21102717bK.LIZLLL).get(interfaceC21117017dd);
                if (obj == null) {
                    obj = 0;
                }
                if (i > ((Number) obj).intValue()) {
                    C21108117cC c21108117cCLIZ2 = c21102717bK.LIZ();
                    InterfaceC21117017dd interfaceC21117017dd2 = (InterfaceC21117017dd) c21108117cCLIZ2.LIZ(c21108117cCLIZ2.LIZIZ(c21108117cCLIZ2.LIZJ(GiftPanelState.class), AFLambdaS402S0000000_43.get$arr$(130)), AFLambdaS402S0000000_43.get$arr$(131)).LIZ.invoke();
                    if (interfaceC21117017dd2 != null) {
                        try {
                            Object objLIZJ2 = ((AbstractC21117617dj) interfaceC21117017dd2).LIZJ();
                            int i2 = ((AbstractC21117617dj) interfaceC21117017dd2).c;
                            Object obj2 = ((LinkedHashMap) c21102717bK.LIZLLL).get(interfaceC21117017dd2);
                            if (obj2 == null) {
                                obj2 = 0;
                            }
                            if (i2 > ((Number) obj2).intValue()) {
                                GiftVerticalState giftVerticalState = (GiftVerticalState) objLIZJ2;
                                C1651970syu<STATE> c1651970syu = c21102717bK.LJI;
                                InterfaceC21102317bG interfaceC21102317bGLJIIJ = c1651970syu.LJIIJ(state);
                                InterfaceC21102317bG interfaceC21102317bGLJIIJ2 = c1651970syu.LJIIJ(giftVerticalState);
                                if (interfaceC21102317bGLJIIJ instanceof GiftTabBusinessState.TabSelected) {
                                    position = ((GiftTabBusinessState.TabSelected) interfaceC21102317bGLJIIJ).getPosition();
                                } else {
                                    position = -1;
                                }
                                if (position != ((Number) AbstractC1652570szs.LIZIZ(giftVerticalState.getCurrentPagePosition())).intValue()) {
                                    String name = null;
                                    if (((Number) AbstractC1652570szs.LIZIZ(giftVerticalState.getCurrentPagePosition())).intValue() < AbstractC1652570szs.LIZ(state.getGiftTabItemList())) {
                                        AbstractC1652570szs abstractC1652570szs = c1651970syu.LIZIZ;
                                        InterfaceC21118117do<GiftTabViewState, GiftTabItem> giftTabItemList = state.getGiftTabItemList();
                                        InterfaceC21118517ds<GiftVerticalState, Integer> currentPagePosition = giftVerticalState.getCurrentPagePosition();
                                        abstractC1652570szs.getClass();
                                        ScrollGuideState scrollGuideState = (ScrollGuideState) AbstractC1652570szs.LIZIZ(((GiftTabItem) AbstractC1652270szO.LIZLLL(giftTabItemList, ((Number) AbstractC1652570szs.LIZIZ(currentPagePosition)).intValue())).getScrollGuideState());
                                        if ((scrollGuideState.getEndTime() == null || scrollGuideState.getEndTime().longValue() <= 0 || System.currentTimeMillis() < scrollGuideState.getEndTime().longValue() + C1652790t0E.LIZ(C1646440spz.LJIIJJI())) && (scrollGuideInfo = scrollGuideState.getScrollGuideInfo()) != null) {
                                            name = scrollGuideInfo.getName();
                                        }
                                    }
                                    LJJJIL(c1651970syu, state, ((Number) AbstractC1652570szs.LIZIZ(giftVerticalState.getCurrentPagePosition())).intValue());
                                    if (!(interfaceC21102317bGLJIIJ2 instanceof GiftListBusinessState.GiftSelected) || ((GiftListBusinessState.GiftSelected) interfaceC21102317bGLJIIJ2).getSelectedStatus() != SelectedStatus.LOCATE) {
                                        C1645770sou c1645770sou = this.v;
                                        int iLJJIZ = LJJIZ(((Number) AbstractC1652570szs.LIZIZ(giftVerticalState.getCurrentPagePosition())).intValue());
                                        int iIntValue = ((Number) AbstractC1652570szs.LIZIZ(state.getTabType())).intValue();
                                        String idString = this.H.LIZJ().getIdString();
                                        IRoom iRoomK6 = this.z.k6();
                                        if (LJJIZ(((Number) AbstractC1652570szs.LIZIZ(giftVerticalState.getCurrentPagePosition())).intValue()) == 5 && AbstractC1652570szs.LIZ(state.getGiftTabItemList()) > 0) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        c1645770sou.LJJJLIIL(iLJJIZ, iIntValue, "click", idString, iRoomK6, z, name, null);
                                    }
                                }
                                c21102717bK.LIZIZ();
                            }
                        } finally {
                            c21102717bK.LIZJ.put(interfaceC21117017dd2, Integer.valueOf(((AbstractC21117617dj) interfaceC21117017dd2).c));
                        }
                    }
                    c21102717bK.LIZIZ();
                }
            } finally {
                c21102717bK.LIZJ.put(interfaceC21117017dd, Integer.valueOf(abstractC21117617dj.c));
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00fe, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x02a8, code lost:
    
        r13.remove();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:71:0x020a A[PHI: r9
      0x020a: PHI (r9v12 java.lang.Object) = (r9v4 java.lang.Object), (r9v7 java.lang.Object), (r9v1 java.lang.Object) binds: [B:70:0x0208, B:106:0x033f, B:58:0x01b6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0266  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJ(X.C1651970syu<com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTabViewState> r24, java.util.List<? extends com.bytedance.android.livesdk.gift.model.IGiftPage> r25, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTabViewState r26) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1003
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVITabViewModel.LJJJJ(X.0syu, java.util.List, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTabViewState):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJJIL(C1651970syu<GiftTabViewState> c1651970syu, GiftTabViewState giftTabViewState, int i) {
        int i2;
        String str;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtDl1;
        List<IGift> gifts;
        boolean z;
        Object next;
        MVIState mVIState;
        Object objLJFF;
        InterfaceC21118117do<GiftTabViewState, GiftTabItem> giftTabItemList = giftTabViewState.getGiftTabItemList();
        c1651970syu.getClass();
        if (i >= AbstractC1652570szs.LIZ(giftTabItemList)) {
            return;
        }
        AbstractC21117617dj abstractC21117617dj = (AbstractC21117617dj) giftTabViewState.getGiftTabItemList();
        int size = 0;
        int i3 = 0;
        for (Object obj : (Iterable) abstractC21117617dj.LIZJ()) {
            int i4 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            mVIState = (MVIState) obj;
            if (((Boolean) AbstractC1652570szs.LIZIZ(((GiftTabItem) mVIState).getSelected())).booleanValue()) {
                try {
                    new C1651970syu(0);
                    C1651970syu.LJIIIZ(((GiftTabItem) mVIState).getSelected(), Boolean.FALSE);
                    if (!mVIState.modifiedProperties.isEmpty()) {
                        ((C21120317eA) abstractC21117617dj.LIZJ()).LJ(i2);
                    }
                } finally {
                }
            }
            i3 = i4;
        }
        C1651970syu.LJIIIZ(giftTabViewState.getSelectPosition(), -1);
        this.C.LJIJ(-1, -1);
        this.C.LJIJ(LJJIZ(i), i);
        AbstractC21117617dj abstractC21117617dj2 = (AbstractC21117617dj) giftTabViewState.getGiftTabItemList();
        MVIState mVIState2 = (MVIState) ((List) abstractC21117617dj2.LIZJ()).get(i);
        try {
            new C1651970syu(0);
            GiftTabItem giftTabItem = (GiftTabItem) mVIState2;
            C1651970syu.LJIIIZ(giftTabItem.getSelected(), Boolean.TRUE);
            C1645770sou c1645770sou = this.v;
            boolean zBooleanValue = ((Boolean) AbstractC1652570szs.LIZIZ(giftTabItem.getShowRedDot())).booleanValue();
            Map<String, String> map = c1645770sou.a;
            String str2 = ProfileManager.VERSION;
            if (!zBooleanValue) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            map.put("red_dot", str);
            GiftLogService giftLogService = this.w;
            boolean zBooleanValue2 = ((Boolean) AbstractC1652570szs.LIZIZ(giftTabItem.getShowRedDot())).booleanValue();
            Map<String, String> map2 = giftLogService.a;
            if (!zBooleanValue2) {
                str2 = "0";
            }
            map2.put("red_dot", str2);
            C1651970syu.LJIIIZ(giftTabItem.getTopicLabelIconStatus(), LJJIJIL(this.G.LIZ(LJJIZ(i)), true));
            C1651970syu.LJIIIZ(giftTabItem.getScrollGuideState(), LJJIJL(LJJIZ(i)));
            Object obj2 = null;
            if (LJJIZ(i) == 17 && i != 0) {
                Preference preference = C1649330sue.LJLLL;
                KProperty<?>[] kPropertyArr = C1649330sue.LIZ;
                if (((Boolean) preference.getValue(null, kPropertyArr[91])).booleanValue()) {
                    preference.setValue(null, kPropertyArr[91], Boolean.FALSE);
                    abstractC21117617dj = (AbstractC21117617dj) giftTabViewState.getGiftTabItemList();
                    int i5 = 0;
                    for (Object obj3 : (Iterable) abstractC21117617dj.LIZJ()) {
                        int i6 = i2 + 1;
                        if (i2 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        mVIState = (MVIState) obj3;
                        if (LJJIZ(i2) == 17) {
                            try {
                                new C1651970syu(0);
                                C1651970syu.LJIIIZ(((GiftTabItem) mVIState).getShowRedDot(), Boolean.FALSE);
                                if (!mVIState.modifiedProperties.isEmpty()) {
                                    ((C21120317eA) abstractC21117617dj.LIZJ()).LJ(i2);
                                }
                            } finally {
                            }
                        }
                        i5 = i6;
                    }
                }
            }
            if (LJJIZ(i) == 5 && this.f6497J) {
                GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
                if (giftScopeLIZIZ != null) {
                    ScopeManager.LIZ.getClass();
                    objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, PropListService.class);
                } else {
                    objLJFF = null;
                }
                PropListService propListService = (PropListService) objLJFF;
                if (propListService != null) {
                    propListService.LIZIZ();
                }
                this.f6497J = false;
                AbstractC21117617dj abstractC21117617dj3 = (AbstractC21117617dj) giftTabViewState.getGiftTabItemList();
                int i7 = 0;
                for (Object obj4 : (Iterable) abstractC21117617dj3.LIZJ()) {
                    int i8 = i7 + 1;
                    if (i7 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    MVIState mVIState3 = (MVIState) obj4;
                    if (LJJIZ(i7) == 5) {
                        try {
                            new C1651970syu(0);
                            C1651970syu.LJIIIZ(((GiftTabItem) mVIState3).getShowRedDot(), Boolean.FALSE);
                            if (!mVIState3.modifiedProperties.isEmpty()) {
                                ((C21120317eA) abstractC21117617dj3.LIZJ()).LJ(i7);
                            }
                        } finally {
                            if (!mVIState3.modifiedProperties.isEmpty()) {
                                ((C21120317eA) abstractC21117617dj3.LIZJ()).LJ(i7);
                            }
                        }
                    }
                    i7 = i8;
                }
            }
            if (LJJIZ(i) == 13) {
                abstractC21117617dj = (AbstractC21117617dj) giftTabViewState.getGiftTabItemList();
                i2 = 0;
                for (Object obj5 : (Iterable) abstractC21117617dj.LIZJ()) {
                    int i9 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    mVIState = (MVIState) obj5;
                    if (LJJIZ(i2) == 13) {
                        try {
                            new C1651970syu(0);
                            C1651970syu.LJIIIZ(((GiftTabItem) mVIState).getShowRedDot(), Boolean.FALSE);
                            if (!mVIState.modifiedProperties.isEmpty()) {
                                ((C21120317eA) abstractC21117617dj.LIZJ()).LJ(i2);
                            }
                        } finally {
                            if (!mVIState.modifiedProperties.isEmpty()) {
                                ((C21120317eA) abstractC21117617dj.LIZJ()).LJ(i2);
                            }
                        }
                    }
                    i2 = i9;
                }
                Iterator<T> it = this.A.Wh1(this.H.i).LIZ.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((IGiftPage) next).getPageType() == 13) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C1642350sjO.LIZ((IGiftPage) next);
            }
            AbstractC21117617dj abstractC21117617dj4 = (AbstractC21117617dj) giftTabViewState.getGiftTabItemList();
            int i10 = 0;
            for (Object obj6 : (Iterable) abstractC21117617dj4.LIZJ()) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                MVIState mVIState4 = (MVIState) obj6;
                try {
                    new C1651970syu(0);
                    GiftTabItem giftTabItem2 = (GiftTabItem) mVIState4;
                    InterfaceC21118517ds<GiftTabItem, Integer> orderIcon = giftTabItem2.getOrderIcon();
                    Integer numValueOf = Integer.valueOf(LJJIL(i10));
                    if (i == i10) {
                        z = true;
                    } else {
                        z = false;
                    }
                    C1651970syu.LJIIIZ(orderIcon, Integer.valueOf(LJJJI(i10, z, numValueOf)));
                    C1651970syu.LJIIIZ(giftTabItem2.getOrderRule(), Integer.valueOf(LJJIL(i10)));
                    if (!mVIState4.modifiedProperties.isEmpty()) {
                        ((C21120317eA) abstractC21117617dj4.LIZJ()).LJ(i10);
                    }
                    i10 = i11;
                } finally {
                    if (!mVIState4.modifiedProperties.isEmpty()) {
                        ((C21120317eA) abstractC21117617dj4.LIZJ()).LJ(i10);
                    }
                }
            }
            Iterator<T> it2 = this.A.Wh1(this.H.i).LIZ.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                if (((IGiftPage) next2).getPageType() == LJJIZ(i)) {
                    obj2 = next2;
                    break;
                }
            }
            IGiftPage iGiftPage = (IGiftPage) obj2;
            if (iGiftPage != null && (gifts = iGiftPage.getGifts()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj7 : gifts) {
                    if (((IGift) obj7).isDisplayedOnPanel()) {
                        arrayList.add(obj7);
                    }
                }
                size = arrayList.size();
            }
            AbstractC1652570szs abstractC1652570szs = c1651970syu.LIZIZ;
            InterfaceC21118517ds<GiftTabViewState, Integer> tabType = giftTabViewState.getTabType();
            abstractC1652570szs.getClass();
            int iIntValue = ((Number) AbstractC1652570szs.LIZIZ(tabType)).intValue();
            AbstractC1652570szs abstractC1652570szs2 = c1651970syu.LIZIZ;
            InterfaceC21118517ds<GiftTabViewState, Integer> selectPosition = giftTabViewState.getSelectPosition();
            abstractC1652570szs2.getClass();
            int iIntValue2 = ((Number) AbstractC1652570szs.LIZIZ(selectPosition)).intValue();
            this.v.LIZIZ(iIntValue, iIntValue2, size);
            this.w.LIZIZ(iIntValue, iIntValue2, size);
            C1651970syu.LJIIIZ(giftTabViewState.getTabType(), Integer.valueOf(LJJIZ(i)));
            GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
            if (giftContextLIZIZ != null && (interfaceC1162204ZtDl1 = giftContextLIZIZ.Dl1()) != null) {
                interfaceC1162204ZtDl1.setValue(Integer.valueOf(LJJIZ(i)));
            }
            this.v.LJII(i, LJJIZ(i));
            this.w.LJII(i, LJJIZ(i));
            C1651970syu.LJIIIZ(giftTabViewState.getSelectPosition(), Integer.valueOf(i));
        } finally {
            if (!mVIState2.modifiedProperties.isEmpty()) {
                ((C21120317eA) abstractC21117617dj2.LIZJ()).LJ(i);
            }
        }
    }

    public GiftMVITabViewModel(DataCenter dataCenter, C1645770sou giftPanelLogService, GiftLogService giftLogService, C1643770slg giftListService, C1641850sia giftListRoomService, LocateGiftInfo locateGiftInfo, InterfaceC1642330sjM roomDataService, InterfaceC1643670slW listPanelRepository, GiftListRepository giftListRepository, GiftDialogStateDataStore giftDialogStateDataStore, GiftReceiverRepoService receiverRepoService, PropListService propListService, GiftDataStorageService dataStorageService, GiftExpansionControlsDataStore expansionControlsDataStore, GiftTopicDataStore giftTopicDataStore, C1643860slp giftTopicRepo, GiftSearchDataStore giftSearchDataStore, C1649250suW receiverService) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(giftPanelLogService, "giftPanelLogService");
        Intrinsics.checkNotNullParameter(giftLogService, "giftLogService");
        Intrinsics.checkNotNullParameter(giftListService, "giftListService");
        Intrinsics.checkNotNullParameter(giftListRoomService, "giftListRoomService");
        Intrinsics.checkNotNullParameter(locateGiftInfo, "locateGiftInfo");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(listPanelRepository, "listPanelRepository");
        Intrinsics.checkNotNullParameter(giftListRepository, "giftListRepository");
        Intrinsics.checkNotNullParameter(giftDialogStateDataStore, "giftDialogStateDataStore");
        Intrinsics.checkNotNullParameter(receiverRepoService, "receiverRepoService");
        Intrinsics.checkNotNullParameter(propListService, "propListService");
        Intrinsics.checkNotNullParameter(dataStorageService, "dataStorageService");
        Intrinsics.checkNotNullParameter(expansionControlsDataStore, "expansionControlsDataStore");
        Intrinsics.checkNotNullParameter(giftTopicDataStore, "giftTopicDataStore");
        Intrinsics.checkNotNullParameter(giftTopicRepo, "giftTopicRepo");
        Intrinsics.checkNotNullParameter(giftSearchDataStore, "giftSearchDataStore");
        Intrinsics.checkNotNullParameter(receiverService, "receiverService");
        this.u = dataCenter;
        this.v = giftPanelLogService;
        this.w = giftLogService;
        this.x = giftListService;
        this.y = locateGiftInfo;
        this.z = roomDataService;
        this.A = listPanelRepository;
        this.B = giftListRepository;
        this.C = giftDialogStateDataStore;
        this.D = dataStorageService;
        this.E = expansionControlsDataStore;
        this.F = giftTopicDataStore;
        this.G = giftTopicRepo;
        this.H = receiverService;
        this.f6497J = C1649330sue.LJJ();
        this.K = ((C1646970sqq) C1646420spx.LJJIII.getValue(null, C1646420spx.LIZ[26])).LIZIZ();
        this.L = new LinkedHashMap();
        this.M = new LinkedHashSet();
        this.N = SetsKt__SetsKt.setOf((Object[]) new BaseMVIDataStore[]{expansionControlsDataStore, giftTopicDataStore, giftSearchDataStore});
    }
}
