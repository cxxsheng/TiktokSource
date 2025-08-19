package X;

import com.bytedance.android.live.incentive.balance.gemstone.DiamondExchangeResponse;
import com.bytedance.android.live.incentive.balance.gemstone.MyIncomeResponse;
import com.bytedance.android.live.recharge.exchange.model.GetAutoExchangeStatusResult;
import com.bytedance.android.live.recharge.exchange.model.IGetAutoExchangeStatusResult;
import com.bytedance.android.live.recharge.model.diamond.IDiamondExtra;
import com.bytedance.android.live.recharge.platform.business.model.IIncomeRebateData;
import com.bytedance.android.live.recharge.platform.business.model.ITaskGoldRewardResult;
import com.bytedance.android.live.recharge.platform.business.model.diamond.CouponBarInfo;
import com.bytedance.android.live.recharge.platform.business.model.diamond.DiamondCouponInfo;
import com.bytedance.android.live.recharge.platform.business.model.diamond.ICustomDiamond;
import com.bytedance.android.live.recharge.platform.business.model.diamond.IMainCustomDiamond;
import com.bytedance.android.live.recharge.platform.business.model.diamond.IPanelExtraInfo;
import com.bytedance.android.live.recharge.platform.business.model.diamond.MetricsTags;
import com.bytedance.android.live.recharge.platform.business.model.diamond.PreCalcPromotionResult;
import com.bytedance.android.live.recharge.platform.business.model.exchange.IDiamondExchangeDataHs;
import com.bytedance.android.live.recharge.platform.business.model.exchange.IExchangeResultRevenueInfo;
import com.bytedance.android.live.recharge.platform.business.model.exchange.IIncomeExchangeDataDy;
import com.bytedance.android.live.recharge.platform.business.model.income.IIncomeBalanceInfoDy;
import com.bytedance.android.live.recharge.platform.business.model.income.IIncomeBalanceInfoHs;
import com.bytedance.android.live.recharge.platform.model.DiamondBuyPanelSignInfoData;
import com.bytedance.android.live.recharge.platform.model.DiamondExtraInfo;
import com.bytedance.android.live.recharge.platform.model.DiamondExtraListResult;
import com.bytedance.android.live.recharge.platform.model.IMainChargeDeal;
import com.bytedance.android.live.recharge.platform.model.RechargeBannerInfo;
import com.bytedance.android.live.recharge.platform.model.SignData;
import com.bytedance.android.live.recharge.platform.model.WalletInfo__ProtoDecoder;
import com.bytedance.android.live.wallet.model.CJOrderInfo__ProtoDecoder;
import com.bytedance.android.live.wallet.model.WalletCouponDetailBean__ProtoDecoder;
import com.bytedance.android.live.wallet.model.queryorder.CheckOrderData__ProtoDecoder;
import com.bytedance.android.live.wallet.model.queryorder.IMainQueryOrderExtra;
import com.bytedance.android.live.wallet.model.queryorder.IQueryOrderExtra;
import com.bytedance.android.live.wallet.model.queryorder.QueryOrderExtra;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.17mS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21171717mS extends AbstractC21246917ya {
    public static final C2417109Sk LJ;
    public static final C21171717mS LJFF = new C21171717mS();
    public final Set<Class<?>> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Class[]{C21186717os.class, C0A4W.class, C19913212ox.class, C1478990oTu.class, DiamondExtraListResult.class, DiamondExtraInfo.class, RechargeBannerInfo.class, DiamondBuyPanelSignInfoData.class, SignData.class, ICustomDiamond.class, IDiamondExtra.class, IPanelExtraInfo.class, CouponBarInfo.class, MetricsTags.class, IIncomeRebateData.class, ITaskGoldRewardResult.class, DiamondCouponInfo.class, PreCalcPromotionResult.class, IExchangeResultRevenueInfo.class, IDiamondExchangeDataHs.class, IIncomeExchangeDataDy.class, IIncomeBalanceInfoDy.class, IIncomeBalanceInfoHs.class, DiamondExchangeResponse.class, MyIncomeResponse.class, MyIncomeResponse.Balance.class, IMainCustomDiamond.class, IMainChargeDeal.class, IMainQueryOrderExtra.class, InterfaceC21152717jO.class, InterfaceC21165717lU.class, InterfaceC21177117nK.class, InterfaceC21147417iX.class, InterfaceC21147217iV.class, InterfaceC21171617mR.class, InterfaceC21178917nc.class, InterfaceC21177217nL.class, InterfaceC21173817mn.class, InterfaceC21181517o2.class, InterfaceC21153417jV.class, InterfaceC21153817jZ.class, C21164617lJ.class, C21167717lo.class, C21171817mT.class, C1580540r7h.class, C0A46.class, C0A4S.class, IQueryOrderExtra.class, QueryOrderExtra.class, IGetAutoExchangeStatusResult.class, GetAutoExchangeStatusResult.class});
    public final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"webcast.api.wallet.InfoResult.InfoData", "webcast.api.wallet.QueryOrderResult.CouponDetailData", "webcast.api.wallet.QueryOrderResult.ChargeOrderData", "webcast.api.wallet.DiamondBuyResult.DiamondBuyData", "webcast.api.diamond.DiamondExtraResponse.Data", "webcast.data.DiamondExtra", "webcast.data.BannerRechargeInfo", "webcast.api.wallet.DiamondBuyPanelSignInfoResult.DiamondBuyPanelSignInfoData", "webcast.api.wallet.DiamondBuyPanelSignInfoResult.SignData", "webcast.data.CustomizedDiamond", "webcast.api.diamond.DiamondExtra", "webcast.data.DiamondBuyPanelExtraInfo", "webcast.data.DiamondBuyPanelExtraInfo.CouponBarInfo", "webcast.data.DiamondBuyPanelExtraInfo.MetricsTags", "webcast.api.wallet.QueryIncomeResult.CoinRebateStruct", "webcast.api.growth.taskcenter.GetGoldRewardResponse.ResponseData", "webcast.data.DiamondCouponInfo", "webcast.api.wallet.PreCalcPromotionPriceResult.Data", "webcast.api.wallet.IncomeExchangeResult.MarketingData", "webcast.api.wallet.DiamondExchangeResult.DiamondExchangeData", "webcast.api.wallet.IncomeExchangeResult.IncomeExchangeData", "webcast.api.wallet.QueryIncomeResult.QueryIncomeBalance", "webcast.api.wallet.QueryFlameIncomeResult.QueryFlameIncomeBalance", "webcast.api.growth.taskcenter.MyIncomeResponse.ResponseData", "webcast.api.growth.taskcenter.MyIncomeResponse.Balance", "webcast.data.Diamond", "webcast.api.wallet.QueryOrderResult.ChargeOrderExtra", "__serializable_object__.com.bytedance.android.live.recharge.config.CustomRechargeOneStepConfig", "__serializable_object__.com.bytedance.android.live.recharge.deal.aio.AioDeal", "__serializable_object__.com.bytedance.android.live.recharge.deal.aio.CreateCustomDealRequest", "__serializable_object__.com.bytedance.android.live.recharge.model.NoPasswordFansConfig", "__serializable_object__.com.bytedance.android.live.recharge.model.RechargePanelDynamicConfig", "__serializable_object__.com.bytedance.android.live.recharge.order.aio.BuyDiamondRequest", "__serializable_object__.com.bytedance.android.live.recharge.order.aio.OneStepPayOption", "__serializable_object__.com.bytedance.android.live.recharge.order.aio.RechargeCouponOption", "__serializable_object__.com.bytedance.android.live.recharge.order.aio.CommonOrderOption", "__serializable_object__.com.bytedance.android.live.recharge.order.aio.NoPasswordOrderOption", "__serializable_object__.com.bytedance.android.live.recharge.panel.aio.RechargeCommonParams", "__serializable_object__.com.bytedance.android.live.recharge.panel.dynamic.GiftRechargeParams", "webcast.api.diamond.ListResult.ListResultExtra", "webcast.api.wallet.IncomeExchangeResult.ResponseExtra", "webcast.api.wallet.QueryIncomeResult.QueryIncomeResultExtra", "webcast.api.wallet.TrialExchangeIncomeResult.ResultData", "webcast.api.growth.taskcenter.GetAutoExchangeStatusResponse.ResponseData"});

    @Override // X.AbstractC21246917ya
    public final Set<String> LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC21246917ya
    public final Set<Class<?>> LIZJ() {
        return this.LIZJ;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.09Sk] */
    static {
        final int i = 0;
        LJ = new AbstractC21247017yb(i) { // from class: X.09Sk
            @Override // X.AbstractC21247017yb
            public final AbstractC21246917ya LIZ() {
                return C21171717mS.LJFF;
            }
        };
    }

    @Override // X.AbstractC21246917ya
    public final Map<Class<?>, InterfaceC21248117ym<?>> LIZ() {
        WalletInfo__ProtoDecoder.Companion.getClass();
        WalletCouponDetailBean__ProtoDecoder.Companion.getClass();
        CheckOrderData__ProtoDecoder.Companion.getClass();
        CJOrderInfo__ProtoDecoder.Companion.getClass();
        DiamondExtraListResult.Companion.getClass();
        DiamondExtraInfo.Companion.getClass();
        RechargeBannerInfo.Companion.getClass();
        DiamondBuyPanelSignInfoData.Companion.getClass();
        SignData.Companion.getClass();
        ICustomDiamond.Companion.getClass();
        IDiamondExtra.Companion.getClass();
        IPanelExtraInfo.Companion.getClass();
        CouponBarInfo.Companion.getClass();
        MetricsTags.Companion.getClass();
        IIncomeRebateData.Companion.getClass();
        ITaskGoldRewardResult.Companion.getClass();
        DiamondCouponInfo.Companion.getClass();
        PreCalcPromotionResult.Companion.getClass();
        IExchangeResultRevenueInfo.Companion.getClass();
        IDiamondExchangeDataHs.Companion.getClass();
        IIncomeExchangeDataDy.Companion.getClass();
        IIncomeBalanceInfoDy.Companion.getClass();
        IIncomeBalanceInfoHs.Companion.getClass();
        DiamondExchangeResponse.Companion.getClass();
        MyIncomeResponse.Companion.getClass();
        MyIncomeResponse.Balance.Companion.getClass();
        IMainCustomDiamond.Companion.getClass();
        IMainChargeDeal.Companion.getClass();
        IMainQueryOrderExtra.Companion.getClass();
        InterfaceC21152717jO.LJJJLL.getClass();
        InterfaceC21165717lU.LJJJLZIJ.getClass();
        InterfaceC21177117nK.LJJJZ.getClass();
        InterfaceC21147417iX.LJJL.getClass();
        InterfaceC21147217iV.LJJLI.getClass();
        InterfaceC21171617mR.LJJLIIIIJ.getClass();
        InterfaceC21178917nc.LJJLIIIJJI.getClass();
        InterfaceC21177217nL.LJJLIIIJJIZ.getClass();
        InterfaceC21173817mn.LJJLIIIJ.getClass();
        InterfaceC21181517o2.LJJLIIIJILLIZJL.getClass();
        InterfaceC21153417jV.LJJLIIIJL.getClass();
        InterfaceC21153817jZ.LJJLIIIJLJLI.getClass();
        QueryOrderExtra.Companion.getClass();
        InterfaceC21248117ym<QueryOrderExtra> interfaceC21248117ym = QueryOrderExtra.META;
        GetAutoExchangeStatusResult.Companion.getClass();
        InterfaceC21248117ym<GetAutoExchangeStatusResult> interfaceC21248117ym2 = GetAutoExchangeStatusResult.META;
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(C21186717os.class, WalletInfo__ProtoDecoder.META), TuplesKt.to(C0A4W.class, WalletCouponDetailBean__ProtoDecoder.META), TuplesKt.to(C19913212ox.class, CheckOrderData__ProtoDecoder.META), TuplesKt.to(C1478990oTu.class, CJOrderInfo__ProtoDecoder.META), TuplesKt.to(DiamondExtraListResult.class, C17ZS.LIZJ), TuplesKt.to(DiamondExtraInfo.class, C17ZR.LIZLLL), TuplesKt.to(RechargeBannerInfo.class, C21236017wp.LJIIZILJ), TuplesKt.to(DiamondBuyPanelSignInfoData.class, C21171917mU.LJ), TuplesKt.to(SignData.class, C21172217mX.LIZJ), TuplesKt.to(ICustomDiamond.class, C21182017o7.LJIIIIZZ), TuplesKt.to(IDiamondExtra.class, C21172317mY.LIZLLL), TuplesKt.to(IPanelExtraInfo.class, C21148817il.LJIIIIZZ), TuplesKt.to(CouponBarInfo.class, C21148717ik.LJFF), TuplesKt.to(MetricsTags.class, C21157317k8.LIZJ), TuplesKt.to(IIncomeRebateData.class, C21177317nM.LJ), TuplesKt.to(ITaskGoldRewardResult.class, C21172517ma.LIZJ), TuplesKt.to(DiamondCouponInfo.class, C21208717sQ.LJIIJ), TuplesKt.to(PreCalcPromotionResult.class, C21096117aG.LIZLLL), TuplesKt.to(IExchangeResultRevenueInfo.class, C21186617or.LJFF), TuplesKt.to(IDiamondExchangeDataHs.class, C21176917nI.LJFF), TuplesKt.to(IIncomeExchangeDataDy.class, C0A7L.LIZLLL), TuplesKt.to(IIncomeBalanceInfoDy.class, C21177417nN.LJII), TuplesKt.to(IIncomeBalanceInfoHs.class, C21178017nT.LJ), TuplesKt.to(DiamondExchangeResponse.class, C21177017nJ.LJFF), TuplesKt.to(MyIncomeResponse.class, C21189217pH.LIZJ), TuplesKt.to(MyIncomeResponse.Balance.class, C21189317pI.LJ), TuplesKt.to(IMainCustomDiamond.class, C21173517mk.LIZJ), TuplesKt.to(IMainChargeDeal.class, C21173617ml.LIZJ), TuplesKt.to(IMainQueryOrderExtra.class, C0A4Y.LIZJ), TuplesKt.to(InterfaceC21152717jO.class, C21152817jP.LJFF), TuplesKt.to(InterfaceC21165717lU.class, C21182117o8.LJIIIZ), TuplesKt.to(InterfaceC21177117nK.class, C21172017mV.LJ), TuplesKt.to(InterfaceC21147417iX.class, C21147317iW.LIZLLL), TuplesKt.to(InterfaceC21147217iV.class, C21147517iY.LJIIIIZZ), TuplesKt.to(InterfaceC21171617mR.class, C21173917mo.LJIIIIZZ), TuplesKt.to(InterfaceC21178917nc.class, C21172417mZ.LIZLLL), TuplesKt.to(InterfaceC21177217nL.class, C21172117mW.LJ), TuplesKt.to(InterfaceC21173817mn.class, C21174017mp.LJFF), TuplesKt.to(InterfaceC21181517o2.class, C21174117mq.LIZJ), TuplesKt.to(InterfaceC21153417jV.class, C21169917mA.LJIIIIZZ), TuplesKt.to(InterfaceC21153817jZ.class, C21199017qr.LJIIIIZZ), TuplesKt.to(C21164617lJ.class, C21164617lJ.u), TuplesKt.to(C21167717lo.class, C21167717lo.e), TuplesKt.to(C21171817mT.class, C21171817mT.f), TuplesKt.to(C1580540r7h.class, C1580540r7h.d), TuplesKt.to(C0A46.class, C0A46.d), TuplesKt.to(C0A4S.class, C0A4S.j), TuplesKt.to(IQueryOrderExtra.class, interfaceC21248117ym), TuplesKt.to(QueryOrderExtra.class, interfaceC21248117ym), TuplesKt.to(IGetAutoExchangeStatusResult.class, interfaceC21248117ym2), TuplesKt.to(GetAutoExchangeStatusResult.class, interfaceC21248117ym2));
    }
}
