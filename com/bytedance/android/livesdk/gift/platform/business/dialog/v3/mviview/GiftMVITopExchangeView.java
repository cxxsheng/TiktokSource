package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview;

import X.AbstractC21106817bz;
import X.C07Y1;
import X.C1486800ogV;
import X.C1546310qEU;
import X.C1635900sYz;
import X.C1647430sra;
import X.C17AI;
import X.C17MI;
import X.C17NE;
import X.C17OA;
import X.C17Q7;
import X.C17R5;
import X.C17ZJ;
import X.C17ZK;
import X.C21108817cJ;
import X.C21108917cK;
import X.C21111217ch;
import X.C21142717hm;
import X.InterfaceC21118517ds;
import Y.AConsumerS130S0100000_43;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftPanelState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopExchangeViewState;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftPanelScope;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class GiftMVITopExchangeView extends AbstractC21106817bz<GiftPanelState, GiftTopExchangeViewState, GiftAction> {
    public final Context LJII;
    public final ViewGroup LJIIIIZZ;
    public C17MI LJIIIZ;
    public final CompositeDisposable LJIIJ;
    public int LJIIJJI;

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJIIIIZZ() {
        C17R5 c17r5LIZLLL = C1635900sYz.LIZLLL();
        if (c17r5LIZLLL != null) {
            c17r5LIZLLL.ge0(true);
        }
        this.LJIIJ.clear();
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJI() {
        this.LJIIIIZZ.setVisibility(8);
        this.LJIIJ.add(((IRechargeService) ServiceManager.LJIIJ(IRechargeService.class)).rechargeCenter().observeExchangeInfo().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 324), 170)));
    }

    @Override // X.InterfaceC21107417c5
    public final void LIZ(C21108917cK<GiftPanelState> c21108917cK) {
        Intrinsics.checkNotNullParameter(c21108917cK, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(41);
        ((ArrayList) c21108917cK.LIZ).add(new C21108817cJ(this, aFLambdaS458S0000000_43));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LIZIZ(C21111217ch c21111217ch, MVIState mVIState) {
        Object objLJFF;
        String str;
        Integer numValueOf;
        GiftTopExchangeViewState state = (GiftTopExchangeViewState) mVIState;
        Intrinsics.checkNotNullParameter(c21111217ch, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC21118517ds<GiftTopExchangeViewState, Integer> giftPanelType = state.getGiftPanelType();
        Object objLIZ = c21111217ch.LIZJ.LIZ(giftPanelType);
        if (objLIZ != null) {
            c21111217ch.LIZIZ.LIZ.invoke(giftPanelType);
            int iIntValue = ((Number) objLIZ).intValue();
            if (iIntValue != 0) {
                int i = this.LJIIJJI;
                if (iIntValue == i && i == 1) {
                    this.LJIIJJI = iIntValue;
                    return;
                }
                if (C17Q7.LIZIZ(this.LJII)) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.LJIIIIZZ);
                    this.LJIIIIZZ.setVisibility(0);
                    C17R5 c17r5LIZLLL = C1635900sYz.LIZLLL();
                    if (c17r5LIZLLL != null) {
                        c17r5LIZLLL.ge0(false);
                    }
                    C17ZK.j4.getClass();
                    GiftPanelScope giftPanelScopeLIZ = C17ZJ.LIZ();
                    if (giftPanelScopeLIZ != null) {
                        ScopeManager.LIZ.getClass();
                        objLJFF = ScopeManager.LJFF(giftPanelScopeLIZ, C1647430sra.class);
                    } else {
                        objLJFF = null;
                    }
                    C1647430sra c1647430sra = (C1647430sra) objLJFF;
                    if (c1647430sra != null && (numValueOf = Integer.valueOf(c1647430sra.LIZIZ())) != null && (numValueOf.intValue() == 2 || numValueOf.intValue() == 4 || numValueOf.intValue() == 8 || numValueOf.intValue() == 1024)) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    C07Y1 c07y1 = new C07Y1((String) C17OA.LJ.getValue(null, C17OA.LIZ[3]));
                    C07Y1 c07y1LIZLLL = c07y1.LIZLLL("url");
                    c07y1LIZLLL.LIZIZ("is_receiver_show", str);
                    c07y1LIZLLL.LIZIZ("hide_cash_exchange", String.valueOf(((IRechargeService) ServiceManager.LJIIJ(IRechargeService.class)).rechargeCenter().getExchangeInfo().getHideCashExchange()));
                    c07y1LIZLLL.LIZIZ("hide_combine_exchange", String.valueOf(((IRechargeService) ServiceManager.LJIIJ(IRechargeService.class)).rechargeCenter().getExchangeInfo().getHideCombineExchange()));
                    c07y1.LIZIZ.put("url", c07y1LIZLLL);
                    C21142717hm c21142717hmBD = ((C17AI) C1486800ogV.LIZ(C17AI.class)).bD(this.LJII, c07y1.LIZJ(), AFLambdaS402S0000000_43.get$arr$(109));
                    this.LJIIIZ = c21142717hmBD;
                    if (c21142717hmBD == null) {
                        return;
                    }
                    this.LJIIIIZZ.addView((View) c21142717hmBD.b);
                    C17NE<?> c17neM8 = c21142717hmBD.m8();
                    if (c17neM8 == null) {
                        return;
                    }
                    ((C1546310qEU) c17neM8).load(null, null);
                    return;
                }
                this.LJIIIIZZ.setVisibility(8);
            }
        }
    }

    public GiftMVITopExchangeView(Context context, ViewGroup containerView, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LJII = context;
        this.LJIIIIZZ = containerView;
        this.LJIIJ = new CompositeDisposable();
    }
}
