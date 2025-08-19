package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel;

import X.AbstractC1652570szs;
import X.AbstractC21113517d4;
import X.AbstractC21117617dj;
import X.C07VH;
import X.C1621630sBy;
import X.C1643770slg;
import X.C1645770sou;
import X.C1646450sq0;
import X.C1647180srB;
import X.C1647210srE;
import X.C1647230srG;
import X.C1647260srJ;
import X.C1647370srU;
import X.C1649250suW;
import X.C1649330sue;
import X.C1651970syu;
import X.C17G4;
import X.C19800312Sg;
import X.C21102117bE;
import X.C21102717bK;
import X.C21108117cC;
import X.C21108217cD;
import X.C21108617cH;
import X.C21108717cI;
import X.C21120317eA;
import X.C21248617yr;
import X.InterfaceC1642330sjM;
import X.InterfaceC1643670slW;
import X.InterfaceC21117017dd;
import X.InterfaceC21118517ds;
import X.InterfaceC289520BGh;
import android.net.Uri;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.gift.model.GiftPanelUserExtraInfo;
import com.bytedance.android.livesdk.gift.model.IGiftPage;
import com.bytedance.android.livesdk.gift.model.NewGroupMemberInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver.ChangeReceiverSource;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver.GiftReceiverRepoService;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver.GiftReceiverSwitchHelper;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ChangeMultiSendReceiver;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ChangeReceiver;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ClickReceiverItem;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ClickReceiverWidget;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftPanelState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftReceiverStateMachineState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftReceiverViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTabViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ReceiverItemState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ReceiverUIType;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ShowReceiverDialog;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.UpdateCurrentReceiverList;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.UpdateFanTicket;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.UpdateMultiSendReceiver;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.UpdateReceiverInfo;
import com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class GiftMVIOnlineReceiverViewModel extends AbstractC21113517d4<GiftReceiverViewState, GiftReceiverStateMachineState, GiftAction> implements C07VH {
    public final C1649250suW A;
    public final InterfaceC1642330sjM B;
    public final C1647180srB u;
    public final C1645770sou v;
    public final GiftReceiverRepoService w;
    public final C1647370srU x;
    public final C17G4 y;
    public final InterfaceC1643670slW z;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC21107017c1
    public final void LIZ(C21108617cH<GiftReceiverViewState, GiftAction> c21108617cH) {
        Intrinsics.checkNotNullParameter(c21108617cH, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(82);
        ((ArrayList) c21108617cH.LIZ).add(new C21108717cI(this, aFLambdaS458S0000000_43, GiftAction.class));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final MVIState LJII(C1651970syu c1651970syu) {
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        GiftReceiverStateMachineState giftReceiverStateMachineState = new GiftReceiverStateMachineState();
        boolean z = false;
        if (this.x.LJIIIIZZ()) {
            LJJIJL(c1651970syu, giftReceiverStateMachineState, this.x.LJII().size());
        } else {
            String realNickName = this.A.h.getRealNickName();
            if (realNickName != null) {
                InterfaceC21118517ds<GiftReceiverStateMachineState, String> nickname = giftReceiverStateMachineState.getNickname();
                c1651970syu.getClass();
                C1651970syu.LJIIIZ(nickname, realNickName);
            }
            IImageModel avatarThumb = this.A.h.getAvatarThumb();
            if (avatarThumb != null) {
                InterfaceC21118517ds<GiftReceiverStateMachineState, IImageModel> avatarThumb2 = giftReceiverStateMachineState.getAvatarThumb();
                c1651970syu.getClass();
                C1651970syu.LJIIIZ(avatarThumb2, avatarThumb);
            }
            InterfaceC21118517ds<GiftReceiverStateMachineState, Integer> avatarVisibility = giftReceiverStateMachineState.getAvatarVisibility();
            c1651970syu.getClass();
            C1651970syu.LJIIIZ(avatarVisibility, 0);
        }
        LJJIJIL(c1651970syu, giftReceiverStateMachineState);
        InterfaceC21118517ds<GiftReceiverStateMachineState, Boolean> showNotice = giftReceiverStateMachineState.getShowNotice();
        if (!this.w.LJII().LIZ.isEmpty() && C1646450sq0.LJIIIZ().LIZ()) {
            Preference preference = C1649330sue.LJLIL;
            KProperty<?>[] kPropertyArr = C1649330sue.LIZ;
            long jLongValue = ((Number) preference.getValue(null, kPropertyArr[78])).longValue();
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(jLongValue);
            int i = calendar.get(7);
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTimeInMillis(System.currentTimeMillis());
            if (i != calendar2.get(7)) {
                C1649330sue.LJLIIIL.setValue(null, kPropertyArr[76], new ArrayList());
            }
            C19800312Sg c19800312SgLJIIIZ = C1646450sq0.LJIIIZ();
            String strValueOf = String.valueOf(this.y.getRoom().getValue().getRoomId());
            Preference preference2 = C1649330sue.LJLIIIL;
            ArrayList arrayList = (ArrayList) preference2.getValue(null, kPropertyArr[76]);
            int size = arrayList.size();
            Preference preference3 = C1649330sue.LJLIIL;
            int iIntValue = ((Number) preference3.getValue(null, kPropertyArr[77])).intValue();
            if (!arrayList.contains(strValueOf) && size < c19800312SgLJIIIZ.LIZLLL() && iIntValue < c19800312SgLJIIIZ.LJ()) {
                arrayList.add(strValueOf);
                preference2.setValue(null, kPropertyArr[76], arrayList);
                preference3.setValue(null, kPropertyArr[77], Integer.valueOf(iIntValue + 1));
                preference.setValue(null, kPropertyArr[78], Long.valueOf(System.currentTimeMillis()));
                z = true;
            } else {
                z = false;
            }
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        c1651970syu.getClass();
        C1651970syu.LJIIIZ(showNotice, boolValueOf);
        return giftReceiverStateMachineState;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.ArrayList] */
    public final void LJJIJIL(C1651970syu<GiftReceiverStateMachineState> c1651970syu, GiftReceiverStateMachineState giftReceiverStateMachineState) {
        ?? LIZIZ;
        ReceiverUIType receiverUIType;
        GiftPanelUserExtraInfo giftPanelUserExtraInfo;
        if (!GiftReceiverSwitchHelper.LIZ()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (this.x.LJIIIIZZ()) {
            List listReversed = CollectionsKt___CollectionsKt.reversed(C1647230srG.LIZIZ(this.x.LJII()));
            LIZIZ = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listReversed, 10));
            Iterator it = listReversed.iterator();
            while (it.hasNext()) {
                LIZIZ.add(new C1647260srJ((IBaseUser) it.next(), null));
            }
        } else {
            LIZIZ = C1647230srG.LIZIZ(this.A.k);
        }
        if (this.x.LJIIIIZZ()) {
            receiverUIType = ReceiverUIType.AllMic;
        } else if (LIZIZ.size() > 1) {
            Lazy lazy = GiftReceiverSwitchHelper.LIZ;
            receiverUIType = ReceiverUIType.MultiReceiver;
        } else {
            receiverUIType = ReceiverUIType.SingleReceiver;
        }
        for (C1647260srJ c1647260srJ : LIZIZ) {
            ReceiverItemState receiverItemState = new ReceiverItemState();
            new C1651970syu(0);
            C1651970syu.LJIIIZ(receiverItemState.getReceiver(), c1647260srJ.LIZ);
            C1651970syu.LJIIIZ(receiverItemState.getReceiverUIType(), receiverUIType);
            IImageModel avatarThumb = c1647260srJ.LIZ.getAvatarThumb();
            if (avatarThumb != null) {
                C1651970syu.LJIIIZ(receiverItemState.getAvatarImg(), avatarThumb);
            }
            String realNickName = c1647260srJ.LIZ.getRealNickName();
            if (realNickName != null) {
                C1651970syu.LJIIIZ(receiverItemState.getReceiverName(), realNickName);
            }
            if (Intrinsics.areEqual(this.A.h.getIdString(), c1647260srJ.LIZ.getIdString())) {
                C1651970syu.LJIIIZ(receiverItemState.isSelected(), Boolean.TRUE);
            } else {
                C1651970syu.LJIIIZ(receiverItemState.isSelected(), Boolean.FALSE);
            }
            Lazy lazy2 = GiftReceiverSwitchHelper.LIZ;
            NewGroupMemberInfo newGroupMemberInfo = c1647260srJ.LIZIZ;
            if (newGroupMemberInfo != null && (giftPanelUserExtraInfo = newGroupMemberInfo.d) != null) {
                IImageModel icon = giftPanelUserExtraInfo.getIcon();
                if (icon != null) {
                    C1651970syu.LJIIIZ(receiverItemState.getStatusImg(), icon);
                }
                String label = giftPanelUserExtraInfo.getLabel();
                if (label != null) {
                    C1651970syu.LJIIIZ(receiverItemState.getStatusLabel(), label);
                }
            }
            arrayList.add(receiverItemState);
        }
        InterfaceC21118517ds<GiftReceiverStateMachineState, ReceiverUIType> receiverUIType2 = giftReceiverStateMachineState.getReceiverUIType();
        c1651970syu.getClass();
        C1651970syu.LJIIIZ(receiverUIType2, receiverUIType);
        C1651970syu.LJ(giftReceiverStateMachineState.getReceiverItemList());
        C1651970syu.LIZLLL(giftReceiverStateMachineState.getReceiverItemList(), arrayList);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshReceiverList uitype ");
        sb.append(receiverUIType);
        ALogger.d("GiftMVIOnlineReceiverViewModel", StringBuilderCache.release(sb));
    }

    public final void LJJIJL(C1651970syu<GiftReceiverStateMachineState> c1651970syu, GiftReceiverStateMachineState giftReceiverStateMachineState, int i) {
        if (GiftReceiverSwitchHelper.LIZ()) {
            InterfaceC21118517ds<GiftReceiverStateMachineState, String> nickname = giftReceiverStateMachineState.getNickname();
            String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11996d, Integer.valueOf(i));
            Intrinsics.checkNotNullExpressionValue(strLJJIIJ, "getString(...)");
            c1651970syu.getClass();
            C1651970syu.LJIIIZ(nickname, strLJJIIJ);
        } else {
            InterfaceC21118517ds<GiftReceiverStateMachineState, String> nickname2 = giftReceiverStateMachineState.getNickname();
            String strLJJIIJ2 = C1621630sBy.LJJIIJ(R.string.__res_0x7f11996c, Integer.valueOf(i));
            Intrinsics.checkNotNullExpressionValue(strLJJIIJ2, "getString(...)");
            c1651970syu.getClass();
            C1651970syu.LJIIIZ(nickname2, strLJJIIJ2);
            C1651970syu.LJIIIZ(giftReceiverStateMachineState.getAvatarVisibility(), 8);
        }
        LJJIJIL(c1651970syu, giftReceiverStateMachineState);
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJJI(C21102717bK c21102717bK, MVIState mVIState, InterfaceC289520BGh action) {
        GiftReceiverStateMachineState state = (GiftReceiverStateMachineState) mVIState;
        Intrinsics.checkNotNullParameter(c21102717bK, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(action, "action");
        C21108117cC c21108117cCLIZ = c21102717bK.LIZ();
        C21108217cD c21108217cDLIZIZ = c21108117cCLIZ.LIZIZ(c21108117cCLIZ.LIZJ(GiftPanelState.class), AFLambdaS402S0000000_43.get$arr$(125));
        Object obj = 0;
        InterfaceC21117017dd interfaceC21117017dd = (InterfaceC21117017dd) c21108217cDLIZIZ.LIZ.invoke();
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
                    InterfaceC1643670slW interfaceC1643670slW = this.z;
                    ReceiverType receiverType = this.A.i;
                    InterfaceC21118517ds<GiftTabViewState, Integer> tabType = ((GiftTabViewState) objLIZJ).getTabType();
                    c21102117bE.getClass();
                    IGiftPage iGiftPageST0 = interfaceC1643670slW.sT0(receiverType, ((Number) AbstractC1652570szs.LIZIZ(tabType)).intValue());
                    if (iGiftPageST0 != null) {
                        InterfaceC21118517ds<GiftReceiverStateMachineState, IImageModel> background = state.getBackground();
                        IImageModel receiversModBg = iGiftPageST0.getReceiversModBg();
                        if (receiversModBg == null) {
                            receiversModBg = (IImageModel) ((FlexModel) C21248617yr.LIZLLL(IImageModel.class));
                        }
                        C1651970syu.LJIIIZ(background, receiversModBg);
                    }
                }
            } finally {
                c21102717bK.LIZJ.put(interfaceC21117017dd, Integer.valueOf(abstractC21117617dj.c));
            }
        }
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJJII(C1651970syu c1651970syu, MVIState mVIState, InterfaceC289520BGh interfaceC289520BGh) {
        Uri uriBuild;
        GiftReceiverStateMachineState state = (GiftReceiverStateMachineState) mVIState;
        GiftAction action = (GiftAction) interfaceC289520BGh;
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof UpdateFanTicket) {
            LJJIIJZLJL(new UpdateReceiverInfo(((UpdateFanTicket) action).getData()));
            return;
        }
        boolean z = false;
        if (action instanceof ClickReceiverWidget) {
            this.v.LJJJJJ(this.w.LJII().LIZ.size(), this.A.h.getIdString(), null);
            if (C1647210srE.LIZLLL(this.B.k6())) {
                this.w.LJIJI();
            }
            int height = ((ClickReceiverWidget) action).getHeight();
            String str = (String) C1646450sq0.LJIJJLI.getValue(null, C1646450sq0.LIZ[20]);
            if (str.length() > 0) {
                Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
                builderBuildUpon.appendQueryParameter("height", String.valueOf(height));
                builderBuildUpon.appendQueryParameter("gift_panel_session_id", this.v.y);
                if (C1646450sq0.LJIIIZ().LIZJ()) {
                    builderBuildUpon.appendQueryParameter("highlight_style", ProfileManager.VERSION);
                } else {
                    builderBuildUpon.appendQueryParameter("highlight_style", "0");
                }
                uriBuild = builderBuildUpon.build();
                Intrinsics.checkNotNull(uriBuild);
            } else {
                uriBuild = Uri.EMPTY;
                Intrinsics.checkNotNull(uriBuild);
            }
            LJJIIJZLJL(new ShowReceiverDialog(uriBuild));
            return;
        }
        if (action instanceof ChangeReceiver) {
            ChangeReceiver changeReceiver = (ChangeReceiver) action;
            String realNickName = changeReceiver.getUser().getRealNickName();
            if (realNickName != null) {
                InterfaceC21118517ds<GiftReceiverStateMachineState, String> nickname = state.getNickname();
                c1651970syu.getClass();
                C1651970syu.LJIIIZ(nickname, realNickName);
            }
            IImageModel avatarThumb = changeReceiver.getUser().getAvatarThumb();
            if (avatarThumb != null) {
                InterfaceC21118517ds<GiftReceiverStateMachineState, IImageModel> avatarThumb2 = state.getAvatarThumb();
                c1651970syu.getClass();
                C1651970syu.LJIIIZ(avatarThumb2, avatarThumb);
            }
            InterfaceC21118517ds<GiftReceiverStateMachineState, Integer> avatarVisibility = state.getAvatarVisibility();
            c1651970syu.getClass();
            C1651970syu.LJIIIZ(avatarVisibility, 0);
            return;
        }
        if (action instanceof ChangeMultiSendReceiver) {
            LJJIJL(c1651970syu, state, ((ChangeMultiSendReceiver) action).getUsers().size());
            return;
        }
        if (action instanceof UpdateMultiSendReceiver) {
            if (!this.x.LJIIIIZZ()) {
                return;
            }
            LJJIJL(c1651970syu, state, ((UpdateMultiSendReceiver) action).getCurrentReceivers().size());
            return;
        }
        if (action instanceof ClickReceiverItem) {
            ClickReceiverItem clickReceiverItem = (ClickReceiverItem) action;
            int position = clickReceiverItem.getPosition();
            IBaseUser receiver = clickReceiverItem.getReceiver();
            if (receiver == null) {
                return;
            }
            AbstractC21117617dj abstractC21117617dj = (AbstractC21117617dj) state.getReceiverItemList();
            int i = 0;
            for (Object obj : (Iterable) abstractC21117617dj.LIZJ()) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                MVIState mVIState2 = (MVIState) obj;
                try {
                    new C1651970syu(0);
                    C1651970syu.LJIIIZ(((ReceiverItemState) mVIState2).isSelected(), Boolean.FALSE);
                    i = i2;
                } finally {
                    if (!mVIState2.modifiedProperties.isEmpty()) {
                        ((C21120317eA) abstractC21117617dj.LIZJ()).LJ(i);
                    }
                }
            }
            AbstractC21117617dj abstractC21117617dj2 = (AbstractC21117617dj) state.getReceiverItemList();
            MVIState mVIState3 = (MVIState) ((List) abstractC21117617dj2.LIZJ()).get(position);
            try {
                new C1651970syu(0);
                ReceiverItemState receiverItemState = (ReceiverItemState) mVIState3;
                if (Intrinsics.areEqual(((IBaseUser) AbstractC1652570szs.LIZIZ(receiverItemState.getReceiver())).getIdString(), receiver.getIdString())) {
                    C1651970syu.LJIIIZ(receiverItemState.isSelected(), Boolean.TRUE);
                } else {
                    z = true;
                }
                if (true ^ mVIState3.modifiedProperties.isEmpty()) {
                    ((C21120317eA) abstractC21117617dj2.LIZJ()).LJ(position);
                }
                if (z) {
                    LJJIJIL(c1651970syu, state);
                }
                this.u.LIZ(receiver.getIdString(), ChangeReceiverSource.Other);
                return;
            } catch (Throwable th) {
                if (!mVIState3.modifiedProperties.isEmpty()) {
                    ((C21120317eA) abstractC21117617dj2.LIZJ()).LJ(position);
                }
                throw th;
            }
        }
        if (!(action instanceof UpdateCurrentReceiverList)) {
            return;
        }
        if (!((UpdateCurrentReceiverList) action).getTriggerByReceiverPanel()) {
            InterfaceC21118517ds<GiftReceiverStateMachineState, ReceiverUIType> receiverUIType = state.getReceiverUIType();
            c1651970syu.getClass();
            if (AbstractC1652570szs.LIZIZ(receiverUIType) == ReceiverUIType.SingleReceiver) {
                return;
            }
        }
        LJJIJIL(c1651970syu, state);
    }

    public GiftMVIOnlineReceiverViewModel(C1647180srB selectReceiverService, C1645770sou logService, DataCenter dataCenter, C1643770slg giftListService, GiftReceiverRepoService receiverRepoService, C1647370srU allMicService, C17G4 roomContext, InterfaceC1643670slW listPanelRepository, C1649250suW receiverService, InterfaceC1642330sjM roomDataService) {
        Intrinsics.checkNotNullParameter(selectReceiverService, "selectReceiverService");
        Intrinsics.checkNotNullParameter(logService, "logService");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(giftListService, "giftListService");
        Intrinsics.checkNotNullParameter(receiverRepoService, "receiverRepoService");
        Intrinsics.checkNotNullParameter(allMicService, "allMicService");
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        Intrinsics.checkNotNullParameter(listPanelRepository, "listPanelRepository");
        Intrinsics.checkNotNullParameter(receiverService, "receiverService");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        this.u = selectReceiverService;
        this.v = logService;
        this.w = receiverRepoService;
        this.x = allMicService;
        this.y = roomContext;
        this.z = listPanelRepository;
        this.A = receiverService;
        this.B = roomDataService;
    }
}
