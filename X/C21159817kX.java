package X;

import Y.AConsumerS117S0100000_30;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS179S0300000_43;
import Y.AObjectS204S0200000_43;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayAlipayAuthCallback;
import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.incentive.core.IncentiveScope;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.recharge.core.RechargeScope;
import com.bytedance.android.live.recharge.exchange.IAutoExchangeService;
import com.bytedance.android.live.recharge.exchange.trace.ExchangeTraceBusinessScene;
import com.bytedance.android.live.recharge.exchange.trace.ExchangeTraceKey;
import com.bytedance.android.live.recharge.order.BusinessType;
import com.bytedance.android.live.recharge.order.Order;
import com.bytedance.android.live.recharge.panel.dynamic.DynamicRechargePanelScope;
import com.bytedance.android.live.recharge.platform.business.IExchangeStatusService;
import com.bytedance.android.live.recharge.platform.core.scope.RechargePanelScope;
import com.bytedance.android.live.recharge.platform.model.NoPasswordPayType;
import com.bytedance.android.live.recharge.platform.service.IExchangeService;
import com.bytedance.android.live.recharge.platform.service.PayService;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revenue.core.scope.RevenueInstanceScope;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.live.wallet.platform.jsbridge.methods.AuthCertifiFromFinanceMethod;
import com.bytedance.android.live.wallet.platform.jsbridge.methods.AuthToFinanceMethod;
import com.bytedance.android.live.wallet.platform.jsbridge.methods.CJModalViewMethod;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdkapi.depend.model.ChargeDeal;
import com.bytedance.android.livesdkapi.depend.model.CustomChargeDeal;
import com.bytedance.android.livesdkapi.depend.model.IChargeDeal;
import com.bytedance.android.livesdkapi.depend.model.wallet.DetailChargeDeal;
import com.bytedance.android.scope.internal.ModuleManifest;
import com.bytedance.android.scope.internal.ServiceDescriptor;
import com.bytedance.android.scope.internal.ServiceFactory;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.17kX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21159817kX implements ModuleManifest, ServiceFactory {
    public static final C21159817kX LIZIZ = new C21159817kX();
    public final ServiceDescriptor[] LIZ = {new ServiceDescriptor(C21180117no.class, Collections.singleton(InterfaceC21181217nz.class), this, 0), new ServiceDescriptor(C21160817kh.class, Collections.singleton(InterfaceC921790ZzC.class), this, 1), new ServiceDescriptor(C21177817nR.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{InterfaceC21162017kt.class, InterfaceC21186817ot.class}), this, 2), new ServiceDescriptor(C21177917nS.class, Collections.singleton(InterfaceC21178517nY.class), this, 3), new ServiceDescriptor(C21162817l1.class, Collections.singleton(AnonymousClass0781.class), this, 4), new ServiceDescriptor(C21161117kk.class, SetsKt__SetsKt.emptySet(), this, 5), new ServiceDescriptor(C17Q2.class, Collections.singleton(InterfaceC21145717iG.class), this, 6), new ServiceDescriptor(C21170217mD.class, Collections.singleton(InterfaceC21176817nH.class), this, 7), new ServiceDescriptor(C17OG.class, Collections.singleton(InterfaceC21145317iC.class), this, 8), new ServiceDescriptor(C21144617i5.class, Collections.singleton(InterfaceC21144717i6.class), this, 9), new ServiceDescriptor(C21169417m5.class, Collections.singleton(InterfaceC21181817o5.class), this, 10), new ServiceDescriptor(C21160017kZ.class, Collections.singleton(C17MY.class), this, 11), new ServiceDescriptor(C21161017kj.class, SetsKt__SetsKt.emptySet(), this, 12), new ServiceDescriptor(C17OD.class, Collections.singleton(IAutoExchangeService.class), this, 13), new ServiceDescriptor(C21167517lm.class, Collections.singleton(InterfaceC21163417l7.class), this, 14), new ServiceDescriptor(C1418190mtq.class, SetsKt__SetsKt.emptySet(), this, 15), new ServiceDescriptor(C21169817m9.class, Collections.singleton(InterfaceC21163517l8.class), this, 16), new ServiceDescriptor(C21167017lh.class, Collections.singleton(IExchangeService.class), this, 17), new ServiceDescriptor(C21149017in.class, Collections.singleton(InterfaceC21149817iv.class), this, 18), new ServiceDescriptor(C21160717kg.class, SetsKt__SetsKt.emptySet(), this, 19), new ServiceDescriptor(C21174617mv.class, Collections.singleton(InterfaceC21182517oC.class), this, 20), new ServiceDescriptor(C21169317m4.class, Collections.singleton(InterfaceC21181917o6.class), this, 21), new ServiceDescriptor(C21159117kQ.class, Collections.singleton(InterfaceC21159017kP.class), this, 22), new ServiceDescriptor(C21174717mw.class, Collections.singleton(InterfaceC21154317je.class), this, 23), new ServiceDescriptor(C21153517jW.class, Collections.singleton(InterfaceC21154117jc.class), this, 24), new ServiceDescriptor(C21165217lP.class, SetsKt__SetsKt.emptySet(), this, 25), new ServiceDescriptor(C21183817oP.class, Collections.singleton(InterfaceC21184017oR.class), this, 26), new ServiceDescriptor(C21169617m7.class, SetsKt__SetsKt.emptySet(), this, 27), new ServiceDescriptor(C21145917iI.class, Collections.singleton(InterfaceC21145517iE.class), this, 28), new ServiceDescriptor(C21172617mb.class, SetsKt__SetsKt.emptySet(), this, 29), new ServiceDescriptor(C1418170mto.class, SetsKt__SetsKt.emptySet(), this, 30), new ServiceDescriptor(PayService.class, SetsKt__SetsKt.emptySet(), this, 31), new ServiceDescriptor(C21199317qu.class, Collections.singleton(InterfaceC18542077x.class), this, 32), new ServiceDescriptor(C21160917ki.class, Collections.singleton(InterfaceC21163617l9.class), this, 33), new ServiceDescriptor(C647210PKa.class, Collections.singleton(InterfaceC647230PKc.class), this, 34), new ServiceDescriptor(C21153917ja.class, Collections.singleton(C17MZ.class), this, 35), new ServiceDescriptor(C19854412fT.class, Collections.singleton(InterfaceC1417570msq.class), this, 36), new ServiceDescriptor(C21179617nj.class, Collections.singleton(InterfaceC21182717oE.class), this, 37), new ServiceDescriptor(C2387521IRn.class, Collections.singleton(InterfaceC21184817oZ.class), this, 38), new ServiceDescriptor(C21161717kq.class, Collections.singleton(InterfaceC21163717lA.class), this, 39), new ServiceDescriptor(C21152017jH.class, Collections.singleton(InterfaceC21149417ir.class), this, 40), new ServiceDescriptor(C21165817lV.class, SetsKt__SetsKt.emptySet(), this, 41), new ServiceDescriptor(C21152117jI.class, Collections.singleton(InterfaceC21152217jJ.class), this, 42), new ServiceDescriptor(C21157717kC.class, SetsKt__SetsKt.emptySet(), this, 43), new ServiceDescriptor(C21179117ne.class, SetsKt__SetsKt.emptySet(), this, 44), new ServiceDescriptor(C21157717kC.class, SetsKt__SetsKt.emptySet(), this, 45), new ServiceDescriptor(C21154517jg.class, Collections.singleton(InterfaceC21154817jj.class), this, 46), new ServiceDescriptor(C21154617jh.class, SetsKt__SetsKt.emptySet(), this, 47), new ServiceDescriptor(C1427550n8w.class, SetsKt__SetsKt.emptySet(), this, 48), new ServiceDescriptor(C21161217kl.class, SetsKt__SetsKt.emptySet(), this, 49), new ServiceDescriptor(C21166417lb.class, Collections.singleton(InterfaceC21188417p9.class), this, 50), new ServiceDescriptor(C21166817lf.class, Collections.singleton(InterfaceC21150917j6.class), this, 51), new ServiceDescriptor(C17O5.class, SetsKt__SetsKt.emptySet(), this, 52), new ServiceDescriptor(C21062717Nu.class, Collections.singleton(IExchangeStatusService.class), this, 53), new ServiceDescriptor(C21156017jv.class, Collections.singleton(InterfaceC21155917ju.class), this, 54), new ServiceDescriptor(C21200617r7.class, SetsKt__SetsKt.emptySet(), this, 55), new ServiceDescriptor(C1418350mu6.class, SetsKt__SetsKt.emptySet(), this, 56), new ServiceDescriptor(C1649790svO.class, SetsKt__SetsKt.emptySet(), this, 57), new ServiceDescriptor(C21144517i4.class, SetsKt__SetsKt.emptySet(), this, 58)};

    @Override // com.bytedance.android.scope.internal.ModuleManifest
    public final Collection<Class<? extends InterfaceC1530005s7>> getScopes() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{IncentiveScope.class, RechargeScope.class, DynamicRechargePanelScope.class, RechargePanelScope.class, RevenueGlobalScope.class, RevenueInstanceScope.class});
    }

    @Override // com.bytedance.android.scope.internal.ModuleManifest
    public final Collection<ServiceDescriptor> getServicesInScope(Class<? extends InterfaceC1530005s7> scopeCls) {
        Intrinsics.checkNotNullParameter(scopeCls, "scopeCls");
        if (Intrinsics.areEqual(scopeCls, IncentiveScope.class)) {
            ServiceDescriptor[] serviceDescriptorArr = this.LIZ;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr[0], serviceDescriptorArr[1], serviceDescriptorArr[2], serviceDescriptorArr[3]});
        }
        if (Intrinsics.areEqual(scopeCls, RechargeScope.class)) {
            ServiceDescriptor[] serviceDescriptorArr2 = this.LIZ;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr2[4], serviceDescriptorArr2[5], serviceDescriptorArr2[6], serviceDescriptorArr2[7], serviceDescriptorArr2[8], serviceDescriptorArr2[9], serviceDescriptorArr2[10], serviceDescriptorArr2[11], serviceDescriptorArr2[12], serviceDescriptorArr2[13], serviceDescriptorArr2[14], serviceDescriptorArr2[15], serviceDescriptorArr2[16], serviceDescriptorArr2[17], serviceDescriptorArr2[18], serviceDescriptorArr2[19], serviceDescriptorArr2[20], serviceDescriptorArr2[21], serviceDescriptorArr2[22], serviceDescriptorArr2[23], serviceDescriptorArr2[24], serviceDescriptorArr2[25], serviceDescriptorArr2[26], serviceDescriptorArr2[27], serviceDescriptorArr2[28], serviceDescriptorArr2[29], serviceDescriptorArr2[30], serviceDescriptorArr2[31], serviceDescriptorArr2[32], serviceDescriptorArr2[33], serviceDescriptorArr2[34], serviceDescriptorArr2[35], serviceDescriptorArr2[36], serviceDescriptorArr2[37], serviceDescriptorArr2[38], serviceDescriptorArr2[39]});
        }
        if (Intrinsics.areEqual(scopeCls, DynamicRechargePanelScope.class)) {
            ServiceDescriptor[] serviceDescriptorArr3 = this.LIZ;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr3[40], serviceDescriptorArr3[41], serviceDescriptorArr3[42], serviceDescriptorArr3[43]});
        }
        if (Intrinsics.areEqual(scopeCls, RechargePanelScope.class)) {
            ServiceDescriptor[] serviceDescriptorArr4 = this.LIZ;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr4[44], serviceDescriptorArr4[45]});
        }
        if (Intrinsics.areEqual(scopeCls, RevenueGlobalScope.class)) {
            ServiceDescriptor[] serviceDescriptorArr5 = this.LIZ;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr5[46], serviceDescriptorArr5[47], serviceDescriptorArr5[48]});
        }
        if (Intrinsics.areEqual(scopeCls, RevenueInstanceScope.class)) {
            ServiceDescriptor[] serviceDescriptorArr6 = this.LIZ;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr6[49], serviceDescriptorArr6[50], serviceDescriptorArr6[51], serviceDescriptorArr6[52], serviceDescriptorArr6[53], serviceDescriptorArr6[54], serviceDescriptorArr6[55], serviceDescriptorArr6[56], serviceDescriptorArr6[57], serviceDescriptorArr6[58]});
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Undefined Scope ");
        sb.append(scopeCls);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.scope.internal.ServiceFactory
    public final C07VH instantiateService(ServiceDescriptor serviceDesc, C17W9 context) {
        Intrinsics.checkNotNullParameter(serviceDesc, "serviceDesc");
        Intrinsics.checkNotNullParameter(context, "context");
        int serviceFactoryIndex = serviceDesc.getServiceFactoryIndex();
        switch (serviceFactoryIndex) {
            case 0:
                return new C21180117no();
            case 1:
                return new C21160817kh();
            case 2:
                return new C21177817nR((InterfaceC21181217nz) C17W8.LIZJ(context, InterfaceC21181217nz.class, "balanceRepository"));
            case 3:
                return new C21177917nS((InterfaceC21181217nz) C17W8.LIZJ(context, InterfaceC21181217nz.class, "balanceRepository"));
            case 4:
                return new C21162817l1();
            case 5:
                return new C21161117kk((RechargeScope) C17W8.LIZJ(context, RechargeScope.class, "rechargeScope"));
            case 6:
                return new C17Q2();
            case 7:
                return new C21170217mD((InterfaceC21145717iG) C17W8.LIZJ(context, InterfaceC21145717iG.class, "walletBalanceService"));
            case 8:
                return new C17OG();
            case 9:
                return new C21144617i5();
            case 10:
                return new C21169417m5((InterfaceC21144717i6) C17W8.LIZJ(context, InterfaceC21144717i6.class, "dealRepository"), (InterfaceC647230PKc) C17W8.LIZJ(context, InterfaceC647230PKc.class, "tokenManager"));
            case 11:
                return new C21160017kZ((InterfaceC647230PKc) C17W8.LIZJ(context, InterfaceC647230PKc.class, "tokenManager"));
            case 12:
                final C21199317qu c21199317qu = (C21199317qu) C17W8.LIZJ(context, C21199317qu.class, "rechargeConfigService");
                return new C07VH(c21199317qu) { // from class: X.17kj
                    public final C21199317qu a;

                    @Override // X.C07VH
                    public final void onStop() {
                    }

                    @Override // X.C07VH
                    public final void onStart() {
                        C21199317qu c21199317qu2 = this.a;
                        AbstractC1148800ftL<C1148820ftN> abstractC1148800ftL = new AbstractC1148800ftL<C1148820ftN>() { // from class: X.0ftM
                            @Override // X.AbstractC1148800ftL
                            public final void LIZLLL(Map map, C1148820ftN data) {
                                Intrinsics.checkNotNullParameter(map, "map");
                                Intrinsics.checkNotNullParameter(data, "data");
                                filter(map);
                                if (!TextUtils.isEmpty(data.LIZ)) {
                                    String value = data.LIZ;
                                    Intrinsics.checkNotNullParameter(value, "value");
                                    this.LIZ.put("exchange_reason", value);
                                }
                                if (!TextUtils.isEmpty(data.LIZIZ)) {
                                    String value2 = data.LIZIZ;
                                    Intrinsics.checkNotNullParameter(value2, "value");
                                    this.LIZ.put("event_module", value2);
                                }
                                if (!TextUtils.isEmpty(data.LIZJ)) {
                                    String value3 = data.LIZJ;
                                    Intrinsics.checkNotNullParameter(value3, "value");
                                    this.LIZ.put("popup_type", value3);
                                }
                            }
                        };
                        c21199317qu2.getClass();
                        C1148780ftJ.LIZ.put(C1148810ftM.class, abstractC1148800ftL);
                    }

                    {
                        Intrinsics.checkNotNullParameter(c21199317qu, "rechargeConfigService");
                        this.a = c21199317qu;
                    }
                };
            case 13:
                return new C17OD();
            case 14:
                return new C21167517lm((PayService) C17W8.LIZJ(context, PayService.class, "payService"), (C21167017lh) C17W8.LIZJ(context, C21167017lh.class, "exchangeService"));
            case 15:
                return new C07VH() { // from class: X.0mtq
                    public final CompositeDisposable a = new CompositeDisposable();

                    @Override // X.C07VH
                    public final void onStop() {
                        this.a.clear();
                    }

                    @Override // X.C07VH
                    public final void onStart() {
                        RxUtilKt.LIZIZ(((C17AI) C1486800ogV.LIZ(C17AI.class)).qk(new InterfaceC1417900mtN() { // from class: X.0mt9
                            @Override // X.InterfaceC1417910mtO
                            public final Map<String, InterfaceC1418390muA<Object, ?>> LIZ(IJSBridgeManager iJSBridgeManager) {
                                return C1417660msz.LIZ(iJSBridgeManager);
                            }

                            @Override // X.InterfaceC1417910mtO
                            public final Map<String, BaseStatelessMethod<Object, ?>> LIZIZ(IJSBridgeManager iJSBridgeManager) {
                                return C1417660msz.LIZIZ(iJSBridgeManager);
                            }

                            @Override // X.InterfaceC1417900mtN
                            public final Map<String, BaseStatelessMethod<?, ?>> LIZJ(IJSBridgeManager manager) {
                                Intrinsics.checkNotNullParameter(manager, "manager");
                                return MapsKt__MapsKt.emptyMap();
                            }

                            @Override // X.InterfaceC1417900mtN
                            public final Map<String, BaseStatefulMethod.Provider> LIZLLL(IJSBridgeManager manager) {
                                Intrinsics.checkNotNullParameter(manager, "manager");
                                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("live.incomeExchange", new BaseStatefulMethod.Provider() { // from class: X.0mtA
                                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                                    public final BaseStatefulMethod provideMethod() {
                                        return new AbstractC1412550mkk<C21171517mQ, C21182917oG>() { // from class: X.17le
                                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                                            public final void invoke(Object obj, CallContext context2) {
                                                int iIntValue;
                                                int iIntValue2;
                                                int iIntValue3;
                                                IExchangeService.ExchangeApiType exchangeApiType;
                                                final C21171517mQ params = (C21171517mQ) obj;
                                                Intrinsics.checkNotNullParameter(params, "params");
                                                Intrinsics.checkNotNullParameter(context2, "context");
                                                Integer numLIZLLL = params.LIZLLL();
                                                int iIntValue4 = 0;
                                                if (numLIZLLL != null) {
                                                    iIntValue = numLIZLLL.intValue();
                                                } else {
                                                    iIntValue = 0;
                                                }
                                                Integer numLJ = params.LJ();
                                                if (numLJ != null) {
                                                    iIntValue2 = numLJ.intValue();
                                                } else {
                                                    iIntValue2 = 0;
                                                }
                                                Integer numLJFF = params.LJFF();
                                                if (numLJFF != null) {
                                                    iIntValue3 = numLJFF.intValue();
                                                } else {
                                                    iIntValue3 = 0;
                                                }
                                                Integer numLIZ = params.LIZ();
                                                if (numLIZ != null) {
                                                    iIntValue4 = numLIZ.intValue();
                                                }
                                                if (iIntValue <= 0) {
                                                    C21182917oG c21182917oG = new C21182917oG();
                                                    c21182917oG.LIZ(-1);
                                                    c21182917oG.LIZIZ("input diamond invalid");
                                                    finishWithResult(c21182917oG);
                                                    return;
                                                }
                                                C21078917Ua c21078917Ua = new C21078917Ua("IncomeExchangeMethod", null);
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append("exchange jsb buyDiamond begin. params=");
                                                sb.append(params);
                                                c21078917Ua.LIZIZ(StringBuilderCache.release(sb));
                                                C21176517nE c21176517nE = new C21176517nE(iIntValue, iIntValue4, iIntValue3);
                                                HashMap map = new HashMap();
                                                JsonObject jsonObjectLJI = params.LJI();
                                                if (jsonObjectLJI != null) {
                                                    for (String str : jsonObjectLJI.keySet()) {
                                                        map.put(str, String.valueOf(jsonObjectLJI.get(str)));
                                                    }
                                                }
                                                C21166217lZ c21166217lZ = new C21166217lZ(map);
                                                String strLJII = params.LJII();
                                                String str2 = "";
                                                if (strLJII == null) {
                                                    strLJII = "";
                                                }
                                                c21166217lZ.LJIIIIZZ(strLJII);
                                                String strLIZJ = params.LIZJ();
                                                if (strLIZJ == null) {
                                                    strLIZJ = "";
                                                }
                                                c21166217lZ.LJI(strLIZJ);
                                                String strLIZIZ = params.LIZIZ();
                                                if (strLIZIZ != null) {
                                                    str2 = strLIZIZ;
                                                }
                                                c21166217lZ.LJ(str2);
                                                final C21167817lp c21167817lp = new C21167817lp(c21166217lZ, (String) null, false, 0, false, false, 0, 0, (JSONObject) null, (NoPasswordPayType) null, (Map) null, 4094);
                                                if (iIntValue2 != 0) {
                                                    if (iIntValue2 != 1) {
                                                        if (iIntValue2 != 2) {
                                                            exchangeApiType = IExchangeService.ExchangeApiType.CASH;
                                                        } else {
                                                            exchangeApiType = IExchangeService.ExchangeApiType.HUOSHAN_FLAME;
                                                        }
                                                    } else {
                                                        exchangeApiType = IExchangeService.ExchangeApiType.GOLD_BALANCE;
                                                    }
                                                } else {
                                                    exchangeApiType = IExchangeService.ExchangeApiType.CASH;
                                                }
                                                final C21170917mK c21170917mK = new C21170917mK(c21176517nE, exchangeApiType, null, false, 110);
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                sb2.append("exchange from jsb, param=");
                                                sb2.append(params);
                                                C20878916gK.LJ("ttlive_exchange", StringBuilderCache.release(sb2));
                                                InterfaceC21154717ji interfaceC21154717jiLIZIZ = C21163017l3.LIZIZ();
                                                Intrinsics.checkNotNullParameter(interfaceC21154717jiLIZIZ, "<this>");
                                                IExchangeService iExchangeService = (IExchangeService) interfaceC21154717jiLIZIZ.LIZLLL(Reflection.getOrCreateKotlinClass(IExchangeService.class));
                                                if (iExchangeService == null) {
                                                    return;
                                                }
                                                final int i = iIntValue;
                                                iExchangeService.LJJIL(c21170917mK, c21167817lp, new InterfaceC21186017ol() { // from class: X.17lc
                                                    @Override // X.InterfaceC21186017ol
                                                    public final void onFailure(Throwable throwable) {
                                                        InterfaceC21148917im interfaceC21148917imRechargeCenter;
                                                        InterfaceC21148917im interfaceC21148917imRechargeCenter2;
                                                        Intrinsics.checkNotNullParameter(throwable, "throwable");
                                                        C21182917oG c21182917oG2 = new C21182917oG();
                                                        if (throwable instanceof ApiServerException) {
                                                            ApiServerException apiServerException = (ApiServerException) throwable;
                                                            c21182917oG2.LIZIZ(apiServerException.getErrorMsg());
                                                            c21182917oG2.LIZ(Integer.valueOf(apiServerException.getErrorCode()));
                                                        }
                                                        IRechargeService iRechargeService = (IRechargeService) ServiceManager.getService(IRechargeService.class);
                                                        if (iRechargeService != null && (interfaceC21148917imRechargeCenter2 = iRechargeService.rechargeCenter()) != null) {
                                                            interfaceC21148917imRechargeCenter2.sync("exchange_jsb");
                                                        }
                                                        IRechargeService iRechargeService2 = (IRechargeService) ServiceManager.getService(IRechargeService.class);
                                                        if (iRechargeService2 != null && (interfaceC21148917imRechargeCenter = iRechargeService2.rechargeCenter()) != null) {
                                                            interfaceC21148917imRechargeCenter.syncExchangeInfo();
                                                        }
                                                        C21166617ld.LIZ(throwable);
                                                        finishWithResult(c21182917oG2);
                                                    }

                                                    @Override // X.InterfaceC21186017ol
                                                    public final void LIZ(C21170517mG result) {
                                                        String str3;
                                                        InterfaceC21148917im interfaceC21148917imRechargeCenter;
                                                        InterfaceC21148917im interfaceC21148917imRechargeCenter2;
                                                        Intrinsics.checkNotNullParameter(result, "result");
                                                        IRechargeService iRechargeService = (IRechargeService) ServiceManager.getService(IRechargeService.class);
                                                        if (iRechargeService != null && (interfaceC21148917imRechargeCenter2 = iRechargeService.rechargeCenter()) != null) {
                                                            interfaceC21148917imRechargeCenter2.sync("exchange");
                                                        }
                                                        IRechargeService iRechargeService2 = (IRechargeService) ServiceManager.getService(IRechargeService.class);
                                                        if (iRechargeService2 != null && (interfaceC21148917imRechargeCenter = iRechargeService2.rechargeCenter()) != null) {
                                                            interfaceC21148917imRechargeCenter.syncExchangeInfo();
                                                        }
                                                        C21166617ld.LJI(Long.valueOf(i), params.LJII());
                                                        C21166717le c21166717le = this;
                                                        C21170917mK c21170917mK2 = c21170917mK;
                                                        C21167817lp c21167817lp2 = c21167817lp;
                                                        c21166717le.getClass();
                                                        C21166217lZ c21166217lZ2 = c21167817lp2.LIZ;
                                                        ExchangeTraceKey exchangeTraceKey = ExchangeTraceKey.KEY_IS_COMBINE_EXCHANGE;
                                                        if (C21167617ln.LIZLLL()) {
                                                            str3 = ProfileManager.VERSION;
                                                        } else {
                                                            str3 = "0";
                                                        }
                                                        C17Q6.LIZIZ(exchangeTraceKey, str3);
                                                        C17Q6.LIZIZ(ExchangeTraceKey.KEY_GIFT_SHOW_FROM, "live.incomeExchange JSB");
                                                        C17Q6.LIZIZ(ExchangeTraceKey.KEY_BUSINESS_SCENE, String.valueOf(ExchangeTraceBusinessScene.EXCHANGE_BUSINESS_SCENE_EXCHANGE_JSB_COMMON.getValue()));
                                                        C17Q6.LIZIZ(ExchangeTraceKey.KEY_REQUEST_PAGE, c21166217lZ2.LIZLLL());
                                                        C17Q6.LIZIZ(ExchangeTraceKey.KEY_CHARGE_REASON, c21166217lZ2.LIZ());
                                                        C17Q6.LIZIZ(ExchangeTraceKey.KEY_CHARGE_SCENE, (String) c21166217lZ2.c.LIZ(c21166217lZ2, C21166217lZ.i[1]));
                                                        C17Q6.LIZIZ(ExchangeTraceKey.KEY_DIAMOND_COUNT, String.valueOf(c21170917mK2.LIZ.LJ()));
                                                        C17Q6.LIZIZ(ExchangeTraceKey.KEY_CASH_COUNT, String.valueOf(C21175917n8.LIZ(c21170917mK2.LIZ)));
                                                        C17Q6.LIZIZ(ExchangeTraceKey.KEY_GOLD_COUNT, String.valueOf(C21175917n8.LIZIZ(c21170917mK2.LIZ)));
                                                        C17Q6.LIZ();
                                                        C21166717le c21166717le2 = this;
                                                        C21182917oG c21182917oG2 = new C21182917oG();
                                                        c21182917oG2.LIZ(0);
                                                        c21182917oG2.LIZJ(result.LIZ);
                                                        c21166717le2.finishWithResult(c21182917oG2);
                                                    }
                                                });
                                            }
                                        };
                                    }
                                }));
                            }
                        }), this.a);
                    }
                };
            case 16:
                return new C21169817m9((C21167017lh) C17W8.LIZJ(context, C21167017lh.class, "exchangeService"));
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return new C21167017lh();
            case 18:
                return new C21149017in();
            case 19:
                final InterfaceC21182517oC interfaceC21182517oC = (InterfaceC21182517oC) C17W8.LIZJ(context, InterfaceC21182517oC.class, "orderService");
                final C21172617mb c21172617mb = (C21172617mb) C17W8.LIZJ(context, C21172617mb.class, "defaultPayProcessor");
                final C21169617m7 c21169617m7 = (C21169617m7) C17W8.LIZJ(context, C21169617m7.class, "interceptProcessor");
                final C21165217lP c21165217lP = (C21165217lP) C17W8.LIZJ(context, C21165217lP.class, "bizExtraProcessor");
                final InterfaceC21163417l7 interfaceC21163417l7 = (InterfaceC21163417l7) C17W8.LIZIZ(context, InterfaceC21163417l7.class);
                final InterfaceC21163517l8 interfaceC21163517l8 = (InterfaceC21163517l8) C17W8.LIZIZ(context, InterfaceC21163517l8.class);
                return new C07VH(interfaceC21182517oC, c21172617mb, c21169617m7, c21165217lP, interfaceC21163417l7, interfaceC21163517l8) { // from class: X.17kg
                    public final InterfaceC21182517oC a;
                    public final C21172617mb b;
                    public final C21169617m7 c;
                    public final C21165217lP d;
                    public final InterfaceC21163417l7 e;
                    public final InterfaceC21163517l8 f;

                    @Override // X.C07VH
                    public final void onStop() {
                    }

                    @Override // X.C07VH
                    public final void onStart() {
                        C21162717l0 c21162717l0 = new C21162717l0(this.a);
                        C21161817kr c21161817kr = new C21161817kr(c21162717l0.LIZ, BusinessType.Generic);
                        C21169617m7 c21169617m72 = this.c;
                        if (c21169617m72 != null) {
                            c21161817kr.LIZ.LJII(c21169617m72, c21161817kr.LIZIZ);
                        }
                        C21165217lP c21165217lP2 = this.d;
                        if (c21165217lP2 != null) {
                            c21161817kr.LIZ.LJII(c21165217lP2, c21161817kr.LIZIZ);
                        }
                        InterfaceC21163417l7 interfaceC21163417l72 = this.e;
                        if (interfaceC21163417l72 != null) {
                            c21161817kr.LIZ.LJII(interfaceC21163417l72, c21161817kr.LIZIZ);
                        }
                        C21172617mb c21172617mb2 = this.b;
                        if (c21172617mb2 != null) {
                            c21161817kr.LIZ.LJII(c21172617mb2, c21161817kr.LIZIZ);
                        }
                        C21161817kr c21161817kr2 = new C21161817kr(c21162717l0.LIZ, BusinessType.ExchangeOnly);
                        InterfaceC21163517l8 interfaceC21163517l82 = this.f;
                        if (interfaceC21163517l82 != null) {
                            c21161817kr2.LIZ.LJII(interfaceC21163517l82, c21161817kr2.LIZIZ);
                        }
                    }

                    {
                        Intrinsics.checkNotNullParameter(interfaceC21182517oC, "orderService");
                        Intrinsics.checkNotNullParameter(c21172617mb, "defaultPayProcessor");
                        Intrinsics.checkNotNullParameter(c21169617m7, "interceptProcessor");
                        Intrinsics.checkNotNullParameter(c21165217lP, "bizExtraProcessor");
                        this.a = interfaceC21182517oC;
                        this.b = c21172617mb;
                        this.c = c21169617m7;
                        this.d = c21165217lP;
                        this.e = interfaceC21163417l7;
                        this.f = interfaceC21163517l8;
                    }
                };
            case 20:
                return new C21174617mv();
            case 21:
                return new C21169317m4((InterfaceC21144717i6) C17W8.LIZJ(context, InterfaceC21144717i6.class, "dealRepository"), (InterfaceC21182517oC) C17W8.LIZJ(context, InterfaceC21182517oC.class, "orderService"), (InterfaceC647230PKc) C17W8.LIZJ(context, InterfaceC647230PKc.class, "tokenManager"), (InterfaceC21163617l9) C17W8.LIZJ(context, InterfaceC21163617l9.class, "envService"));
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return new C21159117kQ((InterfaceC21154317je) C17W8.LIZJ(context, InterfaceC21154317je.class, "panelContextManager"));
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return new C21174717mw();
            case 24:
                return new C21153517jW((RechargeScope) C17W8.LIZJ(context, RechargeScope.class, "scope"), (InterfaceC21145717iG) C17W8.LIZJ(context, InterfaceC21145717iG.class, "walletBalanceService"), (InterfaceC21149817iv) C17W8.LIZJ(context, InterfaceC21149817iv.class, "noPasswordService"), (InterfaceC21154317je) C17W8.LIZJ(context, InterfaceC21154317je.class, "panelContextManager"));
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return new C21165217lP();
            case 26:
                return new C21183817oP((InterfaceC1417570msq) C17W8.LIZJ(context, InterfaceC1417570msq.class, "cjPayService"));
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return new C21169617m7();
            case 28:
                return new C21145917iI();
            case 29:
                return new C21172617mb((PayService) C17W8.LIZJ(context, PayService.class, "payService"));
            case 30:
                return new C07VH() { // from class: X.0mto
                    public final CompositeDisposable a = new CompositeDisposable();

                    @Override // X.C07VH
                    public final void onStop() {
                        this.a.clear();
                    }

                    @Override // X.C07VH
                    public final void onStart() {
                        RxUtilKt.LIZIZ(((C17AI) C1486800ogV.LIZ(C17AI.class)).qk(new InterfaceC1417900mtN() { // from class: X.0mtE
                            @Override // X.InterfaceC1417910mtO
                            public final Map<String, InterfaceC1418390muA<Object, ?>> LIZ(IJSBridgeManager iJSBridgeManager) {
                                return C1417660msz.LIZ(iJSBridgeManager);
                            }

                            @Override // X.InterfaceC1417910mtO
                            public final Map<String, BaseStatelessMethod<Object, ?>> LIZIZ(IJSBridgeManager iJSBridgeManager) {
                                return C1417660msz.LIZIZ(iJSBridgeManager);
                            }

                            @Override // X.InterfaceC1417900mtN
                            public final Map<String, BaseStatelessMethod<?, ?>> LIZJ(IJSBridgeManager manager) {
                                Intrinsics.checkNotNullParameter(manager, "manager");
                                return MapsKt__MapsKt.emptyMap();
                            }

                            @Override // X.InterfaceC1417900mtN
                            public final Map<String, BaseStatefulMethod.Provider> LIZLLL(IJSBridgeManager manager) {
                                Intrinsics.checkNotNullParameter(manager, "manager");
                                return MapsKt__MapsKt.mapOf(TuplesKt.to("openRechargeDialog", new BaseStatefulMethod.Provider() { // from class: X.0mtF
                                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                                    public final BaseStatefulMethod provideMethod() {
                                        return new C21195517qI();
                                    }
                                }), TuplesKt.to("revenue.rechargeCheck", new BaseStatefulMethod.Provider() { // from class: X.0mtG
                                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                                    public final BaseStatefulMethod provideMethod() {
                                        return new C21195617qJ();
                                    }
                                }));
                            }
                        }), this.a);
                        RxUtilKt.LIZIZ(((C17AI) C1486800ogV.LIZ(C17AI.class)).qk(new InterfaceC1417900mtN() { // from class: X.0msv
                            @Override // X.InterfaceC1417910mtO
                            public final Map<String, InterfaceC1418390muA<Object, ?>> LIZ(IJSBridgeManager iJSBridgeManager) {
                                return C1417660msz.LIZ(iJSBridgeManager);
                            }

                            @Override // X.InterfaceC1417910mtO
                            public final Map<String, BaseStatelessMethod<Object, ?>> LIZIZ(IJSBridgeManager iJSBridgeManager) {
                                return C1417660msz.LIZIZ(iJSBridgeManager);
                            }

                            @Override // X.InterfaceC1417900mtN
                            public final Map<String, BaseStatelessMethod<?, ?>> LIZJ(IJSBridgeManager manager) {
                                Intrinsics.checkNotNullParameter(manager, "manager");
                                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("CJPrefetch", new BaseStatelessMethod<JSONObject, Object>() { // from class: X.0mry
                                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
                                    public final Object invoke(JSONObject jSONObject, CallContext context2) {
                                        JSONObject params = jSONObject;
                                        Intrinsics.checkNotNullParameter(params, "params");
                                        Intrinsics.checkNotNullParameter(context2, "context");
                                        String strOptString = params.optString("merchant_id");
                                        String strOptString2 = params.optString("uid");
                                        C21160317kc.LIZIZ(C21163017l3.LIZIZ()).LJIIJ(context2.getContext(), params.optString(Constants.APP_ID), strOptString, strOptString2, params.optString("exts"));
                                        return null;
                                    }
                                }));
                            }

                            @Override // X.InterfaceC1417900mtN
                            public final Map<String, BaseStatefulMethod.Provider> LIZLLL(IJSBridgeManager manager) {
                                Intrinsics.checkNotNullParameter(manager, "manager");
                                return MapsKt__MapsKt.mapOf(TuplesKt.to("withdrawVerify", new BaseStatefulMethod.Provider() { // from class: X.0mnD
                                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                                    public final BaseStatefulMethod provideMethod() {
                                        return new BaseStatefulMethod<C1414060mnB, JSONObject>() { // from class: X.0mnC
                                            public Activity a;
                                            public Disposable b;

                                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                                            public final void onTerminate() {
                                                Disposable disposable = this.b;
                                                if (disposable != null && !disposable.isDisposed()) {
                                                    this.b.dispose();
                                                }
                                            }

                                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                                            public final void invoke(C1414060mnB c1414060mnB, CallContext callContext) {
                                                C1414060mnB c1414060mnB2 = c1414060mnB;
                                                Activity activityLIZ = C1295704vQ.LIZ(callContext.getContext());
                                                this.a = activityLIZ;
                                                if (activityLIZ == null) {
                                                    C20878916gK.LJ("VerifyZhimaCreditMethod", "activity is null");
                                                    finishWithFailure();
                                                    return;
                                                }
                                                Disposable disposable = this.b;
                                                if (disposable != null && !disposable.isDisposed()) {
                                                    this.b.dispose();
                                                }
                                                List<String> list = c1414060mnB2.LIZ;
                                                final JSONObject jSONObject = new JSONObject();
                                                this.b = C1417440msd.LIZ(this.a, c1414060mnB2.LIZIZ, list).subscribe(new Consumer<Map<String, Boolean>>() { // from class: X.01kJ
                                                    @Override // io.reactivex.functions.Consumer
                                                    public final void accept(Map<String, Boolean> map) throws JSONException {
                                                        Map<String, Boolean> map2 = map;
                                                        if (map2 == null) {
                                                            finishWithFailure();
                                                            return;
                                                        }
                                                        for (Map.Entry<String, Boolean> entry : map2.entrySet()) {
                                                            jSONObject.put(entry.getKey(), entry.getValue());
                                                        }
                                                        JSONObject jSONObject2 = new JSONObject();
                                                        jSONObject2.put("result", jSONObject);
                                                        finishWithResult(jSONObject2);
                                                    }
                                                }, new AConsumerS117S0100000_30(this, 443));
                                            }
                                        };
                                    }
                                }), TuplesKt.to("authAlipay", new BaseStatefulMethod.Provider() { // from class: X.0mlE
                                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                                    public final BaseStatefulMethod provideMethod() {
                                        return new BaseStatefulMethod<JSONObject, JSONObject>() { // from class: X.0mlD
                                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                                            public final void onTerminate() {
                                            }

                                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                                            public final void invoke(JSONObject jSONObject, CallContext callContext) {
                                                JSONObject jSONObject2 = jSONObject;
                                                String strOptString = jSONObject2.optString("infoStr");
                                                Boolean boolValueOf = Boolean.valueOf(jSONObject2.optBoolean("isShowLoading"));
                                                Activity activityLIZ = C1295704vQ.LIZ(callContext.getContext());
                                                if (activityLIZ == null) {
                                                    finishWithFailure();
                                                } else {
                                                    C21160317kc.LIZIZ(C21163017l3.LIZIZ()).authAlipay(activityLIZ, strOptString, boolValueOf.booleanValue(), new TTCJPayAlipayAuthCallback() { // from class: X.01kM
                                                        @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayAlipayAuthCallback
                                                        public final void onAuthResult(Map map) throws JSONException {
                                                            C1412840mlD c1412840mlD = this.LIZ;
                                                            c1412840mlD.getClass();
                                                            JSONObject jSONObject3 = new JSONObject();
                                                            try {
                                                                for (Map.Entry entry : map.entrySet()) {
                                                                    jSONObject3.put((String) entry.getKey(), entry.getValue());
                                                                }
                                                                c1412840mlD.finishWithResult(jSONObject3);
                                                            } catch (JSONException e) {
                                                                CatcherTrace.reportThrowable(e, "c.b.a.l.wal.pla.j.met1.AuthAlipayMethod", "lam112", "org/json/JSONException", ProfileManager.VERSION);
                                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                                                c1412840mlD.finishWithFailure();
                                                            }
                                                        }
                                                    });
                                                }
                                            }
                                        };
                                    }
                                }), TuplesKt.to("CJModalView", new BaseStatefulMethod.Provider() { // from class: X.0msu
                                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                                    public final BaseStatefulMethod provideMethod() {
                                        return new CJModalViewMethod();
                                    }
                                }), TuplesKt.to("authCertifiFromFinance", new BaseStatefulMethod.Provider() { // from class: X.0mo7
                                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                                    public final BaseStatefulMethod provideMethod() {
                                        return new AuthCertifiFromFinanceMethod();
                                    }
                                }), TuplesKt.to("authCertifiToFinance", new BaseStatefulMethod.Provider() { // from class: X.0mo9
                                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                                    public final BaseStatefulMethod provideMethod() {
                                        return new AuthToFinanceMethod();
                                    }
                                }), TuplesKt.to("ttpay", new BaseStatefulMethod.Provider() { // from class: X.0mt0
                                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                                    public final BaseStatefulMethod provideMethod() {
                                        return new BaseStatefulMethod<JSONObject, JSONObject>() { // from class: X.0muY
                                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                                            public final void onTerminate() {
                                            }

                                            /* JADX WARN: Multi-variable type inference failed */
                                            /* JADX WARN: Type inference failed for: r0v26, types: [X.0muG] */
                                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                                            public final void invoke(JSONObject jSONObject, CallContext context2) {
                                                JSONObject params = jSONObject;
                                                Intrinsics.checkNotNullParameter(params, "params");
                                                Intrinsics.checkNotNullParameter(context2, "context");
                                                Context context3 = context2.getContext();
                                                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                                                JSONObject jSONObjectOptJSONObject = params.optJSONObject("sdk_info");
                                                int iOptInt = params.optInt("service", -1);
                                                String str = "";
                                                String strOptString = params.optString("sub_way", "");
                                                String strOptString2 = params.optString("ext", "{}");
                                                String strOptString3 = params.optString("referer", "");
                                                C20878916gK.LJ("wallet_pay_alog_tag", "start ttpay");
                                                C936910aNa.LJI("ttpay_method_invoke", new JSONObject(), new JSONObject(), new JSONObject());
                                                InterfaceC1417570msq interfaceC1417570msqLIZIZ = C21160317kc.LIZIZ(C21163017l3.LIZIZ());
                                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                                linkedHashMap.put("channel", ((InterfaceC20992016yZ) C658270Pl8.LIZ(InterfaceC20992016yZ.class)).getChannel());
                                                linkedHashMap.put("iid", DeviceRegisterManager.getInstallId());
                                                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                                String sessionId = ((InterfaceC1418610muW) C658270Pl8.LIZ(InterfaceC1418610muW.class)).getSessionId();
                                                if (sessionId != null) {
                                                    str = sessionId;
                                                }
                                                linkedHashMap2.put("sessionid", str);
                                                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
                                                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                                                Intrinsics.checkNotNull(strOptString);
                                                Intrinsics.checkNotNull(strOptString2);
                                                Intrinsics.checkNotNull(strOptString3);
                                                interfaceC1417570msqLIZIZ.LJIILLIIL(context3, linkedHashMap, linkedHashMap2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, iOptInt, strOptString, strOptString2, strOptString3, String.valueOf(((InterfaceC20992016yZ) C658270Pl8.LIZ(InterfaceC20992016yZ.class)).tU()), new InterfaceC1418460muH() { // from class: X.0muG
                                                    @Override // X.InterfaceC1418460muH
                                                    public final void LIZ(int i, String str2) throws JSONException {
                                                        StringBuilder sb = StringBuilderCache.get();
                                                        sb.append("ttpay onCallBack code: ");
                                                        sb.append(i);
                                                        sb.append(" msg: ");
                                                        sb.append(str2);
                                                        C20878916gK.LJ("wallet_pay_alog_tag", StringBuilderCache.release(sb));
                                                        JSONObject jSONObject2 = new JSONObject();
                                                        jSONObject2.put("code", i);
                                                        jSONObject2.put("msg", str2);
                                                        C936910aNa.LJI("ttpay_method_invoke_callback_success", new JSONObject(), new JSONObject(), jSONObject2);
                                                        JSONObject jSONObject3 = new JSONObject();
                                                        jSONObject3.put("data", jSONObject2);
                                                        finishWithResult(jSONObject3);
                                                    }
                                                });
                                            }
                                        };
                                    }
                                }), TuplesKt.to("getCjBindInfo", new BaseStatefulMethod.Provider() { // from class: X.0miC
                                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                                    public final BaseStatefulMethod provideMethod() {
                                        return new BaseStatefulMethod<JSONObject, JSONObject>() { // from class: X.0miB
                                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                                            public final void onTerminate() {
                                            }

                                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                                            public final void invoke(JSONObject params, CallContext context2) throws JSONException {
                                                Intrinsics.checkNotNullParameter(params, "params");
                                                Intrinsics.checkNotNullParameter(context2, "context");
                                                InterfaceC1417570msq interfaceC1417570msqLIZIZ = C21160317kc.LIZIZ(C21163017l3.LIZIZ());
                                                String str = interfaceC1417570msqLIZIZ.LJJIJIIJI().LIZIZ;
                                                String str2 = interfaceC1417570msqLIZIZ.LJJIJIIJI().LIZ;
                                                C1410980miD c1410980miDLJJIJIIJI = interfaceC1417570msqLIZIZ.LJJIJIIJI();
                                                c1410980miDLJJIJIIJI.LIZ = "";
                                                c1410980miDLJJIJIIJI.LIZIZ = "";
                                                interfaceC1417570msqLIZIZ.LJJJZ();
                                                JSONObject jSONObject = new JSONObject();
                                                jSONObject.put("type", str);
                                                jSONObject.put("data", str2);
                                                finishWithResult(jSONObject);
                                            }
                                        };
                                    }
                                }), TuplesKt.to("walletOpenCJCounter", new BaseStatefulMethod.Provider() { // from class: X.0mt1
                                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                                    public final BaseStatefulMethod provideMethod() {
                                        return new BaseStatefulMethod<C21168117ls, Object>() { // from class: X.17lr
                                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                                            public final void onTerminate() {
                                            }

                                            /* JADX WARN: Removed duplicated region for block: B:29:0x0148  */
                                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                                            /*
                                                Code decompiled incorrectly, please refer to instructions dump.
                                                To view partially-correct add '--show-bad-code' argument
                                            */
                                            public final void invoke(X.C21168117ls r17, com.bytedance.ies.web.jsbridge2.CallContext r18) throws org.json.JSONException {
                                                /*
                                                    Method dump skipped, instructions count: 420
                                                    To view this dump add '--comments-level debug' option
                                                */
                                                throw new UnsupportedOperationException("Method not decompiled: X.C21168017lr.invoke(java.lang.Object, com.bytedance.ies.web.jsbridge2.CallContext):void");
                                            }

                                            public static DetailChargeDeal LJIIIIZZ(C21168017lr c21168017lr, String requestPage, String str, Integer num, Integer num2, ChargeDeal deal, HashMap extra, String str2, int i) {
                                                int iIntValue;
                                                String str3 = "";
                                                if ((i & 1) != 0) {
                                                    requestPage = "";
                                                }
                                                if ((i & 128) != 0) {
                                                    str2 = "";
                                                }
                                                c21168017lr.getClass();
                                                Intrinsics.checkNotNullParameter(requestPage, "requestPage");
                                                Intrinsics.checkNotNullParameter(deal, "deal");
                                                Intrinsics.checkNotNullParameter(extra, "extra");
                                                C21167917lq c21167917lq = new C21167917lq();
                                                c21167917lq.LJIILJJIL = deal.getId();
                                                c21167917lq.LJIILL = deal.getPrice();
                                                c21167917lq.LJIIJJI = 0;
                                                c21167917lq.LJIILLIIL = deal.getTotalDiamond();
                                                c21167917lq.LIZLLL = false;
                                                c21167917lq.LJI = 0;
                                                if (num != null) {
                                                    iIntValue = num.intValue();
                                                } else {
                                                    iIntValue = 1;
                                                }
                                                c21167917lq.LJIIIZ = iIntValue;
                                                if ("".equals(requestPage)) {
                                                    requestPage = "my_profile";
                                                }
                                                c21167917lq.LIZJ = requestPage;
                                                c21167917lq.LJIIZILJ = str;
                                                c21167917lq.LJIIL = extra;
                                                if (num2 != null) {
                                                    c21167917lq.LJIIIIZZ = num2.intValue();
                                                }
                                                if (deal.isCustomizedDiamond()) {
                                                    c21167917lq.LJIIJ = deal.getPrice();
                                                }
                                                if (deal instanceof CustomChargeDeal) {
                                                    c21167917lq.LJIIJ = ((CustomChargeDeal) deal).getCustomPrice();
                                                }
                                                if (IsNotNullOrEmptyKt.isNotNullOrEmpty(str2) && C1427630n94.LIZ()) {
                                                    c21167917lq.LJIL = str2;
                                                    c21167917lq.LJJ = true;
                                                    InterfaceC21184817oZ interfaceC21184817oZLJIIIZ = C1481450oXs.LIZ().LJIIIZ();
                                                    if (str2 != null) {
                                                        str3 = str2;
                                                    }
                                                    interfaceC21184817oZLJIIIZ.LJIJI(CollectionsKt__CollectionsJVMKt.listOf(str3));
                                                }
                                                DetailChargeDeal detailChargeDealLIZ = c21167917lq.LIZ();
                                                Intrinsics.checkNotNullExpressionValue(detailChargeDealLIZ, "build(...)");
                                                return detailChargeDealLIZ;
                                            }
                                        };
                                    }
                                }));
                            }
                        }), this.a);
                    }
                };
            case 31:
                return new PayService((C21160917ki) C17W8.LIZJ(context, C21160917ki.class, "env"));
            case 32:
                return new C21199317qu();
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return new C21160917ki();
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return new C647210PKa();
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return new C21153917ja((InterfaceC21154317je) C17W8.LIZJ(context, InterfaceC21154317je.class, "panelContextManager"));
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return new C19854412fT();
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return new C21179617nj((InterfaceC1417570msq) C17W8.LIZJ(context, InterfaceC1417570msq.class, "cjPayService"));
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return new C2387521IRn((InterfaceC21163717lA) C17W8.LIZJ(context, InterfaceC21163717lA.class, "queryOrderService"));
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return new C21161717kq();
            case 40:
                return new C21152017jH(((DynamicRechargePanelScope) C17W8.LIZJ(context, DynamicRechargePanelScope.class, "panelContext")).getPanelContext(), (InterfaceC21149817iv) C17W8.LIZJ(context, InterfaceC21149817iv.class, "noPasswordService"), (ILinkService) C17W8.LIZJ(context, ILinkService.class, "linkService"));
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return new C21165817lV((InterfaceC21154117jc) C17W8.LIZJ(context, InterfaceC21154117jc.class, "dynamicRechargePanelProvider"), (InterfaceC21145717iG) C17W8.LIZJ(context, InterfaceC21145717iG.class, "walletBalanceService"), (C21152117jI) C17W8.LIZJ(context, C21152117jI.class, "panelDataUseCase"), (C21152017jH) C17W8.LIZJ(context, C21152017jH.class, "noPasswordPanelService"), ((DynamicRechargePanelScope) C17W8.LIZJ(context, DynamicRechargePanelScope.class, "panelContext")).getPanelContext());
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return new C21152117jI(((DynamicRechargePanelScope) C17W8.LIZJ(context, DynamicRechargePanelScope.class, "panelContext")).getPanelContext(), (InterfaceC21144717i6) C17W8.LIZJ(context, InterfaceC21144717i6.class, "dealRepository"), (InterfaceC21145717iG) C17W8.LIZJ(context, InterfaceC21145717iG.class, "walletBalanceService"));
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                final InterfaceC1530005s7 interfaceC1530005s7 = (InterfaceC1530005s7) C17W8.LIZJ(context, InterfaceC1530005s7.class, "scope");
                return new C07VH(interfaceC1530005s7) { // from class: X.17kC
                    public final InterfaceC1530005s7 a;

                    @Override // X.C07VH
                    public final void onStop() {
                    }

                    @Override // X.C07VH
                    public final void onStart() {
                        final InterfaceC21157517kA panelContext;
                        InterfaceC1530005s7 interfaceC1530005s72 = this.a;
                        if (interfaceC1530005s72 instanceof RechargePanelScope) {
                            panelContext = ((RechargePanelScope) interfaceC1530005s72).getPanelContext();
                        } else if (interfaceC1530005s72 instanceof DynamicRechargePanelScope) {
                            panelContext = ((DynamicRechargePanelScope) interfaceC1530005s72).getPanelContext();
                        } else {
                            throw new IllegalArgumentException();
                        }
                        final LinkedHashSet linkedHashSet = new LinkedHashSet();
                        panelContext.LJFF().LIZ(new InterfaceC21158017kF() { // from class: X.17kB
                            @Override // X.InterfaceC21158017kF
                            public final void LIZ(Object obj) {
                                Set set = linkedHashSet;
                                InterfaceC21157517kA interfaceC21157517kA = panelContext;
                                Order order = (Order) obj;
                                if (order != null && !set.contains(order)) {
                                    set.add(order);
                                    C21143417ht session = interfaceC21157517kA.getSession();
                                    session.LIZJ(C21143817hx.LIZLLL);
                                    Disposable disposableSubscribe = C21180417nr.LIZ(order.getState(), true).filter(new C21185617oh()).take(1L).subscribe(new AConsumerS130S0100000_43((Function1) new AObjectS204S0200000_43(order, session, 19), 339));
                                    Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                                    C21148117ie.LIZ(disposableSubscribe, interfaceC21157517kA.Tg());
                                }
                            }
                        });
                    }

                    {
                        Intrinsics.checkNotNullParameter(interfaceC1530005s7, "scope");
                        this.a = interfaceC1530005s7;
                    }
                };
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return new C21179117ne();
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                final InterfaceC1530005s7 interfaceC1530005s72 = (InterfaceC1530005s7) C17W8.LIZJ(context, InterfaceC1530005s7.class, "scope");
                return new C07VH(interfaceC1530005s72) { // from class: X.17kC
                    public final InterfaceC1530005s7 a;

                    @Override // X.C07VH
                    public final void onStop() {
                    }

                    @Override // X.C07VH
                    public final void onStart() {
                        final InterfaceC21157517kA panelContext;
                        InterfaceC1530005s7 interfaceC1530005s722 = this.a;
                        if (interfaceC1530005s722 instanceof RechargePanelScope) {
                            panelContext = ((RechargePanelScope) interfaceC1530005s722).getPanelContext();
                        } else if (interfaceC1530005s722 instanceof DynamicRechargePanelScope) {
                            panelContext = ((DynamicRechargePanelScope) interfaceC1530005s722).getPanelContext();
                        } else {
                            throw new IllegalArgumentException();
                        }
                        final Set linkedHashSet = new LinkedHashSet();
                        panelContext.LJFF().LIZ(new InterfaceC21158017kF() { // from class: X.17kB
                            @Override // X.InterfaceC21158017kF
                            public final void LIZ(Object obj) {
                                Set set = linkedHashSet;
                                InterfaceC21157517kA interfaceC21157517kA = panelContext;
                                Order order = (Order) obj;
                                if (order != null && !set.contains(order)) {
                                    set.add(order);
                                    C21143417ht session = interfaceC21157517kA.getSession();
                                    session.LIZJ(C21143817hx.LIZLLL);
                                    Disposable disposableSubscribe = C21180417nr.LIZ(order.getState(), true).filter(new C21185617oh()).take(1L).subscribe(new AConsumerS130S0100000_43((Function1) new AObjectS204S0200000_43(order, session, 19), 339));
                                    Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                                    C21148117ie.LIZ(disposableSubscribe, interfaceC21157517kA.Tg());
                                }
                            }
                        });
                    }

                    {
                        Intrinsics.checkNotNullParameter(interfaceC1530005s72, "scope");
                        this.a = interfaceC1530005s72;
                    }
                };
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return new C21154517jg();
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return new C21154617jh((C21154517jg) C17W8.LIZJ(context, C21154517jg.class, "rechargeLoaderService"));
            case 48:
                return new C1427550n8w();
            case 49:
                return new C21161217kl((InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"));
            case 50:
                return new C21166417lb();
            case 51:
                return new C21166817lf((IExchangeStatusService) C17W8.LIZJ(context, IExchangeStatusService.class, "exchangeStatusService"));
            case 52:
                return new C17O5((InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (InterfaceC1640640sgd) C17W8.LIZJ(context, InterfaceC1640640sgd.class, "vsService"), (InterfaceC1644400smh) C17W8.LIZJ(context, InterfaceC1644400smh.class, "revToolbarRoomService"));
            case 53:
                return new C21062717Nu();
            case 54:
                return new C21156017jv((InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomService"));
            case 55:
                return new C21200617r7((C17R5) C17W8.LIZJ(context, C17R5.class, "goldBoxService"));
            case 56:
                return new C07VH() { // from class: X.0mu6
                    public Disposable a;

                    @Override // X.C07VH
                    public final void onStop() {
                        this.a.dispose();
                    }

                    {
                        EmptyDisposable emptyDisposable = EmptyDisposable.INSTANCE;
                        Intrinsics.checkNotNullExpressionValue(emptyDisposable, "disposed(...)");
                        this.a = emptyDisposable;
                    }

                    @Override // X.C07VH
                    public final void onStart() {
                        this.a = ((C17AI) C1486800ogV.LIZ(C17AI.class)).qk(new InterfaceC1417900mtN() { // from class: X.0mty
                            @Override // X.InterfaceC1417910mtO
                            public final Map<String, InterfaceC1418390muA<Object, ?>> LIZ(IJSBridgeManager iJSBridgeManager) {
                                return C1417660msz.LIZ(iJSBridgeManager);
                            }

                            @Override // X.InterfaceC1417910mtO
                            public final Map<String, BaseStatelessMethod<Object, ?>> LIZIZ(IJSBridgeManager iJSBridgeManager) {
                                return C1417660msz.LIZIZ(iJSBridgeManager);
                            }

                            @Override // X.InterfaceC1417900mtN
                            public final Map<String, BaseStatelessMethod<?, ?>> LIZJ(IJSBridgeManager manager) {
                                Intrinsics.checkNotNullParameter(manager, "manager");
                                return MapsKt__MapsKt.emptyMap();
                            }

                            @Override // X.InterfaceC1417900mtN
                            public final Map<String, BaseStatefulMethod.Provider> LIZLLL(IJSBridgeManager manager) {
                                Intrinsics.checkNotNullParameter(manager, "manager");
                                return MapsKt__MapsKt.mapOf(TuplesKt.to("showIncomeExchangeDialog", new BaseStatefulMethod.Provider() { // from class: X.0mtz
                                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                                    public final BaseStatefulMethod provideMethod() {
                                        return new BaseStatefulMethod<C21182817oF, C1418360mu7>() { // from class: X.17mz
                                            public Disposable a;

                                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                                            public final void onDestroy() {
                                                Disposable disposable;
                                                super.onDestroy();
                                                Disposable disposable2 = this.a;
                                                if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.a) != null) {
                                                    disposable.dispose();
                                                }
                                            }

                                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                                            public final void onTerminate() {
                                                Disposable disposable;
                                                Disposable disposable2 = this.a;
                                                if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.a) != null) {
                                                    disposable.dispose();
                                                }
                                            }

                                            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                                            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
                                            java.lang.NullPointerException
                                             */
                                            /* JADX WARN: Removed duplicated region for block: B:14:0x004b  */
                                            /* JADX WARN: Type inference failed for: r0v20, types: [T, com.bytedance.android.live.recharge.exchange.trace.ExchangeTraceGiftSource] */
                                            /* JADX WARN: Type inference failed for: r0v23, types: [T, com.bytedance.android.live.recharge.exchange.trace.ExchangeTraceGiftSource] */
                                            /* JADX WARN: Type inference failed for: r0v26, types: [T, com.bytedance.android.live.recharge.exchange.trace.ExchangeTraceGiftSource] */
                                            /* JADX WARN: Type inference failed for: r0v29, types: [T, com.bytedance.android.live.recharge.exchange.trace.ExchangeTraceGiftSource] */
                                            /* JADX WARN: Type inference failed for: r0v32, types: [T, com.bytedance.android.live.recharge.exchange.trace.ExchangeTraceGiftSource] */
                                            /* JADX WARN: Type inference failed for: r1v0, types: [T, com.bytedance.android.live.recharge.exchange.trace.ExchangeTraceGiftSource] */
                                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                                            /*
                                                Code decompiled incorrectly, please refer to instructions dump.
                                                To view partially-correct add '--show-bad-code' argument
                                            */
                                            public final void invoke(X.C21182817oF r14, com.bytedance.ies.web.jsbridge2.CallContext r15) {
                                                /*
                                                    r13 = this;
                                                    r6 = r14
                                                    X.17oF r6 = (X.C21182817oF) r6
                                                    java.lang.String r0 = "params"
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                                                    java.lang.String r0 = "context"
                                                    r7 = r15
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                                                    java.lang.String r0 = r6.LIZIZ()
                                                    if (r0 == 0) goto Leb
                                                    boolean r0 = kotlin.text.StringsKt.isBlank(r0)
                                                    if (r0 != 0) goto Leb
                                                    java.lang.Class<com.bytedance.android.live.api.IImageModel> r0 = com.bytedance.android.live.api.IImageModel.class
                                                    X.17yo r9 = X.C21248617yr.LIZLLL(r0)
                                                    com.bytedance.tools.kcp.modelx.runtime.FlexModel r9 = (com.bytedance.tools.kcp.modelx.runtime.FlexModel) r9
                                                    com.bytedance.android.live.api.IImageModel r9 = (com.bytedance.android.live.api.IImageModel) r9
                                                    java.util.ArrayList r1 = new java.util.ArrayList
                                                    r1.<init>()
                                                    java.lang.String r0 = r6.LIZIZ()
                                                    if (r0 == 0) goto L32
                                                    r1.add(r0)
                                                L32:
                                                    r9.setUrls(r1)
                                                L35:
                                                    kotlin.jvm.internal.Ref$ObjectRef r11 = new kotlin.jvm.internal.Ref$ObjectRef
                                                    r11.<init>()
                                                    com.bytedance.android.live.recharge.exchange.trace.ExchangeTraceGiftSource r1 = com.bytedance.android.live.recharge.exchange.trace.ExchangeTraceGiftSource.EXCHANGE_SOURCE_OTHER
                                                    r11.element = r1
                                                    java.lang.String r2 = r6.LIZJ()
                                                    if (r2 == 0) goto L4b
                                                    int r0 = r2.hashCode()
                                                    switch(r0) {
                                                        case 49: goto L9e;
                                                        case 50: goto Lad;
                                                        case 51: goto Lbc;
                                                        case 52: goto Lcb;
                                                        case 53: goto Ldb;
                                                        default: goto L4b;
                                                    }
                                                L4b:
                                                    r11.element = r1
                                                    com.bytedance.android.live.recharge.model.ExchangeType r8 = com.bytedance.android.live.recharge.model.ExchangeType.EXCHANGE_TYPE_GIFT
                                                L4f:
                                                    java.lang.Class<com.bytedance.android.live.recharge.IRechargeService> r0 = com.bytedance.android.live.recharge.IRechargeService.class
                                                    com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
                                                    com.bytedance.android.live.recharge.IRechargeService r0 = (com.bytedance.android.live.recharge.IRechargeService) r0
                                                    X.17im r1 = r0.rechargeCenter()
                                                    java.lang.String r0 = "exchange"
                                                    r1.sync(r0)
                                                    java.lang.Class<com.bytedance.android.live.recharge.IRechargeService> r0 = com.bytedance.android.live.recharge.IRechargeService.class
                                                    com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
                                                    com.bytedance.android.live.recharge.IRechargeService r0 = (com.bytedance.android.live.recharge.IRechargeService) r0
                                                    X.17im r0 = r0.rechargeCenter()
                                                    io.reactivex.Observable r1 = r0.observeWallet()
                                                    X.0sbg r0 = com.bytedance.android.live.core.utils.rxutils.RxUtil.LIZ
                                                    X.0aal r0 = new X.0aal
                                                    r0.<init>()
                                                    io.reactivex.Observable r4 = r1.compose(r0)
                                                    Y.AObjectS2S0600000_43 r5 = new Y.AObjectS2S0600000_43
                                                    r12 = 2
                                                    r10 = r13
                                                    r5.<init>(r6, r7, r8, r9, r10, r11, r12)
                                                    Y.AConsumerS130S0100000_43 r3 = new Y.AConsumerS130S0100000_43
                                                    r0 = 951(0x3b7, float:1.333E-42)
                                                    r3.<init>(r5, r0)
                                                    Y.AObjectS321S0100000_30 r2 = new Y.AObjectS321S0100000_30
                                                    r0 = 8
                                                    r2.<init>(r10, r0)
                                                    Y.AConsumerS117S0100000_30 r1 = new Y.AConsumerS117S0100000_30
                                                    r0 = 580(0x244, float:8.13E-43)
                                                    r1.<init>(r2, r0)
                                                    io.reactivex.disposables.Disposable r0 = r4.subscribe(r3, r1)
                                                    r10.a = r0
                                                    return
                                                L9e:
                                                    java.lang.String r0 = "1"
                                                    boolean r0 = r2.equals(r0)
                                                    if (r0 == 0) goto L4b
                                                    com.bytedance.android.live.recharge.exchange.trace.ExchangeTraceGiftSource r0 = com.bytedance.android.live.recharge.exchange.trace.ExchangeTraceGiftSource.EXCHANGE_SOURCE_FANS_CLUB
                                                    r11.element = r0
                                                    com.bytedance.android.live.recharge.model.ExchangeType r8 = com.bytedance.android.live.recharge.model.ExchangeType.EXCHANGE_TYPE_FANS
                                                    goto L4f
                                                Lad:
                                                    java.lang.String r0 = "2"
                                                    boolean r0 = r2.equals(r0)
                                                    if (r0 == 0) goto L4b
                                                    com.bytedance.android.live.recharge.exchange.trace.ExchangeTraceGiftSource r0 = com.bytedance.android.live.recharge.exchange.trace.ExchangeTraceGiftSource.EXCHANGE_SOURCE_RED_PACKET
                                                    r11.element = r0
                                                    com.bytedance.android.live.recharge.model.ExchangeType r8 = com.bytedance.android.live.recharge.model.ExchangeType.EXCHANGE_TYPE_RED_PACKET
                                                    goto L4f
                                                Lbc:
                                                    java.lang.String r0 = "3"
                                                    boolean r0 = r2.equals(r0)
                                                    if (r0 == 0) goto L4b
                                                    com.bytedance.android.live.recharge.exchange.trace.ExchangeTraceGiftSource r0 = com.bytedance.android.live.recharge.exchange.trace.ExchangeTraceGiftSource.EXCHANGE_SOURCE_LOTTERY
                                                    r11.element = r0
                                                    com.bytedance.android.live.recharge.model.ExchangeType r8 = com.bytedance.android.live.recharge.model.ExchangeType.EXCHANGE_TYPE_LOTTERY
                                                    goto L4f
                                                Lcb:
                                                    java.lang.String r0 = "4"
                                                    boolean r0 = r2.equals(r0)
                                                    if (r0 == 0) goto L4b
                                                    com.bytedance.android.live.recharge.exchange.trace.ExchangeTraceGiftSource r0 = com.bytedance.android.live.recharge.exchange.trace.ExchangeTraceGiftSource.EXCHANGE_SOURCE_FANS_CLUB_SEND_GIFT
                                                    r11.element = r0
                                                    com.bytedance.android.live.recharge.model.ExchangeType r8 = com.bytedance.android.live.recharge.model.ExchangeType.EXCHANGE_TYPE_FANS_SEND_GIFT
                                                    goto L4f
                                                Ldb:
                                                    java.lang.String r0 = "5"
                                                    boolean r0 = r2.equals(r0)
                                                    if (r0 == 0) goto L4b
                                                    com.bytedance.android.live.recharge.exchange.trace.ExchangeTraceGiftSource r0 = com.bytedance.android.live.recharge.exchange.trace.ExchangeTraceGiftSource.EXCHANGE_SOURCE_LOTTERY_FANS_CLUB
                                                    r11.element = r0
                                                    com.bytedance.android.live.recharge.model.ExchangeType r8 = com.bytedance.android.live.recharge.model.ExchangeType.EXCHANGE_TYPE_LOTTERY_JOIN_FANS
                                                    goto L4f
                                                Leb:
                                                    r9 = 0
                                                    goto L35
                                                */
                                                throw new UnsupportedOperationException("Method not decompiled: X.C21175017mz.invoke(java.lang.Object, com.bytedance.ies.web.jsbridge2.CallContext):void");
                                            }
                                        };
                                    }
                                }), TuplesKt.to("updateWalletInfo", new BaseStatefulMethod.Provider() { // from class: X.0mu0
                                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                                    public final BaseStatefulMethod provideMethod() {
                                        return new BaseStatefulMethod<Object, Object>() { // from class: X.0mu1
                                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                                            public final void onTerminate() {
                                            }

                                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                                            public final void invoke(Object params, CallContext context2) {
                                                Intrinsics.checkNotNullParameter(params, "params");
                                                Intrinsics.checkNotNullParameter(context2, "context");
                                                ((IRechargeService) ServiceManager.LJIIJ(IRechargeService.class)).rechargeCenter().sync("jsb");
                                            }
                                        };
                                    }
                                }), TuplesKt.to("openCJCounter", new BaseStatefulMethod.Provider() { // from class: X.0mu2
                                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                                    public final BaseStatefulMethod provideMethod() {
                                        return new BaseStatefulMethod<C21167117li, Object>() { // from class: X.17lg
                                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                                            public final void onTerminate() {
                                            }

                                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                                            public final void invoke(C21167117li c21167117li, CallContext context2) {
                                                int price;
                                                AbstractC21156117jw abstractC21156117jwLIZIZ;
                                                C21167117li params = c21167117li;
                                                Intrinsics.checkNotNullParameter(params, "params");
                                                Intrinsics.checkNotNullParameter(context2, "context");
                                                HashMap map = new HashMap();
                                                map.put("previous_gift_id", String.valueOf(params.LJII()));
                                                map.put("previous_gift_money", String.valueOf(params.LJIIIIZZ()));
                                                map.put("previous_pay_money", String.valueOf(params.LJIIJ()));
                                                map.put("money_diff", String.valueOf(params.LJI()));
                                                map.put("previous_gift_type", params.LJIIIZ());
                                                map.put("recommend_package", String.valueOf(params.LJIIJJI()));
                                                map.put("is_recommend_package", String.valueOf(params.LJIILIIL()));
                                                map.put("event_module", params.LJ());
                                                Map<String, String> mapLJFF = params.LJFF();
                                                if (mapLJFF != null) {
                                                    for (Map.Entry<String, String> entry : mapLJFF.entrySet()) {
                                                        map.put(entry.getKey(), entry.getValue());
                                                    }
                                                }
                                                IChargeDeal iChargeDealLIZLLL = params.LIZLLL();
                                                if (iChargeDealLIZLLL != null) {
                                                    price = iChargeDealLIZLLL.getPrice();
                                                } else {
                                                    price = 0;
                                                }
                                                List<CustomChargeDeal> listLIZJ = params.LIZJ();
                                                if (listLIZJ != null) {
                                                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZJ, 10));
                                                    for (CustomChargeDeal customChargeDeal : listLIZJ) {
                                                        Intrinsics.checkNotNullParameter(customChargeDeal, "<this>");
                                                        long id = customChargeDeal.getId();
                                                        long minPrice = customChargeDeal.getMinPrice();
                                                        long maxPrice = customChargeDeal.getMaxPrice();
                                                        String describe = customChargeDeal.getDescribe();
                                                        String str = "";
                                                        if (describe == null) {
                                                            describe = "";
                                                        }
                                                        float diamondCountRate = customChargeDeal.getDiamondCountRate();
                                                        int rewardDiamondCount = customChargeDeal.getRewardDiamondCount();
                                                        String couponId = customChargeDeal.getCouponId();
                                                        if (couponId != null) {
                                                            str = couponId;
                                                        }
                                                        arrayList.add(new C21165317lQ(id, 0L, rewardDiamondCount, describe, "", minPrice, maxPrice, diamondCountRate, str, false));
                                                    }
                                                    abstractC21156117jwLIZIZ = C21176617nF.LIZ(arrayList, price, false, false);
                                                } else {
                                                    abstractC21156117jwLIZIZ = null;
                                                }
                                                if (abstractC21156117jwLIZIZ == null) {
                                                    IChargeDeal iChargeDealLIZLLL2 = params.LIZLLL();
                                                    if (iChargeDealLIZLLL2 != null && !iChargeDealLIZLLL2.isCustomizedDiamond()) {
                                                        abstractC21156117jwLIZIZ = C21173417mj.LIZIZ(params.LIZLLL());
                                                    } else {
                                                        finishWithFailure();
                                                        return;
                                                    }
                                                }
                                                C21166217lZ c21166217lZ = new C21166217lZ(map);
                                                c21166217lZ.LJIIIIZZ(params.LJIIL());
                                                c21166217lZ.LJI(params.LIZIZ());
                                                c21166217lZ.LJ(params.LIZ());
                                                C21167817lp c21167817lp = new C21167817lp(c21166217lZ, (String) null, false, 0, false, false, 0, 0, (JSONObject) null, (NoPasswordPayType) null, (Map) null, 4094);
                                                Context context3 = context2.getContext();
                                                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                                                InterfaceC21182517oC interfaceC21182517oCLJII = C21160317kc.LJII(C21163017l3.LIZIZ());
                                                if (context3 instanceof Activity) {
                                                    C21174517mu c21174517muLJIJ = interfaceC21182517oCLJII.LJIJ(abstractC21156117jwLIZIZ, c21167817lp, BusinessType.Generic);
                                                    Intrinsics.checkNotNullExpressionValue(C21180417nr.LIZ(c21174517muLJIJ.LJ, true).filter(new C21185617oh()).take(1L).subscribe(new AConsumerS130S0100000_43((Function1) new AObjectS179S0300000_43(c21174517muLJIJ, this, abstractC21156117jwLIZIZ, 19), 339)), "subscribe(...)");
                                                } else {
                                                    finishWithFailure();
                                                }
                                            }
                                        };
                                    }
                                }), TuplesKt.to("openRechargeWhenSwitchScreen", new BaseStatefulMethod.Provider() { // from class: X.0mu3
                                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                                    public final BaseStatefulMethod provideMethod() {
                                        return new BaseStatefulMethod<C21165617lT, Object>() { // from class: X.17lS
                                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                                            public final void onTerminate() {
                                            }

                                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                                            public final void invoke(C21165617lT c21165617lT, CallContext context2) {
                                                C21165617lT params = c21165617lT;
                                                Intrinsics.checkNotNullParameter(params, "params");
                                                Intrinsics.checkNotNullParameter(context2, "context");
                                                RxBus.LIZJ().LIZ(new C1139804Rd("source_for_live_recharge", new C1645230so2("", "", params.LIZLLL(), params.LJ(), params.LJI(), params.LIZIZ(), params.LJFF(), params.LIZ(), true)));
                                                finishWithSuccess();
                                            }
                                        };
                                    }
                                }), TuplesKt.to("openLiveRecharge", new BaseStatefulMethod.Provider() { // from class: X.0mu4
                                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                                    public final BaseStatefulMethod provideMethod() {
                                        return new BaseStatefulMethod<JSONObject, JSONObject>() { // from class: X.0oey
                                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                                            public final void onTerminate() {
                                            }

                                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                                            public final void invoke(JSONObject jSONObject, CallContext callContext) throws JSONException {
                                                String strOptString;
                                                String strOptString2;
                                                String strOptString3;
                                                String strOptString4;
                                                long jOptLong;
                                                long jOptLong2;
                                                long jOptLong3;
                                                long jOptLong4;
                                                int i;
                                                JSONObject jSONObject2 = jSONObject;
                                                String strOptString5 = "H5";
                                                String str = "";
                                                int iOptInt = 0;
                                                if (jSONObject2 == null) {
                                                    strOptString = "H5";
                                                    strOptString2 = "H5";
                                                    strOptString3 = "";
                                                    strOptString4 = "";
                                                    jOptLong = 0;
                                                    jOptLong2 = 0;
                                                    jOptLong3 = 0;
                                                    jOptLong4 = 0;
                                                    i = 1;
                                                } else {
                                                    if (TextUtils.equals("new_page", jSONObject2.optString("type", ""))) {
                                                        i = 2;
                                                    } else {
                                                        i = 1;
                                                    }
                                                    strOptString = jSONObject2.optString("enter_from", "H5");
                                                    strOptString2 = jSONObject2.optString("click_type", "H5");
                                                    JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("args");
                                                    if (jSONObjectOptJSONObject == null) {
                                                        strOptString3 = "";
                                                        strOptString4 = "";
                                                        jOptLong = 0;
                                                        jOptLong2 = 0;
                                                        jOptLong3 = 0;
                                                        jOptLong4 = 0;
                                                    } else {
                                                        strOptString5 = jSONObjectOptJSONObject.optString("charge_reason", "H5");
                                                        jSONObjectOptJSONObject.optInt("charge_type");
                                                        iOptInt = jSONObjectOptJSONObject.optInt("business_scene");
                                                        jOptLong2 = jSONObjectOptJSONObject.optLong("previous_gift_id", 0L);
                                                        jOptLong3 = jSONObjectOptJSONObject.optLong("previous_gift_money", 0L);
                                                        jOptLong4 = jSONObjectOptJSONObject.optLong("previous_pay_money", 0L);
                                                        jOptLong = jSONObjectOptJSONObject.optLong("money_diff", 0L);
                                                        String strOptString6 = jSONObjectOptJSONObject.optString("previous_gift_type", "");
                                                        strOptString4 = jSONObjectOptJSONObject.optString("request_page", "");
                                                        strOptString3 = jSONObjectOptJSONObject.optString("promotion_source", "");
                                                        str = strOptString6;
                                                    }
                                                }
                                                Observable<Long> observableObserveWallet = ((IRechargeService) ServiceManager.getService(IRechargeService.class)).rechargeCenter().observeWallet();
                                                C1637570sbg c1637570sbg = RxUtil.LIZ;
                                                ((InterfaceC918970Zue) observableObserveWallet.compose(new C945080aal()).as(C1634230sWI.LJ(C1295704vQ.LIZIZ(callContext.getContext())))).LIZJ(new AConsumerS117S0100000_30(callContext, 583), RxUtil.LIZIZ);
                                                C1645230so2 c1645230so2 = new C1645230so2(i, strOptString, strOptString2, strOptString5, 0);
                                                if (jOptLong > 0) {
                                                    c1645230so2.LJI = jOptLong;
                                                }
                                                if (jOptLong2 > 0) {
                                                    c1645230so2.LJII = jOptLong2;
                                                }
                                                if (jOptLong3 > 0) {
                                                    c1645230so2.LJIIIIZZ = jOptLong3;
                                                }
                                                if (jOptLong4 > 0) {
                                                    c1645230so2.LJIIJ = jOptLong4;
                                                }
                                                if (!TextUtils.isEmpty(str)) {
                                                    c1645230so2.LJIIJJI = str;
                                                }
                                                if (!TextUtils.isEmpty(strOptString4)) {
                                                    c1645230so2.LJIILJJIL = strOptString4;
                                                }
                                                if (iOptInt > 0) {
                                                    c1645230so2.LJFF = iOptInt;
                                                }
                                                if (!TextUtils.isEmpty(strOptString3)) {
                                                    c1645230so2.LJIILL = strOptString3;
                                                }
                                                if (getCallContext() != null && !TextUtils.isEmpty(getCallContext().getUrl())) {
                                                    c1645230so2.LJIJ = Uri.parse(getCallContext().getUrl()).getPath();
                                                }
                                                c1645230so2.LJIIZILJ = "OpenLiveRechargeMethod";
                                                RxBus.LIZJ().LIZ(c1645230so2);
                                                JSONObject jSONObject3 = new JSONObject();
                                                jSONObject3.put("code", 1);
                                                finishWithResult(jSONObject3);
                                            }
                                        };
                                    }
                                }), TuplesKt.to("dismissRechargeDialog", new BaseStatefulMethod.Provider() { // from class: X.0mnS
                                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                                    public final BaseStatefulMethod provideMethod() {
                                        return new BaseStatefulMethod<Object, Object>() { // from class: X.0mnR
                                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                                            public final void onTerminate() {
                                            }

                                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                                            public final void invoke(Object params, CallContext context2) {
                                                Intrinsics.checkNotNullParameter(params, "params");
                                                Intrinsics.checkNotNullParameter(context2, "context");
                                                RxBus.LIZJ().LIZ(new C1414240mnT());
                                            }
                                        };
                                    }
                                }), TuplesKt.to("revenue.notifyIncomeExchangeResult", new BaseStatefulMethod.Provider() { // from class: X.0mu5
                                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                                    public final BaseStatefulMethod provideMethod() {
                                        return new AbstractC1410190mgw<C21178317nW, Object>() { // from class: X.17nV
                                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                                            public final void invoke(Object obj, CallContext callContext) {
                                                int iIntValue;
                                                int iIntValue2;
                                                C21178317nW args = (C21178317nW) obj;
                                                Intrinsics.checkNotNullParameter(args, "args");
                                                Intrinsics.checkNotNullParameter(callContext, "callContext");
                                                String strLIZLLL = args.LIZLLL();
                                                String str = "";
                                                if (strLIZLLL == null) {
                                                    strLIZLLL = "";
                                                }
                                                Integer numLJ = args.LJ();
                                                int iIntValue3 = 0;
                                                if (numLJ != null) {
                                                    iIntValue = numLJ.intValue();
                                                } else {
                                                    iIntValue = 0;
                                                }
                                                String strLJFF = args.LJFF();
                                                if (strLJFF == null) {
                                                    strLJFF = "";
                                                }
                                                Integer numLIZ = args.LIZ();
                                                if (numLIZ != null) {
                                                    iIntValue2 = numLIZ.intValue();
                                                } else {
                                                    iIntValue2 = 0;
                                                }
                                                Integer numLIZIZ = args.LIZIZ();
                                                if (numLIZIZ != null) {
                                                    iIntValue3 = numLIZIZ.intValue();
                                                }
                                                String strLIZJ = args.LIZJ();
                                                if (strLIZJ != null) {
                                                    str = strLIZJ;
                                                }
                                                C21178117nU c21178117nU = new C21178117nU(strLIZLLL, iIntValue, strLJFF, iIntValue2, iIntValue3, str);
                                                C21223317um.LIZ("Incentive/RevenueNotifyIncomeExchangeResultMethod", c21178117nU.toString());
                                                InterfaceC921800ZzD service = C21161317km.a.getService(InterfaceC21186817ot.class);
                                                Intrinsics.checkNotNull(service);
                                                ((InterfaceC21186817ot) service).LJIIIIZZ(c21178117nU);
                                                finishWithSuccess();
                                            }
                                        };
                                    }
                                }));
                            }
                        });
                    }
                };
            case 57:
                return new C1649790svO((InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"));
            case 58:
                return new C21144517i4((InterfaceC1641580si9) C17W8.LIZJ(context, InterfaceC1641580si9.class, "roomMessageService"));
            default:
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Undefined service index ");
                sb.append(serviceFactoryIndex);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
    }
}
