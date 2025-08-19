package X;

import Y.AConsumerS117S0100000_30;
import Y.AConsumerS187S0000000_30;
import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.profit.privilege.model.ProfitCheckType;
import com.bytedance.android.live.recharge.platform.model.NoPasswordGuideSource;
import com.bytedance.android.live.recharge.platform.model.NoPasswordPayType;
import com.bytedance.android.live.recharge.trace.RechargeTraceStep;
import com.bytedance.android.live.wallet.model.PayChannel;
import com.bytedance.android.live.wallet.model.WalletCheckOrderOriginalResult;
import com.bytedance.android.live.wallet.monitor.WalletMonitorEvent;
import com.bytedance.android.live.wallet.monitor.WalletMonitorService;
import com.bytedance.android.live.wallet.platform.api.IWalletApi;
import com.bytedance.android.livesdkapi.depend.model.wallet.DetailChargeDeal;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.operators.observable.ObservableRetryWhen;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.17lv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21168417lv extends C21168317lu implements InterfaceC1417890mtM {
    @Override // X.InterfaceC1417890mtM
    public final void LIZ(C1417880mtL c1417880mtL) throws JSONException {
        WalletMonitorEvent walletMonitorEvent;
        int i;
        InterfaceC1417570msq interfaceC1417570msqLIZIZ = C21160317kc.LIZIZ(C21163017l3.LIZIZ());
        int i2 = c1417880mtL.LIZIZ;
        HashMap<String, String> mapLIZLLL = LIZLLL();
        HashMap<String, Object> mapLIZJ = LIZJ("cj_on_pay_callback");
        mapLIZJ.put("callback_code", String.valueOf(i2));
        mapLIZLLL.put("callback_code", String.valueOf(i2));
        C1148780ftJ.LIZJ("livesdk_cj_on_pay_callback", mapLIZLLL);
        C21066117Pc c21066117Pc = C21066017Pb.LIZ;
        C21066017Pb.LIZ(RechargeTraceStep.STEP_CJ_CALLBACK, mapLIZLLL);
        if (i2 == 112) {
            walletMonitorEvent = WalletMonitorEvent.WALLET_PAY_PARAMS_ILLEGAL;
        } else if (i2 == 105) {
            walletMonitorEvent = WalletMonitorEvent.WALLET_PAY_COUNTER_TRIGGER_FAILED;
        } else if (i2 == 101) {
            walletMonitorEvent = WalletMonitorEvent.WALLET_PAY_RESULT_PROCESSING;
        } else if (i2 == 102) {
            walletMonitorEvent = WalletMonitorEvent.WALLET_PAY_RESULT_FAILED;
        } else if (i2 == 103) {
            walletMonitorEvent = WalletMonitorEvent.WALLET_PAY_RESULT_TIMEOUT;
        } else if (i2 == 109) {
            walletMonitorEvent = WalletMonitorEvent.WALLET_PAY_NETWORK_ERROR;
        } else if (i2 == 104) {
            walletMonitorEvent = WalletMonitorEvent.WALLET_PAY_RESULT_CANCELED;
        } else if (i2 == 113) {
            walletMonitorEvent = WalletMonitorEvent.WALLET_PAY_INSUFFICIENT_BALANCE;
        } else if (i2 == 108) {
            walletMonitorEvent = WalletMonitorEvent.WALLET_PAY_LOGIN_FAILURE;
        } else if (i2 == 0) {
            walletMonitorEvent = WalletMonitorEvent.WALLET_PAY_RESULT_SUCCEED;
        } else {
            walletMonitorEvent = WalletMonitorEvent.WALLET_PAY_RESULT_OTHER;
        }
        C21168817lz.LIZLLL(true, walletMonitorEvent, mapLIZJ, null);
        C20878916gK.LJFF("wallet_pay_alog_tag", mapLIZJ);
        if (i2 != 112 && i2 != 105 && i2 != 0 && i2 != 101 && i2 != 102 && i2 != 103 && i2 != 109 && i2 != 104 && i2 != 113) {
            if (i2 == 108) {
                C21169117m2.LIZJ(1, this.LIZIZ, this.LIZJ.getDiamondId(), PayChannel.UNKNOWN, String.valueOf(i2));
                Activity activity = this.LIZLLL.get();
                if (activity != null) {
                    ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).m0(activity).subscribe(new AConsumerS117S0100000_30(interfaceC1417570msqLIZIZ, 578), new AConsumerS117S0100000_30(interfaceC1417570msqLIZIZ, 579));
                }
                String strValueOf = String.valueOf(i2);
                HashMap<String, String> mapLIZLLL2 = LIZLLL();
                if (!TextUtils.isEmpty(strValueOf)) {
                    mapLIZLLL2.put("failure_type", strValueOf);
                }
                C21063217Nz.LIZ("livesdk_recharge_fail", mapLIZLLL2);
                return;
            }
            if (i2 == 111 || i2 != 110) {
                return;
            }
            this.LIZ.LIZ(2);
            return;
        }
        interfaceC1417570msqLIZIZ.releaseAll();
        PayChannel payChannel = PayChannel.UNKNOWN;
        String strLIZ = C21169117m2.LIZ(c1417880mtL.LIZ);
        if (TextUtils.equals("wxpay", strLIZ)) {
            payChannel = PayChannel.WEIXIN;
        } else if (TextUtils.equals("alipay", strLIZ)) {
            payChannel = PayChannel.ALIPAY;
        }
        this.LJ = payChannel;
        if (i2 != 0 && i2 != 101) {
            C21182417oB c21182417oB = new C21182417oB();
            if (i2 == 104) {
                C21169117m2.LIZJ(2, this.LIZIZ, this.LIZJ.getDiamondId(), payChannel, String.valueOf(i2));
                c21182417oB.LIZ = 2;
                C21063217Nz.LIZ("livesdk_check_out_leave", LIZLLL());
            } else {
                C21169117m2.LIZJ(1, this.LIZIZ, this.LIZJ.getDiamondId(), payChannel, String.valueOf(i2));
                c21182417oB.LIZ = 5;
            }
            Map<String, String> map = c1417880mtL.LIZ;
            if (map != null && !TextUtils.isEmpty(map.get("toast_msg"))) {
                c21182417oB.LIZIZ = c1417880mtL.LIZ.get("toast_msg");
            }
            this.LIZ.LIZIZ(c21182417oB);
            String strValueOf2 = String.valueOf(i2);
            HashMap<String, String> mapLIZLLL3 = LIZLLL();
            if (!TextUtils.isEmpty(strValueOf2)) {
                mapLIZLLL3.put("failure_type", strValueOf2);
            }
            C21063217Nz.LIZ("livesdk_recharge_fail", mapLIZLLL3);
            return;
        }
        if (i2 == 0) {
            i = 0;
        } else {
            i = 3;
        }
        final String strLIZ2 = C21169117m2.LIZ(c1417880mtL.LIZ);
        HashMap<String, Object> mapLIZJ2 = LIZJ("check_order");
        mapLIZJ2.put("code", String.valueOf(i2));
        mapLIZJ2.put("pay_type", strLIZ2);
        C21168817lz.LIZ("ttlive_wallet_check_order", 0, mapLIZJ2);
        C20878916gK.LJFF("wallet_pay_alog_tag", mapLIZJ2);
        final C21187817p3 c21187817p3 = new C21187817p3();
        c21187817p3.LIZIZ(this.LIZIZ);
        final String strValueOf3 = String.valueOf(i2);
        final DetailChargeDeal detailChargeDeal = this.LIZJ;
        if (!TextUtils.isEmpty(c21187817p3.LIZ())) {
            HashMap<String, Object> mapLIZJ3 = LIZJ("start_check_order");
            mapLIZJ3.put("code", String.valueOf(strValueOf3));
            mapLIZJ3.put("pay_type", strLIZ2);
            mapLIZJ3.put("order_id", c21187817p3.LIZ());
            C21168817lz.LIZ("ttlive_wallet_start_check_order", 0, mapLIZJ3);
            C20878916gK.LJFF("wallet_pay_alog_tag", mapLIZJ3);
            this.LIZ.LIZ(1);
            final C1358490lLY c1358490lLY = new C1358490lLY();
            HashMap map2 = new HashMap();
            map2.put("order_id", c21187817p3.LIZ());
            Observable<WalletCheckOrderOriginalResult> observableQueryOrder = ((IWalletApi) ((InterfaceC1430390nDW) C1486680ogJ.LIZ(InterfaceC1430390nDW.class)).getService(IWalletApi.class)).queryOrder(map2);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            C1631590sS2 c1631590sS2 = (C1631590sS2) observableQueryOrder.compose(new C945080aal()).doOnNext(new AConsumerS187S0000000_30(9)).as(new C923850a2W());
            c1631590sS2.getClass();
            ObservableRetryWhen observableRetryWhen = new ObservableRetryWhen(c1631590sS2.LIZ, c1358490lLY);
            RxJavaPlugins.onAssembly(observableRetryWhen);
            observableRetryWhen.subscribe(new Consumer<WalletCheckOrderOriginalResult>() { // from class: X.17lw
                /* JADX WARN: Multi-variable type inference failed */
                @Override // io.reactivex.functions.Consumer
                public final void accept(WalletCheckOrderOriginalResult walletCheckOrderOriginalResult) throws JSONException {
                    HashMap<String, String> extra;
                    String str;
                    boolean z;
                    WalletCheckOrderOriginalResult walletCheckOrderOriginalResult2 = walletCheckOrderOriginalResult;
                    C1428080n9n c1428080n9n = (C1428080n9n) walletCheckOrderOriginalResult2.data;
                    HashMap<String, Object> mapLIZJ4 = this.LIZJ("check_order_success");
                    mapLIZJ4.put("order_id", c21187817p3.LIZ());
                    mapLIZJ4.put("pay_type", strLIZ2);
                    C21066017Pb.LIZJ(null, mapLIZJ4, true);
                    int i3 = c1428080n9n.LIZ;
                    String str2 = ProfileManager.VERSION;
                    if (i3 == 1) {
                        C21168817lz.LIZLLL(true, WalletMonitorEvent.WALLET_QUERY_ORDER_PAY_SUCCESS, mapLIZJ4, null);
                        C20878916gK.LJFF("wallet_pay_alog_tag", mapLIZJ4);
                        C21182417oB c21182417oB2 = new C21182417oB();
                        c21182417oB2.LIZ = 1;
                        c21182417oB2.LIZJ = c21187817p3.LIZ();
                        if (!TextUtils.isEmpty(c1428080n9n.LIZIZ)) {
                            C21168317lu c21168317lu = this;
                            String str3 = c1428080n9n.LIZIZ;
                            c21168317lu.getClass();
                            try {
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.l.wal.pay1.TTCJPayObserverWrapper", "isNoPasswordPay", "org/json/JSONException", ProfileManager.VERSION);
                                C20878916gK.LJ("wallet_pay_alog_tag", "parse query order extra error");
                            }
                            if (new JSONObject(str3).optInt("cj_means") != 1) {
                                z = false;
                            } else {
                                z = true;
                            }
                            c21182417oB2.LIZLLL = z;
                        }
                        R r = walletCheckOrderOriginalResult2.extra;
                        if (r != 0) {
                            C0A4X c0a4x = (C0A4X) r;
                            C21179217nf c21179217nf = new C21179217nf();
                            c21179217nf.LIZ = c0a4x.d;
                            c21179217nf.LIZIZ = c0a4x.e;
                            c21179217nf.LIZJ = c0a4x.f;
                            c21182417oB2.LJ = c21179217nf;
                            String str4 = c0a4x.h;
                            if (str4 != null) {
                                ToastUtil.centerToast(str4);
                            }
                        }
                        if (this.LIZJ.getNoPasswordType() != NoPasswordPayType.NOT_USE_NO_PASSWORD.getValue()) {
                            HashMap<String, String> map3 = new HashMap<>();
                            if (c21182417oB2.LJ == null) {
                                c21182417oB2.LJ = new C21179217nf();
                            }
                            R r2 = walletCheckOrderOriginalResult2.extra;
                            if (r2 != 0 && ((C0A4X) r2).g == 3) {
                                map3.put("pk_check_order_fail_key", ProfileManager.VERSION);
                            }
                            c21182417oB2.LJ.LJFF = map3;
                        }
                        this.LIZ.LIZIZ(c21182417oB2);
                    } else {
                        C21168317lu c21168317lu2 = this;
                        c21168317lu2.getClass();
                        C21182417oB c21182417oB3 = new C21182417oB();
                        c21182417oB3.LIZ = 3;
                        c21168317lu2.LIZ.LIZIZ(c21182417oB3);
                        C21168817lz.LIZLLL(true, WalletMonitorEvent.WALLET_QUERY_ORDER_PAY_FAILED, mapLIZJ4, null);
                    }
                    C21169117m2.LIZLLL(0, c1358490lLY.a, c21187817p3, null, strValueOf3);
                    C21168317lu c21168317lu3 = this;
                    DetailChargeDeal detailChargeDeal2 = c21168317lu3.LIZJ;
                    String str5 = strLIZ2;
                    if (!c21168317lu3.LJFF) {
                        HashMap<String, String> mapLIZLLL4 = c21168317lu3.LIZLLL();
                        if (detailChargeDeal2 != null && (extra = detailChargeDeal2.getExtra()) != null) {
                            String str6 = extra.get("server_predict_default_charge");
                            if (!TextUtils.isEmpty(str6)) {
                                mapLIZLLL4.put("server_predict_default_charge", str6);
                            }
                            String str7 = extra.get("charge_poor_exceptions");
                            if (!TextUtils.isEmpty(str7)) {
                                mapLIZLLL4.put("charge_poor_exceptions", str7);
                            }
                            String str8 = extra.get("client_predict_default_charge");
                            if (!TextUtils.isEmpty(str8)) {
                                mapLIZLLL4.put("client_predict_default_charge", str8);
                            }
                            String str9 = extra.get("client_charge_poor_exceptions");
                            if (!TextUtils.isEmpty(str9)) {
                                mapLIZLLL4.put("client_charge_poor_exceptions", str9);
                            }
                            String str10 = extra.get("session_id");
                            if (!TextUtils.isEmpty(str10)) {
                                mapLIZLLL4.put("session_id", str10);
                            }
                            if (!TextUtils.isEmpty(extra.get("is_recommend_package"))) {
                                mapLIZLLL4.put("is_recommend_package", extra.get("is_recommend_package"));
                            }
                            if (!TextUtils.equals(String.valueOf(detailChargeDeal2.getDiamondId()), extra.get("default_id"))) {
                                str = "0";
                            } else {
                                str = ProfileManager.VERSION;
                            }
                            mapLIZLLL4.put("is_default", str);
                        }
                        mapLIZLLL4.put("pay_method", str5);
                        mapLIZLLL4.put("growth_deepevent", String.valueOf(1));
                        mapLIZLLL4.put("order_id", c21168317lu3.LIZIZ);
                        if (TextUtils.isEmpty(detailChargeDeal2.oneStepScene())) {
                            str2 = "0";
                        }
                        mapLIZLLL4.put("is_integration_recharge", str2);
                        c21168317lu3.LIZIZ(mapLIZLLL4);
                        String str11 = detailChargeDeal2.getExtra().get("guide_source");
                        if (!TextUtils.isEmpty(str11)) {
                            mapLIZLLL4.put("event_module", str11);
                        }
                        if (NoPasswordGuideSource.DOUYIN_OR_ZFB.getValue().equals(str11)) {
                            mapLIZLLL4.put("event_module", "password_free");
                        }
                        if (NoPasswordGuideSource.PK_ONE_STEP.getValue().equals(str11)) {
                            mapLIZLLL4.put("event_module", "password_free_v2");
                        }
                        mapLIZLLL4.putAll(mapLIZLLL4);
                        C21063217Nz.LIZ("livesdk_recharge_success", mapLIZLLL4);
                        C21066117Pc c21066117Pc2 = C21066017Pb.LIZ;
                        C21066017Pb.LIZ(RechargeTraceStep.STEP_RECHARGE_SUCCESS, mapLIZLLL4);
                    }
                    C21168317lu c21168317lu4 = this;
                    C21187817p3 c21187817p32 = c21187817p3;
                    DetailChargeDeal detailChargeDeal3 = detailChargeDeal;
                    c21168317lu4.getClass();
                    if (c21187817p32 != null && detailChargeDeal3 != null) {
                        HashMap map4 = new HashMap();
                        String strLIZ3 = c21187817p32.LIZ();
                        if (strLIZ3 != null) {
                            map4.put("order_id", strLIZ3);
                        }
                        String str12 = detailChargeDeal3.getExtra().get("giving_diamond_badge");
                        if (str12 != null) {
                            map4.put("giving_diamond_badge", str12);
                        }
                        String str13 = detailChargeDeal3.getExtra().get("giving_diamond_bar");
                        if (str13 != null) {
                            map4.put("giving_diamond_bar", str13);
                        }
                        String str14 = detailChargeDeal3.getExtra().get("pre_calc_info");
                        if (str14 != null) {
                            map4.put("pre_calc_info", str14);
                        }
                        ((InterfaceC1413680mmZ) C1486650ogG.LIZJ(InterfaceC1413680mmZ.class)).z(ProfitCheckType.RECHARGE_COUPON_ACTIVITY, map4, null);
                    }
                }
            }, new Consumer<Throwable>(c21187817p3, strLIZ2, c1358490lLY, detailChargeDeal, strValueOf3) { // from class: X.17m1
                public final /* synthetic */ C21187817p3 a;
                public final /* synthetic */ String b;
                public final /* synthetic */ C1358490lLY c;
                public final /* synthetic */ String d;

                @Override // io.reactivex.functions.Consumer
                public final void accept(Throwable th) throws JSONException {
                    Throwable th2 = th;
                    HashMap<String, Object> mapLIZJ4 = this.e.LIZJ("check_order_fail");
                    mapLIZJ4.put("order_id", this.a.LIZ());
                    mapLIZJ4.put("pay_type", this.b);
                    C21066017Pb.LIZJ(th2, mapLIZJ4, false);
                    C21168817lz.LIZJ(WalletMonitorService.WALLET_CHECK_ORDER_FAIL, mapLIZJ4, th2);
                    C20878916gK.LJFF("wallet_pay_alog_tag", mapLIZJ4);
                    C21169117m2.LIZLLL(1, this.c.a, this.a, th2, this.d);
                    C21168317lu c21168317lu = this.e;
                    c21168317lu.getClass();
                    C21182417oB c21182417oB2 = new C21182417oB();
                    if (th2 instanceof ApiServerException) {
                        c21182417oB2.LIZIZ = ((ApiServerException) th2).getPrompt();
                    }
                    c21182417oB2.LIZ = 3;
                    c21168317lu.LIZ.LIZIZ(c21182417oB2);
                }

                {
                    this.d = strValueOf3;
                }
            });
        }
        C21169117m2.LIZJ(i, this.LIZIZ, this.LIZJ.getDiamondId(), this.LJ, String.valueOf(i2));
    }

    @Override // X.InterfaceC1417890mtM
    public void onEvent(String str, Map<String, String> map) {
        onCallEvent(str, map);
    }

    public C21168417lv(Activity activity, C21171117mM c21171117mM, DetailChargeDeal detailChargeDeal) {
        super(activity, c21171117mM, detailChargeDeal);
    }
}
