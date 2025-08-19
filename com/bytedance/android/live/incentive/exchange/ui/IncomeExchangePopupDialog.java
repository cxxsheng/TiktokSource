package com.bytedance.android.live.incentive.exchange.ui;

import X.C1148680ft9;
import X.C1148750ftG;
import X.C1486800ogV;
import X.C1643180skj;
import X.C17HY;
import X.C21177617nP;
import X.C21189517pK;
import X.C21190317pS;
import X.C21190417pT;
import X.C21223317um;
import X.InterfaceC21148917im;
import Y.AConsumerS130S0100000_43;
import Y.AFunctionS475S0100000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS204S0200000_43;
import Y.AObjectS2S0200100_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import Y.AObjectS4S0000100_43;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatDialog;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.incentive.balance.UpdateReason;
import com.bytedance.android.live.incentive.balance.gemstone.DiamondExchangeResponse;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.TypesJVMKt;

/* loaded from: classes39.dex */
public final class IncomeExchangePopupDialog extends AppCompatDialog {
    public static final C21190317pS Companion = new Object() { // from class: X.17pS
    };
    public final CompositeDisposable cd;
    public final Lazy rechargeCenter$delegate;
    public C21189517pK viewHolder;

    private final InterfaceC21148917im getRechargeCenter() {
        return (InterfaceC21148917im) this.rechargeCenter$delegate.getValue();
    }

    public static final InterfaceC21148917im rechargeCenter_delegate$lambda$10() {
        IService service = ServiceManager.getService(IRechargeService.class);
        Intrinsics.checkNotNull(service);
        return ((IRechargeService) service).rechargeCenter();
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onStop() {
        super.onStop();
        this.cd.clear();
    }

    private final void initViews() {
        setContentView(R.layout.__res_0x7f0d3c4f);
        View viewFindViewById = findViewById(R.id.hz_);
        Intrinsics.checkNotNull(viewFindViewById);
        this.viewHolder = new C21189517pK((ViewGroup) viewFindViewById);
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initViews();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IncomeExchangePopupDialog(Context context) {
        super(context, R.style.__res_0x7f120bfa);
        Intrinsics.checkNotNullParameter(context, "context");
        this.cd = new CompositeDisposable();
        this.rechargeCenter$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new AObjectS46S0000000_43(345));
    }

    private final void doExchange(C21177617nP c21177617nP) {
        long j = c21177617nP.LIZ.LIZJ;
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        c1643180skj.LIZIZ("diamond_count", String.valueOf(j));
        c1643180skj.LIZIZ("exchange_type", ProfileManager.VERSION);
        Observable map = ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/wallet_api/diamond_exchange/", TypesJVMKt.getJavaType(Reflection.typeOf(DiamondExchangeResponse.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ).map(new AFunctionS475S0100000_43((Object) new AObjectS134S0000000_43(117), 73));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        RxUtilKt.LIZIZ(RxUtilKt.LJ(map).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS2S0200100_43(this, c21177617nP, j, 17), 771), new AConsumerS130S0100000_43((Object) new AObjectS204S0200000_43(c21177617nP, this, 73), 772)), this.cd);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x017e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bindData(final X.C21177617nP r18) {
        /*
            Method dump skipped, instructions count: 390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.incentive.exchange.ui.IncomeExchangePopupDialog.bindData(X.17nP):void");
    }

    private final void logExchangeSuccess(C21177617nP c21177617nP, long j) {
        C1148750ftG.LIZ(c21177617nP, "livesdk_exchange_success", new AObjectS4S0000100_43(j, 9));
    }

    public static final Unit bindData$lambda$1$lambda$0(C21177617nP c21177617nP, C1148680ft9 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C1148750ftG.LIZIZ(it, "deal_diamond_num", String.valueOf(c21177617nP.LIZ.LIZJ));
        C1148750ftG.LIZIZ(it, "click_type", "close");
        return Unit.INSTANCE;
    }

    public static final Unit bindData$lambda$3$lambda$2(C21177617nP c21177617nP, C1148680ft9 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C1148750ftG.LIZIZ(it, "deal_diamond_num", String.valueOf(c21177617nP.LIZ.LIZJ));
        C1148750ftG.LIZIZ(it, "click_type", "confirm");
        return Unit.INSTANCE;
    }

    public static final Unit bindData$lambda$5(C21177617nP c21177617nP, C1148680ft9 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C1148750ftG.LIZIZ(it, "deal_diamond_num", String.valueOf(c21177617nP.LIZ.LIZJ));
        return Unit.INSTANCE;
    }

    public static final Unit logExchangeSuccess$lambda$11(long j, C1148680ft9 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C1148750ftG.LIZIZ(it, "deal_diamond_num", String.valueOf(j));
        C1148750ftG.LIZIZ(it, "exchange_source", "exchange_popup");
        return Unit.INSTANCE;
    }

    private final void updateBalanceAfterExchange(C21177617nP c21177617nP, long j) {
        long availableDiamonds = getRechargeCenter().getAvailableDiamonds();
        long j2 = availableDiamonds + j;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updating local diamond amount: ");
        sb.append(availableDiamonds);
        sb.append(" + ");
        sb.append(j);
        sb.append(" = ");
        sb.append(j2);
        C21223317um.LIZLLL("Incentive/IncomeExchangePopupDialog", StringBuilderCache.release(sb));
        getRechargeCenter().setAvailableDiamonds(j2);
        getRechargeCenter().sync("exchange");
        c21177617nP.LIZIZ.LIZLLL(new C21190417pT(UpdateReason.AfterExchange)).subscribe();
    }

    public static final void bindData$lambda$1(C21177617nP c21177617nP, IncomeExchangePopupDialog incomeExchangePopupDialog, View view) {
        C1148750ftG.LIZ(c21177617nP, "livesdk_excitation_exchange_popup_click", new AObjectS332S0100000_43(c21177617nP, 428));
        incomeExchangePopupDialog.cancel();
    }

    public static final Unit doExchange$lambda$8(C21177617nP c21177617nP, IncomeExchangePopupDialog incomeExchangePopupDialog, Throwable th) {
        C21223317um.LIZIZ("Incentive/IncomeExchangePopupDialog", "call exchange api failed", th);
        Intrinsics.checkNotNull(th);
        c21177617nP.LIZIZ(th);
        incomeExchangePopupDialog.dismiss();
        return Unit.INSTANCE;
    }

    public static final Unit bindData$lambda$3(C21189517pK c21189517pK, C21177617nP c21177617nP, IncomeExchangePopupDialog incomeExchangePopupDialog, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c21189517pK.LJFF.setEnabled(false);
        C1148750ftG.LIZ(c21177617nP, "livesdk_excitation_exchange_popup_click", new AObjectS332S0100000_43(c21177617nP, 426));
        incomeExchangePopupDialog.doExchange(c21177617nP);
        return Unit.INSTANCE;
    }

    public static final Unit doExchange$lambda$6(IncomeExchangePopupDialog incomeExchangePopupDialog, C21177617nP c21177617nP, long j, DiamondExchangeResponse diamondExchangeResponse) {
        C21223317um.LIZLLL("Incentive/IncomeExchangePopupDialog", "call exchange api succeeded");
        incomeExchangePopupDialog.updateBalanceAfterExchange(c21177617nP, j);
        incomeExchangePopupDialog.logExchangeSuccess(c21177617nP, j);
        c21177617nP.LIZLLL(j);
        incomeExchangePopupDialog.dismiss();
        return Unit.INSTANCE;
    }
}
