package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel;

import X.AbstractC1652270szO;
import X.AbstractC1652570szs;
import X.AbstractC21107117c2;
import X.AbstractC21117617dj;
import X.C07VH;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1486800ogV;
import X.C1611370rvQ;
import X.C1645770sou;
import X.C1647210srE;
import X.C1647230srG;
import X.C1647260srJ;
import X.C1649250suW;
import X.C1651860syj;
import X.C1651970syu;
import X.C17AI;
import X.C20924216nd;
import X.C20936016pX;
import X.C21102117bE;
import X.C21102717bK;
import X.C21108117cC;
import X.C21108617cH;
import X.C21108717cI;
import X.C658270Pl8;
import X.InterfaceC1642330sjM;
import X.InterfaceC1645700son;
import X.InterfaceC20867216eR;
import X.InterfaceC21102317bG;
import X.InterfaceC21117017dd;
import X.InterfaceC21118517ds;
import X.InterfaceC289520BGh;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IBaseUserBase;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ChangeCurrentReceiverMode;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftListBusinessState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftPanelState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftReceiverViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState;
import com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftMVIReceiverViewModel extends AbstractC21107117c2<GiftPanelState, GiftReceiverViewState, GiftAction> implements C07VH {
    public final InterfaceC1642330sjM A;
    public final C1649250suW B;
    public GiftReceiverViewState.Mode C;
    public final C1645770sou z;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final MVIState LJII(C1651970syu c1651970syu) {
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        return new GiftReceiverViewState();
    }

    @Override // X.InterfaceC21107017c1
    public final void LIZ(C21108617cH<GiftPanelState, GiftAction> c21108617cH) {
        Intrinsics.checkNotNullParameter(c21108617cH, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(83);
        ((ArrayList) c21108617cH.LIZ).add(new C21108717cI(this, aFLambdaS458S0000000_43, GiftAction.class));
    }

    @Override // com.bytedance.android.anya.BaseMVIComposableViewModel
    public final void LJJIJL(C21102717bK c21102717bK, MVIState mVIState, InterfaceC289520BGh action, Function2 dispatchPostReduce) {
        GiftListBusinessState.GiftSelected giftSelected;
        C1651860syj iconModel;
        IGift iGift;
        GiftReceiverViewState state = (GiftReceiverViewState) mVIState;
        Intrinsics.checkNotNullParameter(c21102717bK, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(dispatchPostReduce, "dispatchPostReduce");
        C21108117cC c21108117cCLIZ = c21102717bK.LIZ();
        Object obj = 0;
        InterfaceC21117017dd interfaceC21117017dd = (InterfaceC21117017dd) c21108117cCLIZ.LIZ(c21108117cCLIZ.LIZIZ(c21108117cCLIZ.LIZJ(GiftPanelState.class), AFLambdaS402S0000000_43.get$arr$(126)), AFLambdaS402S0000000_43.get$arr$(NitaOptAB.OPEN_ALL)).LIZ.invoke();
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
                    C21102117bE c21102117bE = C21102117bE.LIZ;
                    c21102117bE.getClass();
                    InterfaceC21102317bG businessState = ((GiftVerticalState) objLIZJ).toBusinessState((AbstractC1652270szO) c21102117bE);
                    if ((businessState instanceof GiftListBusinessState.GiftSelected) && (giftSelected = (GiftListBusinessState.GiftSelected) businessState) != null && (iconModel = giftSelected.getIconModel()) != null && (iGift = iconModel.LIZ) != null) {
                        GiftReceiverViewState.Mode mode = this.C;
                        if (iGift.getBizType() == 1) {
                            mode = GiftReceiverViewState.Mode.IDLE;
                        }
                        C1651970syu.LJIIIZ(state.getMode(), mode);
                        c21102717bK.LIZIZ();
                    } else {
                        return;
                    }
                }
            } finally {
                c21102717bK.LIZJ.put(interfaceC21117017dd, Integer.valueOf(abstractC21117617dj.c));
            }
        }
        dispatchPostReduce.invoke(c21102717bK, action);
    }

    @Override // com.bytedance.android.anya.BaseMVIComposableViewModel
    public final void LJJIJLIJ(C1651970syu c1651970syu, MVIState mVIState, InterfaceC289520BGh interfaceC289520BGh, Function1 dispatchReduce) {
        String idStr;
        String anchorId;
        String str;
        GiftReceiverViewState state = (GiftReceiverViewState) mVIState;
        GiftAction action = (GiftAction) interfaceC289520BGh;
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(dispatchReduce, "dispatchReduce");
        if (action instanceof ChangeCurrentReceiverMode) {
            String str2 = "0";
            if (((ChangeCurrentReceiverMode) action).getShouldShowGuestListPanel()) {
                InterfaceC21118517ds<GiftReceiverViewState, GiftReceiverViewState.Mode> mode = state.getMode();
                GiftReceiverViewState.Mode mode2 = GiftReceiverViewState.Mode.Receiver;
                c1651970syu.getClass();
                C1651970syu.LJIIIZ(mode, mode2);
                ((C17AI) C1486800ogV.LIZ(C17AI.class)).sendEventToAllJsBridges("giftPanelReceiverShowEvent", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("is_receiver_show", ProfileManager.VERSION)));
                C1645770sou c1645770sou = this.z;
                IRoom iRoomK6 = this.A.k6();
                List<C1647260srJ> list = this.B.k;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((C1647260srJ) it.next()).LIZ);
                }
                C1649250suW c1649250suW = this.B;
                IBaseUser selectUser = c1649250suW.h;
                ReceiverType selectReceiverType = c1649250suW.i;
                c1645770sou.getClass();
                Intrinsics.checkNotNullParameter(selectUser, "selectUser");
                Intrinsics.checkNotNullParameter(selectReceiverType, "selectReceiverType");
                if (!c1645770sou.w) {
                    c1645770sou.w = true;
                    C1148580fsz c1148580fsz = new C1148580fsz();
                    C1148680ft9 c1148680ft9 = new C1148680ft9(c1148580fsz.LIZ);
                    if (iRoomK6 != null) {
                        if (C1647210srE.LIZLLL(iRoomK6)) {
                            str2 = ProfileManager.VERSION;
                        }
                        c1148680ft9.LIZ("is_grouped_lived", str2);
                        idStr = iRoomK6.getIdStr();
                    } else {
                        idStr = null;
                    }
                    c1148680ft9.LIZ("room_id", String.valueOf(idStr));
                    if (iRoomK6 == null || (anchorId = iRoomK6.getAnchorId()) == null) {
                        anchorId = "";
                    }
                    c1148680ft9.LIZ("anchor_id", anchorId);
                    c1148680ft9.LIZ("user_id", C1645770sou.LJIILL());
                    c1148680ft9.LIZ("selected_user_id", selectUser.getIdString());
                    c1148680ft9.LIZ("selected_user_type", c1645770sou.LJJLIIIJILLIZJL(selectUser, selectReceiverType));
                    List<IBaseUser> listLIZIZ = C1647230srG.LIZIZ(arrayList);
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ, 10));
                    for (IBaseUser iBaseUser : listLIZIZ) {
                        arrayList2.add(c1645770sou.LJJLIIIJILLIZJL(iBaseUser, c1645770sou.i.LJJIIJ(iBaseUser)));
                    }
                    c1148680ft9.LIZ("to_user_type", arrayList2.toString());
                    List listLIZIZ2 = C1647230srG.LIZIZ(arrayList);
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ2, 10));
                    Iterator it2 = listLIZIZ2.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(((IBaseUserBase) it2.next()).getIdString());
                    }
                    c1148680ft9.LIZ("to_user_id", arrayList3.toString());
                    c1148680ft9.LIZ("gift_dialog_request_id", C1645770sou.LJIIZILJ());
                    if (!c1645770sou.i.LJIIIZ(1024).LIZ.isEmpty()) {
                        str = "shortcut";
                    } else {
                        str = "no_shortcut";
                    }
                    c1148680ft9.LIZ("entrance_type", str);
                    c1148680ft9.LIZ("gift_panel_session_id", c1645770sou.y);
                    C20936016pX c20936016pX = new C20936016pX();
                    C1611370rvQ c1611370rvQYP0 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).yP0();
                    new C20924216nd(c1611370rvQYP0);
                    ((ArrayList) c20936016pX.LIZ).add(c1611370rvQYP0.LIZ);
                    c20936016pX.LIZIZ(LogCommon.ROOM);
                    ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
                    RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                    ScopeManager.LIZ.getClass();
                    Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                    if (objLJFF != null) {
                        ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_send_choose_entrance_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
                    }
                }
            } else {
                InterfaceC21118517ds<GiftReceiverViewState, GiftReceiverViewState.Mode> mode3 = state.getMode();
                GiftReceiverViewState.Mode mode4 = GiftReceiverViewState.Mode.IDLE;
                c1651970syu.getClass();
                C1651970syu.LJIIIZ(mode3, mode4);
                ((C17AI) C1486800ogV.LIZ(C17AI.class)).sendEventToAllJsBridges("giftPanelReceiverShowEvent", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("is_receiver_show", "0")));
            }
            InterfaceC21118517ds<GiftReceiverViewState, GiftReceiverViewState.Mode> mode5 = state.getMode();
            c1651970syu.getClass();
            this.C = (GiftReceiverViewState.Mode) AbstractC1652570szs.LIZIZ(mode5);
        }
        dispatchReduce.invoke(action);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftMVIReceiverViewModel(DataCenter dataCenter, GiftMVIOnlineReceiverViewModel stateMachineViewModel, C1645770sou logService, InterfaceC1642330sjM roomDataService, C1649250suW receiverService) {
        super(CollectionsKt__CollectionsJVMKt.listOf(stateMachineViewModel));
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(stateMachineViewModel, "stateMachineViewModel");
        Intrinsics.checkNotNullParameter(logService, "logService");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(receiverService, "receiverService");
        this.z = logService;
        this.A = roomDataService;
        this.B = receiverService;
        this.C = GiftReceiverViewState.Mode.IDLE;
    }
}
