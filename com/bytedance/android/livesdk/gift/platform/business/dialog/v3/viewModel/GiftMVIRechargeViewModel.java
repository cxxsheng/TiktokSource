package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel;

import X.AbstractC21113517d4;
import X.C07VH;
import X.C1486800ogV;
import X.C1635900sYz;
import X.C1644670sn8;
import X.C1645230so2;
import X.C1645770sou;
import X.C1646450sq0;
import X.C1646760sqV;
import X.C1647510sri;
import X.C1647600srr;
import X.C1651290sxo;
import X.C1651970syu;
import X.C21108617cH;
import X.C21108717cI;
import X.C21109317cO;
import X.C21248617yr;
import X.C439460H4z;
import X.C633220Olp;
import X.C671520QFn;
import X.C774580UJx;
import X.C781420UeH;
import X.InterfaceC1162204Zt;
import X.InterfaceC1486810ogW;
import X.InterfaceC1635730sYi;
import X.InterfaceC1642330sjM;
import X.InterfaceC21118517ds;
import X.InterfaceC21148917im;
import X.InterfaceC289520BGh;
import android.content.Context;
import com.bytedance.android.anya.BaseMVIDataStore;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.profit.privilege.model.touch.GiftPanelTouchData;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.gift.platform.business.anchor.AnchorGiftPanelSource;
import com.bytedance.android.livesdk.gift.platform.business.config.DiamondConfig;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftDialogStateDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ClickRechargeView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftPanelState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftRechargeViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.OpenAnchorGiftPanel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.RechargeIconParams;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.RechargeInfoChange;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.RechargeViewParams;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.ALambdaS608S0200000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes27.dex */
public final class GiftMVIRechargeViewModel extends AbstractC21113517d4<GiftPanelState, GiftRechargeViewState, GiftAction> implements C07VH {
    public final DataCenter u;
    public final C1647600srr v;
    public final C1645770sou w;
    public final GiftDialogStateDataStore x;
    public boolean y;
    public final Set<BaseMVIDataStore<?>> z;

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final Set<BaseMVIDataStore<?>> LJIIIIZZ() {
        return this.z;
    }

    public static long LJJIJLIJ() {
        InterfaceC21148917im interfaceC21148917imRechargeCenter;
        IRechargeService iRechargeService = (IRechargeService) ServiceManager.getService(IRechargeService.class);
        if (iRechargeService != null && (interfaceC21148917imRechargeCenter = iRechargeService.rechargeCenter()) != null) {
            return interfaceC21148917imRechargeCenter.getAvailableDiamonds();
        }
        return 0L;
    }

    public static C1651290sxo LJJIL() {
        InterfaceC1162204Zt<? extends GiftPanelTouchData> interfaceC1162204ZtKL0;
        GiftPanelTouchData value;
        InterfaceC1635730sYi interfaceC1635730sYiLJIIIIZZ = C1635900sYz.LJIIIIZZ();
        if (interfaceC1635730sYiLJIIIIZZ != null && (interfaceC1162204ZtKL0 = interfaceC1635730sYiLJIIIIZZ.kL0()) != null && (value = interfaceC1162204ZtKL0.getValue()) != null) {
            return value.getRechargeButton();
        }
        return null;
    }

    @Override // X.C07VH
    public final void onStart() {
        Map<String, String> map;
        if (!C1646760sqV.LIZLLL()) {
            C1645770sou c1645770sou = this.w;
            long jLJJIJLIJ = LJJIJLIJ();
            C1651290sxo c1651290sxoLJJIL = LJJIL();
            if (c1651290sxoLJJIL != null) {
                map = c1651290sxoLJJIL.LIZJ;
            } else {
                map = null;
            }
            c1645770sou.LJJJJLI(0, jLJJIJLIJ, map);
        }
    }

    public final boolean LJJIJL() {
        boolean z;
        boolean zIsLogin = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).isLogin();
        if (((Boolean) C1646450sq0.LJIILJJIL.getValue(null, C1646450sq0.LIZ[13])).booleanValue() && !GiftUtilsKt.LJIILLIIL()) {
            z = true;
        } else {
            z = false;
        }
        if ((LJJIJLIJ() <= 0 && !this.y) || !zIsLogin || z) {
            return true;
        }
        return false;
    }

    public static boolean LJJIJIL() {
        boolean z;
        String idString;
        String anchorId;
        IRoom iRoomK6;
        IBaseUser iBaseUserM51;
        InterfaceC1642330sjM interfaceC1642330sjMLJIIIZ = GiftUtilsKt.LJIIIZ();
        if (interfaceC1642330sjMLJIIIZ != null && interfaceC1642330sjMLJIIIZ.isAnchor()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            InterfaceC1642330sjM interfaceC1642330sjMLJIIIZ2 = GiftUtilsKt.LJIIIZ();
            if (interfaceC1642330sjMLJIIIZ2 != null && (iBaseUserM51 = interfaceC1642330sjMLJIIIZ2.m51()) != null) {
                idString = iBaseUserM51.getIdString();
            } else {
                idString = null;
            }
            InterfaceC1642330sjM interfaceC1642330sjMLJIIIZ3 = GiftUtilsKt.LJIIIZ();
            if (interfaceC1642330sjMLJIIIZ3 != null && (iRoomK6 = interfaceC1642330sjMLJIIIZ3.k6()) != null) {
                anchorId = iRoomK6.getAnchorId();
            } else {
                anchorId = null;
            }
            if (!Intrinsics.areEqual(idString, anchorId)) {
                return false;
            }
        }
        if (!((Boolean) C671520QFn.LIZIZ.getValue(null, C671520QFn.LIZ[0])).booleanValue() || !(!StringsKt__StringsKt.isBlank((String) C671520QFn.LIZJ.getValue(null, r2[1])))) {
            return false;
        }
        return true;
    }

    public final RechargeIconParams LJJIZ() {
        DiamondConfig diamondConfig;
        int i;
        IImageModel iImageModel;
        if (LJJIJL()) {
            return new RechargeIconParams((IImageModel) ((FlexModel) C21248617yr.LIZLLL(IImageModel.class)), 0, 8);
        }
        C781420UeH c781420UeHLIZ = C1644670sn8.LIZ();
        GiftConfigKey giftConfigKey = GiftConfigKey.KEY_GIFT_DIALOG_DIAMOND;
        Lazy<DiamondConfig> lazy = DiamondConfig.LIZJ;
        Object objLIZJ = c781420UeHLIZ.LIZJ(giftConfigKey, C774580UJx.LIZ());
        if (objLIZJ instanceof DiamondConfig) {
            diamondConfig = (DiamondConfig) objLIZJ;
        } else {
            diamondConfig = null;
        }
        if (this.y) {
            i = 8;
        } else {
            i = 0;
        }
        if (diamondConfig == null || (iImageModel = diamondConfig.LIZ) == null) {
            iImageModel = (IImageModel) ((FlexModel) C21248617yr.LIZLLL(IImageModel.class));
        }
        return new RechargeIconParams(iImageModel, 0, i);
    }

    public final RechargeViewParams LJJJ() {
        float f;
        IText iText;
        if (LJJIJIL()) {
            return new RechargeViewParams("", R.color.__res_0x7f061f92, 0.0f, null, true);
        }
        if (LJJIJL()) {
            return new RechargeViewParams(C633220Olp.LIZ(), ((Number) C1644670sn8.LIZ().LIZJ(GiftConfigKey.KEY_GIFT_BOTTOM_RECHARGE_COLOR, Integer.valueOf(R.color.__res_0x7f061f92))).intValue(), 14.0f, null, false);
        }
        String strLIZ = C439460H4z.LIZ(LJJIJLIJ());
        if (this.y) {
            f = 14.0f;
            C1651290sxo c1651290sxoLJJIL = LJJIL();
            if (c1651290sxoLJJIL != null) {
                iText = c1651290sxoLJJIL.LIZ;
            }
            return new RechargeViewParams(strLIZ, R.color.__res_0x7f061f91, f, iText, false);
        }
        f = 16.0f;
        iText = null;
        return new RechargeViewParams(strLIZ, R.color.__res_0x7f061f91, f, iText, false);
    }

    @Override // X.InterfaceC21107017c1
    public final void LIZ(C21108617cH<GiftPanelState, GiftAction> c21108617cH) {
        Intrinsics.checkNotNullParameter(c21108617cH, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(84);
        ((ArrayList) c21108617cH.LIZ).add(new C21108717cI(this, aFLambdaS458S0000000_43, GiftAction.class));
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final MVIState LJII(C1651970syu c1651970syu) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        GiftRechargeViewState giftRechargeViewState = new GiftRechargeViewState();
        if (!LJJIJIL()) {
            DataCenter dataCenter = this.u;
            Boolean bool = Boolean.TRUE;
            Boolean bool2 = (Boolean) dataCenter.get("data_is_portrait", (String) bool);
            boolean zBooleanValue2 = false;
            if (bool2 != null) {
                zBooleanValue = bool2.booleanValue();
            } else {
                zBooleanValue = false;
            }
            if (GiftUtilsKt.LJIIL(zBooleanValue) == 2) {
                InterfaceC21118517ds<GiftRechargeViewState, Boolean> showIncomeToCoins = giftRechargeViewState.getShowIncomeToCoins();
                c1651970syu.getClass();
                C1651970syu.LJIIIZ(showIncomeToCoins, bool);
            }
            Boolean bool3 = (Boolean) this.u.get("data_is_portrait", (String) bool);
            if (bool3 != null) {
                zBooleanValue2 = bool3.booleanValue();
            }
            GiftUtilsKt.LJIIL(zBooleanValue2);
        }
        InterfaceC21118517ds<GiftRechargeViewState, RechargeViewParams> rechargeViewParams = giftRechargeViewState.getRechargeViewParams();
        RechargeViewParams rechargeViewParamsLJJJ = LJJJ();
        c1651970syu.getClass();
        C1651970syu.LJIIIZ(rechargeViewParams, rechargeViewParamsLJJJ);
        C1651970syu.LJIIIZ(giftRechargeViewState.getIconViewParams(), LJJIZ());
        return giftRechargeViewState;
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJJIIJ(C21109317cO c21109317cO, MVIState mVIState) {
        GiftRechargeViewState state = (GiftRechargeViewState) mVIState;
        Intrinsics.checkNotNullParameter(c21109317cO, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        c21109317cO.LJ(this.x.LJIIIZ(), new ALambdaS608S0200000_32(this, state, 9));
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJJII(C1651970syu c1651970syu, MVIState mVIState, InterfaceC289520BGh action) {
        InterfaceC1642330sjM interfaceC1642330sjMLJIIIZ;
        Context context;
        GiftRechargeViewState state = (GiftRechargeViewState) mVIState;
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof ClickRechargeView) {
            Map<String, String> map = null;
            this.v.LJII(new C1645230so2("click", "gift_recharge"), true, false, null);
            C1645770sou c1645770sou = this.w;
            c1645770sou.getClass();
            if (GiftUtilsKt.LJIILLIIL()) {
                c1645770sou.LJJLI("dou_coin_click", new LinkedHashMap(), true);
            }
            C1645770sou c1645770sou2 = this.w;
            long jLJJIJLIJ = LJJIJLIJ();
            C1651290sxo c1651290sxoLJJIL = LJJIL();
            if (c1651290sxoLJJIL != null) {
                map = c1651290sxoLJJIL.LIZJ;
            }
            c1645770sou2.LJJJJLI(1, jLJJIJLIJ, map);
            return;
        }
        if (action instanceof RechargeInfoChange) {
            InterfaceC21118517ds<GiftRechargeViewState, RechargeViewParams> rechargeViewParams = state.getRechargeViewParams();
            RechargeViewParams rechargeViewParamsLJJJ = LJJJ();
            c1651970syu.getClass();
            C1651970syu.LJIIIZ(rechargeViewParams, rechargeViewParamsLJJJ);
            C1651970syu.LJIIIZ(state.getIconViewParams(), LJJIZ());
            return;
        }
        if (!(action instanceof OpenAnchorGiftPanel) || (interfaceC1642330sjMLJIIIZ = GiftUtilsKt.LJIIIZ()) == null || (context = interfaceC1642330sjMLJIIIZ.getContext()) == null) {
            return;
        }
        ((C1647510sri) C1486800ogV.LIZ(C1647510sri.class)).LIZ(context, AnchorGiftPanelSource.UserGiftPanel, AFLambdaS330S0000000_32.get$arr$(145), AFLambdaS330S0000000_32.get$arr$(146));
    }

    public GiftMVIRechargeViewModel(DataCenter dataCenter, C1647600srr openDialogService, C1645770sou giftPanelLogService, GiftDialogStateDataStore giftDialogStateDataStore) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(openDialogService, "openDialogService");
        Intrinsics.checkNotNullParameter(giftPanelLogService, "giftPanelLogService");
        Intrinsics.checkNotNullParameter(giftDialogStateDataStore, "giftDialogStateDataStore");
        this.u = dataCenter;
        this.v = openDialogService;
        this.w = giftPanelLogService;
        this.x = giftDialogStateDataStore;
        this.z = SetsKt__SetsJVMKt.setOf(giftDialogStateDataStore);
    }
}
