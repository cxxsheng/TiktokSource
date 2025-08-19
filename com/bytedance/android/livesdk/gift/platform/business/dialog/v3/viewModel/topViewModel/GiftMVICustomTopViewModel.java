package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel;

import X.AbstractC1652270szO;
import X.AbstractC1652570szs;
import X.AbstractC21113517d4;
import X.AbstractC21117617dj;
import X.C1636420sZp;
import X.C1651860syj;
import X.C1651970syu;
import X.C21102117bE;
import X.C21102717bK;
import X.C21108117cC;
import X.C21108617cH;
import X.C21108717cI;
import X.C21198317qk;
import X.C21248617yr;
import X.InterfaceC21102317bG;
import X.InterfaceC21107317c4;
import X.InterfaceC21117017dd;
import X.InterfaceC21118517ds;
import X.InterfaceC289520BGh;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.gift.model.GiftExtraInfo;
import com.bytedance.android.livesdk.gift.model.GiftPreviewInfo;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.SubscribeGiftPackInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ClickCustomBuyView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ClickCustomGiftIcon;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.CustomData;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftCustomBarViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftListBusinessState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftPanelState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.OpenCustomBuyPage;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.aweme.R;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftMVICustomTopViewModel extends AbstractC21113517d4<GiftTopViewState, GiftCustomBarViewState, GiftAction> implements InterfaceC21107317c4<GiftCustomBarViewState, GiftAction> {
    public final GiftExtraRepo u;
    public C1651860syj v;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public GiftMVICustomTopViewModel(GiftExtraRepo giftExtraRepo) {
        Intrinsics.checkNotNullParameter(giftExtraRepo, "giftExtraRepo");
        this.u = giftExtraRepo;
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final MVIState LJII(C1651970syu c1651970syu) {
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        return new GiftCustomBarViewState();
    }

    @Override // X.InterfaceC21107017c1
    public final void LIZ(C21108617cH<GiftTopViewState, GiftAction> c21108617cH) {
        Intrinsics.checkNotNullParameter(c21108617cH, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(101);
        ((ArrayList) c21108617cH.LIZ).add(new C21108717cI(this, aFLambdaS458S0000000_43, GiftAction.class));
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJJII(C1651970syu c1651970syu, MVIState mVIState, InterfaceC289520BGh action) {
        long id;
        GiftPreviewInfo giftPreviewInfo;
        IGift iGift;
        String str;
        GiftCustomBarViewState state = (GiftCustomBarViewState) mVIState;
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(action, "action");
        LJJIJIIJI(state, action);
        if (action instanceof ClickCustomBuyView) {
            InterfaceC21118517ds<GiftCustomBarViewState, CustomData> customData = state.getCustomData();
            c1651970syu.getClass();
            SubscribeGiftPackInfo subscribeGiftPackInfo = ((CustomData) AbstractC1652570szs.LIZIZ(customData)).getSubscribeGiftPackInfo();
            String entranceSchemeUrl = subscribeGiftPackInfo.getEntranceSchemeUrl();
            int leftScores = subscribeGiftPackInfo.getLeftScores();
            if (((CustomData) AbstractC1652570szs.LIZIZ(state.getCustomData())).getLockStatus() != GiftPreviewInfo.UNLOCKED) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            HashMap map = new HashMap();
            map.put("has_bought", str);
            map.put("card_number", String.valueOf(leftScores));
            LJJIIJZLJL(new OpenCustomBuyPage(C1636420sZp.LIZ(entranceSchemeUrl, map)));
            return;
        }
        if (!(action instanceof ClickCustomGiftIcon)) {
            return;
        }
        GiftExtraRepo giftExtraRepo = this.u;
        C1651860syj c1651860syj = this.v;
        if (c1651860syj != null && (iGift = c1651860syj.LIZ) != null) {
            id = iGift.getId();
        } else {
            id = 0;
        }
        GiftExtraInfo giftExtraInfoLJIIJ = giftExtraRepo.LJIIJ(id);
        if (giftExtraInfoLJIIJ == null) {
            return;
        }
        SubscribeGiftPackInfo subscribeGiftPackInfo2 = giftExtraInfoLJIIJ.getSubscribeGiftPackInfo();
        IGift iGiftLJIIIIZZ = GiftManagerKt.LJIIIIZZ(giftExtraInfoLJIIJ.getGiftId(), null);
        if (iGiftLJIIIIZZ != null && (giftPreviewInfo = iGiftLJIIIIZZ.getGiftPreviewInfo()) != null && giftPreviewInfo.getLockStatus() == GiftPreviewInfo.UNLOCKED) {
            if (subscribeGiftPackInfo2 != null && subscribeGiftPackInfo2.getLeftScores() > 0) {
                InterfaceC21118517ds<GiftCustomBarViewState, Boolean> interfaceC21118517dsIsSelected = state.isSelected();
                c1651970syu.getClass();
                if (((Boolean) AbstractC1652570szs.LIZIZ(interfaceC21118517dsIsSelected)).booleanValue()) {
                    C1651970syu.LJIIIZ(state.isSelected(), Boolean.FALSE);
                    return;
                } else {
                    C1651970syu.LJIIIZ(state.isSelected(), Boolean.TRUE);
                    return;
                }
            }
            C21198317qk.LIZ(R.string.__res_0x7f1194e8, 0);
            return;
        }
        C21198317qk.LIZ(R.string.__res_0x7f1194e6, 0);
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJJI(C21102717bK c21102717bK, MVIState mVIState, InterfaceC289520BGh action) {
        SubscribeGiftPackInfo subscribeGiftPackInfo;
        long lockStatus;
        GiftPreviewInfo giftPreviewInfo;
        GiftPreviewInfo giftPreviewInfo2;
        GiftPreviewInfo giftPreviewInfo3;
        GiftCustomBarViewState state = (GiftCustomBarViewState) mVIState;
        Intrinsics.checkNotNullParameter(c21102717bK, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(action, "action");
        C21108117cC c21108117cCLIZ = c21102717bK.LIZ();
        Object obj = 0;
        InterfaceC21117017dd interfaceC21117017dd = (InterfaceC21117017dd) c21108117cCLIZ.LIZ(c21108117cCLIZ.LIZIZ(c21108117cCLIZ.LIZJ(GiftPanelState.class), AFLambdaS402S0000000_43.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO)), AFLambdaS402S0000000_43.get$arr$(148)).LIZ.invoke();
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
                    if ((businessState instanceof GiftListBusinessState.GiftSelected) && ((GiftListBusinessState.GiftSelected) businessState).getIconModel() != null) {
                        C1651860syj iconModel = ((GiftListBusinessState.GiftSelected) businessState).getIconModel();
                        this.v = iconModel;
                        GiftExtraInfo giftExtraInfoLJIIJ = this.u.LJIIJ(iconModel.LIZ.getId());
                        if (giftExtraInfoLJIIJ != null && (subscribeGiftPackInfo = giftExtraInfoLJIIJ.getSubscribeGiftPackInfo()) != null) {
                            IGift iGiftLJIIIIZZ = GiftManagerKt.LJIIIIZZ(giftExtraInfoLJIIJ.getGiftId(), null);
                            IGift iGiftLJIIIIZZ2 = GiftManagerKt.LJIIIIZZ(subscribeGiftPackInfo.getRelatedGiftId(), null);
                            if (subscribeGiftPackInfo.getLeftScores() > 0 && iGiftLJIIIIZZ != null && (((giftPreviewInfo2 = iGiftLJIIIIZZ.getGiftPreviewInfo()) == null || giftPreviewInfo2.getLockStatus() != GiftPreviewInfo.UNLOCKED) && (giftPreviewInfo3 = iGiftLJIIIIZZ.getGiftPreviewInfo()) != null)) {
                                giftPreviewInfo3.setLockStatus(GiftPreviewInfo.UNLOCKED);
                            }
                            if (iGiftLJIIIIZZ2 != null) {
                                C1651970syu.LJIIIZ(state.getGiftName(), iGiftLJIIIIZZ2.getName());
                                InterfaceC21118517ds<GiftCustomBarViewState, IImageModel> giftImage = state.getGiftImage();
                                IImageModel image = iGiftLJIIIIZZ2.getImage();
                                if (image == null) {
                                    image = (IImageModel) ((FlexModel) C21248617yr.LIZLLL(IImageModel.class));
                                }
                                C1651970syu.LJIIIZ(giftImage, image);
                                InterfaceC21118517ds<GiftCustomBarViewState, CustomData> customData = state.getCustomData();
                                if (iGiftLJIIIIZZ != null && (giftPreviewInfo = iGiftLJIIIIZZ.getGiftPreviewInfo()) != null) {
                                    lockStatus = giftPreviewInfo.getLockStatus();
                                } else {
                                    lockStatus = GiftPreviewInfo.UNLOCKED;
                                }
                                C1651970syu.LJIIIZ(customData, new CustomData(subscribeGiftPackInfo, lockStatus));
                            }
                        }
                    }
                    c21102717bK.LIZIZ();
                }
            } finally {
                c21102717bK.LIZJ.put(interfaceC21117017dd, Integer.valueOf(abstractC21117617dj.c));
            }
        }
    }
}
