package X;

import Y.AConsumerS130S0100000_43;
import Y.AFunctionS475S0100000_43;
import Y.AObjectS0S0610100_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS1S0500100_43;
import Y.AObjectS2S0200100_43;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.recharge.exchange.dialog.AbsCashExchangeDialog;
import com.bytedance.android.live.recharge.exchange.dialog.CashExchangeDialogNew;
import com.bytedance.android.live.recharge.exchange.model.AutoExchangeStatus;
import com.bytedance.android.live.recharge.exchange.model.ReqFrom;
import com.bytedance.android.live.recharge.model.ExchangeType;
import com.bytedance.android.live.recharge.platform.business.IExchangeStatusService;
import com.bytedance.android.live.recharge.platform.business.model.ITaskGoldRewardResult;
import com.bytedance.android.live.recharge.platform.core.config.TaskGoldRewardReqFrom;
import com.bytedance.android.live.recharge.trace.ExchangeTraceEvent;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.TypesJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.17lf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21166817lf implements C07VH, InterfaceC21150917j6 {
    public final IExchangeStatusService a;
    public final String b;
    public final CompositeDisposable c;
    public InterfaceC21191617pf d;
    public C21151017j7 e;

    @Override // X.InterfaceC21150917j6
    public final void EA() {
    }

    @Override // X.InterfaceC21150917j6
    public final boolean Kx0() {
        return C20470414wd.LIZ();
    }

    @Override // X.C07VH
    public final void onStop() {
        this.c.clear();
    }

    @Override // X.C07VH
    public final void onStart() {
        C21186517oq c21186517oq = new InterfaceC21191617pf() { // from class: X.17oq
            @Override // X.InterfaceC21191617pf
            public final CashExchangeDialogNew LIZ(Context outerContext) {
                Intrinsics.checkNotNullParameter(outerContext, "outerContext");
                return new CashExchangeDialogNew(outerContext);
            }
        };
        Intrinsics.checkNotNullParameter(c21186517oq, "<set-?>");
        this.d = c21186517oq;
    }

    public C21166817lf(IExchangeStatusService exchangeStatusService) {
        Intrinsics.checkNotNullParameter(exchangeStatusService, "exchangeStatusService");
        this.a = exchangeStatusService;
        this.b = "ExchangeInternalService";
        this.c = new CompositeDisposable();
    }

    public final void LIZ(long j, InterfaceC21185817oj interfaceC21185817oj) {
        C1481450oXs.LIZ().getClass();
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC21188417p9 interfaceC21188417p9 = (InterfaceC21188417p9) ((InterfaceC1458510nws) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC21188417p9.class));
        boolean hideCombineExchange = ((IRechargeService) ServiceManager.LJIIJ(IRechargeService.class)).rechargeCenter().getExchangeInfo().getHideCombineExchange();
        if (C17OA.LIZ() != 0 && !hideCombineExchange) {
            C17HY c17hy = C17HY.LIZ;
            C1643180skj c1643180skj = new C1643180skj();
            c17hy.getClass();
            C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
            c1635670sYc.LIZ("diamond_count", Long.valueOf(j).toString());
            Integer num = 0;
            c1635670sYc.LIZ("source", num.toString());
            Integer num2 = 1;
            c1635670sYc.LIZ("exchange_type", num2.toString());
            Single singleSingleOrError = ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/wallet_api/trial_exchange_income/", TypesJVMKt.getJavaType(Reflection.typeOf(C1580540r7h.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ).singleOrError();
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            RxUtilKt.LIZIZ(singleSingleOrError.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS2S0200100_43(interfaceC21188417p9, interfaceC21185817oj, j, 15), 745), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(197), 739)), this.c);
            return;
        }
        if (interfaceC21188417p9 == null) {
            return;
        }
        interfaceC21188417p9.gW0(j, interfaceC21185817oj, false, 0, 0);
    }

    @Override // X.InterfaceC21150917j6
    public final InterfaceC1648280ssx getCashExchangeDelegate(View view, List actionView, TextView updateView, Function1 function1, int i, Context context) {
        Intrinsics.checkNotNullParameter(actionView, "actionView");
        Intrinsics.checkNotNullParameter(updateView, "updateView");
        Intrinsics.checkNotNullParameter(context, "context");
        return new C17O7(view, actionView, updateView, function1, i, context);
    }

    @Override // X.InterfaceC21150917j6
    public final void fN(final Context context, final ExchangeType type, final IImageModel iImageModel, final long j, final Map<String, String> extraMap, final InterfaceC21185817oj listener) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(extraMap, "extraMap");
        Intrinsics.checkNotNullParameter(listener, "listener");
        RxUtilKt.LIZIZ(Observable.just(1).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS130S0100000_43((Object) new Function1() { // from class: X.17ic
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Observable<R> map;
                Disposable disposableSubscribe;
                AbsCashExchangeDialog absCashExchangeDialog;
                AbsCashExchangeDialog absCashExchangeDialog2;
                long j2 = j;
                Context context2 = context;
                InterfaceC21185817oj interfaceC21185817oj = listener;
                C21166817lf c21166817lf = this;
                ExchangeType exchangeType = type;
                IImageModel iImageModel2 = iImageModel;
                Map<String, String> map2 = extraMap;
                if (j2 > 0 && C21161517ko.LIZ() && context2 != null) {
                    C21151017j7 c21151017j7 = c21166817lf.e;
                    boolean zLIZ = false;
                    if (c21151017j7 != null && (absCashExchangeDialog = c21151017j7.LIZ) != null && absCashExchangeDialog.isShowing() && (absCashExchangeDialog2 = c21151017j7.LIZ) != null) {
                        absCashExchangeDialog2.dismiss();
                    }
                    if (((C21147117iU) C21146617iP.LIZIZ.getValue(null, C21146617iP.LIZ[0])).LIZIZ()) {
                        if (C20470414wd.LIZ()) {
                            if (c21166817lf.a.getAutoExchangeStatus() == AutoExchangeStatus.UnKnown.getValue()) {
                                Observable<Integer> observableFetchExchangeStatus = c21166817lf.a.fetchExchangeStatus(ReqFrom.UnKnown.getValue());
                                if (observableFetchExchangeStatus != null && (map = observableFetchExchangeStatus.map(new AFunctionS475S0100000_43((Object) new AObjectS134S0000000_43(195), 99))) != 0 && (disposableSubscribe = map.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS1S0500100_43(c21166817lf, context2, exchangeType, iImageModel2, j2, interfaceC21185817oj, 2), 740))) != null) {
                                    RxUtilKt.LIZIZ(disposableSubscribe, c21166817lf.c);
                                }
                                return Unit.INSTANCE;
                            }
                            if (c21166817lf.a.getAutoExchangeStatus() == AutoExchangeStatus.UnSync.getValue()) {
                                interfaceC21185817oj.LIZJ();
                                return Unit.INSTANCE;
                            }
                            if (c21166817lf.a.getAutoExchangeStatus() == AutoExchangeStatus.Open.getValue()) {
                                zLIZ = true;
                            }
                        } else {
                            zLIZ = C17Q7.LIZ();
                        }
                        c21166817lf.LIZJ(context2, exchangeType, iImageModel2, j2, zLIZ, map2, interfaceC21185817oj);
                    } else if (C17N2.LIZ() > 2 && C17Q7.LIZ()) {
                        c21166817lf.LIZ(j2, interfaceC21185817oj);
                    } else {
                        c21166817lf.LIZIZ(context2, exchangeType, iImageModel2, j2, C17Q7.LIZ(), map2, interfaceC21185817oj);
                    }
                    return Unit.INSTANCE;
                }
                interfaceC21185817oj.LIZJ();
                return Unit.INSTANCE;
            }
        }, 742)), this.c);
    }

    public final void LIZIZ(Context context, ExchangeType exchangeType, IImageModel iImageModel, long j, boolean z, Map<String, String> map, InterfaceC21185817oj interfaceC21185817oj) {
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("req_from", Integer.valueOf(TaskGoldRewardReqFrom.ExchangePopup.getValue()).toString());
        c1635670sYc.LIZ("exchange_diamond", Long.valueOf(j).toString());
        Observable observableSubscribeOn = ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/growth/task_center/get_gold_reward/", TypesJVMKt.getJavaType(Reflection.typeOf(ITaskGoldRewardResult.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ).map(new AFunctionS475S0100000_43((Object) new AObjectS134S0000000_43(196), 100)).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        Single singleSingleOrError = RxUtilKt.LJ(observableSubscribeOn).singleOrError();
        Intrinsics.checkNotNullExpressionValue(singleSingleOrError, "singleOrError(...)");
        RxUtilKt.LIZIZ(singleSingleOrError.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS0S0610100_43(this, context, exchangeType, iImageModel, j, z, map, interfaceC21185817oj, 0), 743), new AConsumerS130S0100000_43((Object) new AObjectS0S0610100_43(this, context, exchangeType, iImageModel, j, z, map, interfaceC21185817oj, 1), 744)), this.c);
    }

    public final void LIZJ(Context context, ExchangeType exchangeType, IImageModel iImageModel, final long j, final boolean z, Map<String, String> map, InterfaceC21185817oj interfaceC21185817oj) {
        Object obj;
        if (context == null) {
            return;
        }
        final InterfaceC21190017pP interfaceC21190017pP = (InterfaceC21190017pP) C21160317kc.LJIIIIZZ(C21163017l3.LIZIZ()).LJJJLZIJ(InterfaceC21190017pP.class);
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("money", String.valueOf(j));
        String str = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[1] = TuplesKt.to("is_auto_exchange", obj);
        if (!interfaceC21190017pP.LJIILJJIL() || z) {
            str = "0";
        }
        pairArr[2] = TuplesKt.to("is_toast_show", str);
        pairArr[3] = TuplesKt.to("user_id", ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUserId());
        Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
        HashMap map2 = new HashMap();
        map2.put("request_page", "gift_sendgift");
        map2.put("charge_reason", "exchange_diamond");
        if (mapMapOf != null) {
            map2.putAll(mapMapOf);
        }
        C1148780ftJ.LIZLLL("livesdk_diamond_automatic_exchange", map2, IRoom.class, C274780Aj3.class);
        C21065917Pa.LIZ(ExchangeTraceEvent.DIAMOND_AUTO_EXCHANGE.getEventType(), "pre_check", new Function1() { // from class: X.17oH
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) throws JSONException {
                String str2;
                long j2 = j;
                InterfaceC21190017pP interfaceC21190017pP2 = interfaceC21190017pP;
                boolean z2 = z;
                JSONObject extra = (JSONObject) obj2;
                Intrinsics.checkNotNullParameter(extra, "extra");
                extra.put("money", String.valueOf(j2));
                if (interfaceC21190017pP2.LJIILJJIL() && !z2) {
                    str2 = "展示";
                } else {
                    str2 = "未展示";
                }
                extra.put("is_toast_show", str2);
                return Unit.INSTANCE;
            }
        });
        String str2 = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("try to exchange diamond by income, is auto exchange: ");
        sb.append(z);
        C21223317um.LIZLLL(str2, StringBuilderCache.release(sb));
        if (z) {
            C17Q6.LIZJ(map);
            LIZ(j, interfaceC21185817oj);
        } else if (!interfaceC21190017pP.LIZLLL()) {
            interfaceC21185817oj.LIZJ();
        } else {
            LIZIZ(context, exchangeType, iImageModel, j, z, map, interfaceC21185817oj);
        }
    }
}
