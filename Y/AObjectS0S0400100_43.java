package Y;

import X.C0QEL;
import X.C0QEM;
import X.C1442730nXQ;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C1639270seQ;
import X.C20943016qf;
import X.C20952616sD;
import X.C20961716tg;
import X.C20986916xk;
import X.C21065917Pa;
import X.C21078917Ua;
import X.C21160317kc;
import X.C21163017l3;
import X.C21166417lb;
import X.C21170417mF;
import X.C21170517mG;
import X.C21173317mi;
import X.C21198317qk;
import X.C945080aal;
import X.InterfaceC1645410soK;
import X.InterfaceC20961616tf;
import X.InterfaceC21148917im;
import X.InterfaceC21185817oj;
import Y.ACListenerS210S0000000_43;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.recharge.exchange.trace.ExchangeTraceBusinessScene;
import com.bytedance.android.live.recharge.exchange.trace.ExchangeTraceKey;
import com.bytedance.android.live.recharge.exchange.trace.ExchangeTraceScene;
import com.bytedance.android.live.recharge.order.Order;
import com.bytedance.android.live.recharge.platform.core.config.RechargeConfigKey;
import com.bytedance.android.live.recharge.trace.ExchangeTraceEvent;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.link.model.ILinkInviteResult;
import com.bytedance.android.livesdk.link.model.bridge.ILinkInviteResultBridge;
import com.bytedance.android.livesdk.utils.LiveCoinConfigUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public class AObjectS0S0400100_43 implements Function1 {
    public final int $t;
    public long j4;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$1(AObjectS0S0400100_43 aObjectS0S0400100_43, Object obj) {
        ApiException apiException;
        Disposable disposable = (Disposable) aObjectS0S0400100_43.l0;
        Function1 function1 = (Function1) aObjectS0S0400100_43.l1;
        C20986916xk c20986916xk = (C20986916xk) aObjectS0S0400100_43.l2;
        C20961716tg c20961716tg = (C20961716tg) aObjectS0S0400100_43.l3;
        long j = aObjectS0S0400100_43.j4;
        Throwable th = (Throwable) obj;
        if (!disposable.isDisposed() && function1 != null) {
            function1.invoke(c20986916xk);
        }
        c20961716tg.LJII.LJIJI(c20986916xk.LIZ, "linkmic/invite/", th, System.currentTimeMillis() - j, new AObjectS134S0000000_43(5));
        if (!(th instanceof ApiServerException) || (apiException = (ApiException) th) == null || apiException.getErrorCode() != 31012) {
            Context contextLJI = C1621630sBy.LJI();
            Intrinsics.checkNotNullExpressionValue(contextLJI, "getContext(...)");
            C1442730nXQ.LIZ(contextLJI, th);
        }
        InterfaceC20961616tf interfaceC20961616tf = c20961716tg.LIZIZ;
        if (interfaceC20961616tf != null) {
            interfaceC20961616tf.S(c20986916xk, th, j);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$0(AObjectS0S0400100_43 aObjectS0S0400100_43, Object obj) {
        ILinkInviteResultBridge iLinkInviteResultBridge;
        ILinkInviteResult iLinkInviteResult;
        long jLIZJ;
        String strLIZ;
        IBaseUser owner;
        Disposable disposable = (Disposable) aObjectS0S0400100_43.l0;
        Function1 function1 = (Function1) aObjectS0S0400100_43.l1;
        C20986916xk params = (C20986916xk) aObjectS0S0400100_43.l2;
        C20961716tg c20961716tg = (C20961716tg) aObjectS0S0400100_43.l3;
        long j = aObjectS0S0400100_43.j4;
        ExtraResponse extraResponse = (ExtraResponse) obj;
        if (extraResponse != null && (iLinkInviteResultBridge = (ILinkInviteResultBridge) extraResponse.LIZJ) != null && (iLinkInviteResult = (ILinkInviteResult) iLinkInviteResultBridge.castTo(ILinkInviteResult.class)) != null) {
            if (!disposable.isDisposed() && function1 != null) {
                function1.invoke(params);
            }
            C0QEM c0qem = C0QEM.LIZ;
            c0qem.getClass();
            if (((Boolean) C0QEM.LIZLLL.getValue(c0qem, C0QEM.LIZIZ[1])).booleanValue() && iLinkInviteResult.getInviteeRoom() != null) {
                params.LJII = iLinkInviteResult.getInviteeRoom();
            }
            InterfaceC20961616tf interfaceC20961616tf = c20961716tg.LIZIZ;
            if (interfaceC20961616tf != null) {
                interfaceC20961616tf.c0(params, j, iLinkInviteResult);
            }
            C20943016qf c20943016qf = c20961716tg.LJII;
            int i = extraResponse.LIZ;
            c20943016qf.getClass();
            Intrinsics.checkNotNullParameter(params, "params");
            c20943016qf.LJIL(C20952616sD.LIZ(params.LIZ, params.LJIIIIZZ), "linkmic/invite/", System.currentTimeMillis() - j, i, new AObjectS179S0300000_43(c20943016qf, params, iLinkInviteResult, j, 0));
            if (iLinkInviteResult.getWaitSec() > 0) {
                jLIZJ = iLinkInviteResult.getWaitSec() + C0QEL.LIZ.LIZ().LIZLLL();
            } else {
                jLIZJ = C0QEL.LIZ.LIZ().LIZJ();
            }
            Observable<Long> observableTimer = Observable.timer(jLIZJ, TimeUnit.SECONDS);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Disposable disposableSubscribe = observableTimer.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS204S0200000_43(c20961716tg, params, 1), 7));
            c20961716tg.LJ.add(disposableSubscribe);
            IRoom iRoom = params.LJII;
            if ((iRoom != null && (owner = iRoom.getOwner()) != null && (strLIZ = C1639270seQ.LIZ(owner)) != null) || (strLIZ = params.LJFF) != null) {
                c20961716tg.LJFF.put(strLIZ, disposableSubscribe);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object invoke$3(Y.AObjectS0S0400100_43 r15, java.lang.Object r16) throws org.json.JSONException {
        /*
            r0 = r15
            r10 = r16
            java.lang.Object r5 = r0.l0
            com.bytedance.android.live.revlink.impl.mergepk.pkbase.launcher.PkAnchorLauncher r5 = (com.bytedance.android.live.revlink.impl.mergepk.pkbase.launcher.PkAnchorLauncher) r5
            java.lang.Object r4 = r0.l1
            kotlin.jvm.internal.Ref$ObjectRef r4 = (kotlin.jvm.internal.Ref.ObjectRef) r4
            java.lang.Object r8 = r0.l2
            X.16oJ r8 = (X.C20928416oJ) r8
            long r2 = r0.j4
            java.lang.Object r1 = r0.l3
            X.16oH r1 = (X.InterfaceC20928216oH) r1
            java.lang.Throwable r10 = (java.lang.Throwable) r10
            r0 = 0
            r5.LJIIJ = r0
            androidx.lifecycle.MutableLiveData<X.16oP> r6 = r5.LJIILL
            X.16oR r0 = X.C20929216oR.LIZ
            r6.setValue(r0)
            boolean r0 = r10 instanceof com.bytedance.android.live.base.exception.ApiServerException
            if (r0 == 0) goto La0
            r9 = r10
            com.bytedance.android.live.base.exception.ApiServerException r9 = (com.bytedance.android.live.base.exception.ApiServerException) r9
            java.lang.String r0 = r9.getErrorMsg()
            if (r0 == 0) goto La0
            int r0 = r0.length()
            if (r0 == 0) goto La0
            java.lang.String r0 = r9.getErrorMsg()
            java.lang.String r7 = ""
            if (r0 != 0) goto L3d
            r0 = r7
        L3d:
            X.C1442730nXQ.LIZJ(r0, r10)
            T r6 = r4.element
            java.util.Map r6 = (java.util.Map) r6
            if (r6 == 0) goto L52
            java.lang.String r0 = r9.getErrorMsg()
            if (r0 == 0) goto L4d
            r7 = r0
        L4d:
            java.lang.String r0 = "reason"
            r6.put(r0, r7)
        L52:
            X.16o5 r6 = r5.LJIILLIIL()
            if (r6 == 0) goto L9e
            long r11 = X.C20867316eS.LIZ(r2)
            kotlin.jvm.functions.Function0<java.lang.Integer> r0 = r5.LIZ
            java.lang.Object r0 = r0.invoke()
            java.lang.Number r0 = (java.lang.Number) r0
            int r14 = r0.intValue()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r10)
            java.lang.String r0 = "bizInviteParams"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "throwable"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.util.HashMap r15 = new java.util.HashMap
            r15.<init>()
            X.C20927016o5.LIZIZ(r15, r8)
            X.16nh r8 = r6.LIZLLL()
            if (r8 == 0) goto L9e
            java.lang.String r9 = "linkmic/biz/invite"
            r13 = 0
            r16 = 8
            r0 = r10
            X.C20924616nh.LJIIZILJ(r8, r9, r10, r11, r13, r14, r15, r16)
        L8c:
            if (r1 == 0) goto L91
            r1.onFailed(r0)
        L91:
            T r2 = r4.element
            java.util.Map r2 = (java.util.Map) r2
            r1 = 0
            java.lang.String r0 = "livesdk_connection_invite_fail"
            r5.LJIL(r1, r0, r2)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L9e:
            r0 = r10
            goto L8c
        La0:
            X.C1442730nXQ.LIZLLL(r10)
            goto L52
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS0S0400100_43.invoke$3(Y.AObjectS0S0400100_43, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [X.05Pm] */
    public static final Object invoke$2(AObjectS0S0400100_43 aObjectS0S0400100_43, Object obj) {
        long availableDiamonds;
        C21170417mF c21170417mF;
        InterfaceC21148917im interfaceC21148917imRechargeCenter;
        InterfaceC21148917im interfaceC21148917imRechargeCenter2;
        InterfaceC21148917im interfaceC21148917imRechargeCenter3;
        InterfaceC21148917im interfaceC21148917imRechargeCenter4;
        InterfaceC21148917im interfaceC21148917imRechargeCenter5;
        InterfaceC21148917im interfaceC21148917imRechargeCenter6;
        Order order = (Order) aObjectS0S0400100_43.l0;
        int i = C21173317mi.LIZ[((Order.State) order.getState().LIZIZ).ordinal()];
        if (i != 1) {
            if (i == 2) {
                MutableLiveData<C21170417mF> mutableLiveData = ((C21166417lb) aObjectS0S0400100_43.l1).a;
                Object result = order.getResult();
                Intrinsics.checkNotNull(result, "null cannot be cast to non-null type kotlin.Throwable");
                mutableLiveData.setValue(new C21170417mF(6, (Throwable) result, null, null, 0L, null, 124));
                IRechargeService iRechargeService = (IRechargeService) ServiceManager.getService(IRechargeService.class);
                if (iRechargeService != null && (interfaceC21148917imRechargeCenter6 = iRechargeService.rechargeCenter()) != null) {
                    interfaceC21148917imRechargeCenter6.sync("exchange");
                }
                IRechargeService iRechargeService2 = (IRechargeService) ServiceManager.getService(IRechargeService.class);
                if (iRechargeService2 != null && (interfaceC21148917imRechargeCenter5 = iRechargeService2.rechargeCenter()) != null) {
                    interfaceC21148917imRechargeCenter5.syncExchangeInfo();
                }
                InterfaceC21185817oj interfaceC21185817oj = (InterfaceC21185817oj) aObjectS0S0400100_43.l2;
                if (interfaceC21185817oj != null) {
                    Object result2 = order.getResult();
                    Intrinsics.checkNotNull(result2, "null cannot be cast to non-null type kotlin.Throwable");
                    interfaceC21185817oj.LIZ((Throwable) result2);
                }
            }
        } else {
            C21166417lb c21166417lb = (C21166417lb) aObjectS0S0400100_43.l1;
            long j = aObjectS0S0400100_43.j4;
            c21166417lb.getClass();
            IRechargeService iRechargeService3 = (IRechargeService) ServiceManager.getService(IRechargeService.class);
            if (iRechargeService3 != null && (interfaceC21148917imRechargeCenter4 = iRechargeService3.rechargeCenter()) != null) {
                availableDiamonds = interfaceC21148917imRechargeCenter4.getAvailableDiamonds();
            } else {
                availableDiamonds = 0;
            }
            long j2 = availableDiamonds + j;
            IRechargeService iRechargeService4 = (IRechargeService) ServiceManager.getService(IRechargeService.class);
            if (iRechargeService4 != null && (interfaceC21148917imRechargeCenter3 = iRechargeService4.rechargeCenter()) != null) {
                interfaceC21148917imRechargeCenter3.setAvailableDiamonds(j2);
            }
            IRechargeService iRechargeService5 = (IRechargeService) ServiceManager.getService(IRechargeService.class);
            if (iRechargeService5 != null && (interfaceC21148917imRechargeCenter2 = iRechargeService5.rechargeCenter()) != null) {
                interfaceC21148917imRechargeCenter2.sync("exchange");
            }
            IRechargeService iRechargeService6 = (IRechargeService) ServiceManager.getService(IRechargeService.class);
            if (iRechargeService6 != null && (interfaceC21148917imRechargeCenter = iRechargeService6.rechargeCenter()) != null) {
                interfaceC21148917imRechargeCenter.syncExchangeInfo();
            }
            if (((Boolean) C21160317kc.LJIIIIZZ(C21163017l3.LIZIZ()).LJJLIIIJLLLLLLLZ(RechargeConfigKey.KEY_CASH_EXCHANGE_REBATE, Boolean.FALSE)).booleanValue()) {
                Object result3 = order.getResult();
                Intrinsics.checkNotNull(result3, "null cannot be cast to non-null type com.bytedance.android.live.recharge.platform.service.IExchangeService.ExchangeResult");
                Integer numValueOf = Integer.valueOf(((C21170517mG) result3).LJ);
                Object result4 = order.getResult();
                Intrinsics.checkNotNull(result4, "null cannot be cast to non-null type com.bytedance.android.live.recharge.platform.service.IExchangeService.ExchangeResult");
                c21170417mF = new C21170417mF(5, null, numValueOf, ((C21170517mG) result4).LJFF, aObjectS0S0400100_43.j4, (InterfaceC21185817oj) aObjectS0S0400100_43.l2, 32);
            } else {
                c21170417mF = new C21170417mF(5, null, null, null, 0L, null, 124);
            }
            ((C21166417lb) aObjectS0S0400100_43.l1).a.setValue(c21170417mF);
            ((C21078917Ua) aObjectS0S0400100_43.l3).LIZ("buyDiamondByExchange auto");
            C21166417lb c21166417lb2 = (C21166417lb) aObjectS0S0400100_43.l1;
            Integer num = c21170417mF.LIZJ;
            String str = c21170417mF.LIZLLL;
            c21166417lb2.getClass();
            if (str != null && str.length() != 0) {
                C21198317qk.LIZIZ(str, 0);
            } else if (num != null && num.intValue() != 0) {
                final int iIntValue = num.intValue();
                final Integer numValueOf2 = Integer.valueOf(((IRechargeService) ServiceManager.LJIIJ(IRechargeService.class)).rechargeCenter().getExchangeInfo().getRebateLimit());
                final Integer numValueOf3 = Integer.valueOf(((IRechargeService) ServiceManager.LJIIJ(IRechargeService.class)).rechargeCenter().getExchangeInfo().getGiftAmount());
                final Context contextLJI = C1621630sBy.LJI();
                C21198317qk.LIZJ(new LinearLayout(iIntValue, numValueOf2, numValueOf3, contextLJI) { // from class: X.05Pm
                    public final int a;
                    public final Integer b;
                    public final Integer c;
                    public final View d;

                    public final View getView() {
                        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.d, R.id.vhy)).setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119288, String.valueOf(this.a)));
                        Integer num2 = this.c;
                        if (num2 != null && num2.intValue() != 0 && this.b != null) {
                            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.d, R.id.vhx)).setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119287, Integer.valueOf((this.a / this.c.intValue()) * this.b.intValue()), LiveCoinConfigUtils.INSTANCE.getCurrency()));
                        } else {
                            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.d, R.id.vhx)).setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119287, "--", LiveCoinConfigUtils.INSTANCE.getCurrency()));
                        }
                        View rebateToast = this.d;
                        Intrinsics.checkNotNullExpressionValue(rebateToast, "rebateToast");
                        return rebateToast;
                    }

                    @Override // android.view.View
                    public final boolean onTouchEvent(MotionEvent motionEvent) {
                        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                        if (boolValueOf != null) {
                            boolean zBooleanValue = boolValueOf.booleanValue();
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    v2.LIZJ(zBooleanValue, motionEvent, this);
                                    return zBooleanValue;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.l.rec5.exc4.v.RebateToastView", "com_bytedance_android_live_recharge_exchange_view_RebateToastView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }

                    {
                        super(contextLJI, null, 0);
                        this.a = iIntValue;
                        this.b = numValueOf2;
                        this.c = numValueOf3;
                        this.d = LayoutInflater.from(contextLJI).inflate(R.layout.__res_0x7f0d41a7, (ViewGroup) null);
                    }
                }.getView());
            }
            final C21166417lb c21166417lb3 = (C21166417lb) aObjectS0S0400100_43.l1;
            InterfaceC21185817oj interfaceC21185817oj2 = (InterfaceC21185817oj) aObjectS0S0400100_43.l2;
            c21166417lb3.getClass();
            C21065917Pa.LIZ(ExchangeTraceEvent.DIAMOND_AUTO_EXCHANGE.getEventType(), "exchange_success", new AObjectS134S0000000_43(65));
            if (interfaceC21185817oj2 != null) {
                interfaceC21185817oj2.LIZLLL(new InterfaceC1645410soK() { // from class: X.17lY
                    @Override // X.InterfaceC1645410soK
                    public final void LIZ(final long j3) {
                        String str2;
                        boolean z;
                        C21166417lb c21166417lb4 = c21166417lb3;
                        c21166417lb4.getClass();
                        ExchangeTraceKey exchangeTraceKey = ExchangeTraceKey.KEY_IS_COMBINE_EXCHANGE;
                        if (C21167617ln.LIZLLL()) {
                            str2 = ProfileManager.VERSION;
                        } else {
                            str2 = "0";
                        }
                        C17Q6.LIZIZ(exchangeTraceKey, str2);
                        C17Q6.LIZIZ(ExchangeTraceKey.KEY_GOLD_COUNT, String.valueOf(c21166417lb4.d));
                        C17Q6.LIZIZ(ExchangeTraceKey.KEY_CASH_COUNT, String.valueOf(c21166417lb4.c));
                        C17Q6.LIZIZ(ExchangeTraceKey.KEY_DIAMOND_COUNT, String.valueOf(c21166417lb4.e));
                        C17Q6.LIZIZ(ExchangeTraceKey.KEY_BUSINESS_SCENE, String.valueOf(ExchangeTraceBusinessScene.EXCHANGE_BUSINESS_SCENE_DIAMOND.getValue()));
                        C17Q6.LIZIZ(ExchangeTraceKey.KEY_EXCHANGE_SCENE, String.valueOf(ExchangeTraceScene.EXCHANGE_SCENE_EXCHANGE_DIALOG.getValue()));
                        C17Q6.LIZIZ(ExchangeTraceKey.KEY_GIFT_ID, String.valueOf(j3));
                        C17Q6.LIZ();
                        c21166417lb4.c = 0;
                        c21166417lb4.d = 0;
                        c21166417lb4.e = 0L;
                        C21065917Pa.LIZ(ExchangeTraceEvent.DIAMOND_AUTO_EXCHANGE.getEventType(), "send_gift_success", new Function1() { // from class: X.0Ucx
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) throws JSONException {
                                long j4 = j3;
                                JSONObject extra = (JSONObject) obj2;
                                Intrinsics.checkNotNullParameter(extra, "extra");
                                extra.put("gift_id", j4);
                                return Unit.INSTANCE;
                            }
                        });
                        if (C21146617iP.LIZ() == 2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z && C17N2.LIZJ() <= 2) {
                            C17N2.LJI.setValue(null, C17N2.LIZ[5], Integer.valueOf(C17N2.LIZJ() + 1));
                        }
                        if (C17N2.LIZJ() == 2 && C21146617iP.LIZ() == 2) {
                            c21166417lb3.getClass();
                            Activity currentActivity = ((InterfaceC20992016yZ) C658270Pl8.LIZ(InterfaceC20992016yZ.class)).getCurrentActivity();
                            if (currentActivity != null) {
                                C1456850nuC c1456850nuC = new C1456850nuC(currentActivity, 2);
                                c1456850nuC.LIZ.LIZJ = R.layout.__res_0x7f0d3938;
                                c1456850nuC.LJI(R.string.__res_0x7f119d52);
                                String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119a8c);
                                C1456860nuD c1456860nuD = c1456850nuC.LIZ;
                                c1456860nuD.LJI = strLJJIII;
                                c1456860nuD.LJII = 17;
                                c1456860nuD.LJIJJ = false;
                                c1456850nuC.LIZLLL(C1621630sBy.LJJIII(R.string.__res_0x7f119222), new ACListenerS210S0000000_43(7));
                                c1456850nuC.LJFF(C1621630sBy.LJJIII(R.string.__res_0x7f11a81d), new ACListenerS210S0000000_43(8));
                                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(c1456850nuC.LIZ());
                                C1148780ftJ.LIZLLL("livesdk_auto_exchange_show", null, IRoom.class, C274780Aj3.class, C1148810ftM.class);
                            }
                        }
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    public AObjectS0S0400100_43(Object obj, Object obj2, long j, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.j4 = j;
        this.l2 = obj3;
        this.l3 = obj4;
    }
}
