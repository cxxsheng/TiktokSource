package X;

import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.ILoginService;
import com.ss.android.ugc.aweme.ad.log.AdAppendLogUtils;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdAppendLogService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.consumption.ConsumptionIllegalArgumentException;
import com.ss.android.ugc.aweme.consumption.JsIllegalArgumentException;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.feed.ui.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.playlet.payment.api.IPlayletChargeItemsApi;
import com.ss.android.ugc.aweme.playlet.payment.api.PlayletChargeItemsResponse;
import com.ss.android.ugc.aweme.playlet.payment.api.PlayletOrderApi;
import com.ss.android.ugc.aweme.playlet.payment.api.PlayletOrderResponse;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* renamed from: X.0uFZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1700740uFZ {
    public static C1700760uFb LIZ;
    public static C1700770uFc LIZIZ;

    public static void LIZLLL(final int i, final String str, final String str2) {
        if (AccountProxyService.get().userService().isLogin()) {
            return;
        }
        final ILoginService iLoginServiceLoginService = AccountProxyService.loginService();
        iLoginServiceLoginService.LJJJJJ(new C0VL0() { // from class: X.0VqB
            public final /* synthetic */ String LIZJ = "playlet";

            @Override // X.C0VL0
            public final void onStart() {
            }

            @Override // X.C0VL0
            public final void onComplete() {
                if (AccountProxyService.get().userService().isMe(str)) {
                    DmtToast.makeNeutralToast(ApplicationHolder.getApplication(), ApplicationHolder.getApplication().getString(R.string.__res_0x7f1167dc)).show();
                } else if (StringUtilsKt.isNonNullOrEmpty(str2) && StringUtilsKt.isNonNullOrEmpty(str)) {
                    C1700740uFZ.LJ(str2, this.LIZJ, i, null);
                }
                iLoginServiceLoginService.LJJIJIL(this);
            }
        });
        AccountProxyService.showLogin(AppMonitor.INSTANCE.getCurrentActivity(), "", "");
    }

    public static boolean LIZIZ(Aweme aweme, String str, String str2) {
        String aKVar;
        ConsumptionIllegalArgumentException consumptionIllegalArgumentException;
        boolean z;
        Video video;
        VideoUrlModel playAddr;
        Integer numValueOf = null;
        if (aweme != null && (video = aweme.getVideo()) != null && (playAddr = video.getPlayAddr()) != null) {
            aKVar = playAddr.getaK();
        } else {
            aKVar = null;
        }
        boolean z2 = true;
        if (TextUtils.isEmpty(aKVar)) {
            consumptionIllegalArgumentException = new ConsumptionIllegalArgumentException(103, "refresh failed,PlayerAccessKey=null");
            ALog.i("PlayletPaymentHelper", "checkMonitor fail 103");
            z = true;
        } else {
            consumptionIllegalArgumentException = null;
            z = false;
        }
        if (aweme != null && aweme.getSeriesPaidStatus() == 2) {
            z2 = z;
            if (z2) {
            }
            return z2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refresh failed,series_paid_status=");
        if (aweme != null) {
            numValueOf = Integer.valueOf(aweme.getSeriesPaidStatus());
        }
        sb.append(numValueOf);
        consumptionIllegalArgumentException = new ConsumptionIllegalArgumentException(102, StringBuilderCache.release(sb));
        ALog.i("PlayletPaymentHelper", "checkMonitor fail 102");
        LIZJ(str, str2, consumptionIllegalArgumentException);
        return z2;
    }

    public static void LIZJ(String str, String str2, Throwable th) {
        String str3;
        String message;
        if (TextUtils.equals(str, "playlet")) {
            str3 = "series_video_payment_process_in_feed_monitor";
        } else if (TextUtils.equals(str, "playlet_detail")) {
            str3 = "series_video_payment_process_in_detail_monitor";
        } else {
            str3 = "";
        }
        if (!TextUtils.isEmpty(str3)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("doMonitor ");
            sb.append(str3);
            sb.append("  enterFrom ");
            sb.append(str);
            sb.append("  throwable ");
            if (th != null) {
                message = th.getMessage();
            } else {
                message = null;
            }
            sb.append(message);
            sb.append(" logId ");
            sb.append(str2);
            ALog.i("PlayletPaymentHelper", StringBuilderCache.release(sb));
            C2178271A6s.LJ(str3, th, str2, str, 0, null, null, 112);
        }
    }

    public static void LJ(final String str, final String str2, final int i, final Long l) {
        if (str == null) {
            return;
        }
        final CompositeDisposable compositeDisposable = new CompositeDisposable();
        IPlayletChargeItemsApi.LIZ.getClass();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(IPlayletChargeItemsApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        ((IPlayletChargeItemsApi) objCreate).getPlayletChargeItems(str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<PlayletChargeItemsResponse>() { // from class: X.0G0Y
            @Override // io.reactivex.Observer
            public final void onComplete() {
                compositeDisposable.dispose();
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
                compositeDisposable.add(d);
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Object rawResponse;
                PlayletChargeItemsResponse playletChargeItemsResponse;
                LogPbBean logPb;
                ApiServerException apiServerException;
                Intrinsics.checkNotNullParameter(e, "e");
                DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), "视频加载失败，请稍后重试").show();
                String imprId = null;
                if ((e instanceof ApiServerException) && (apiServerException = (ApiServerException) e) != null) {
                    rawResponse = apiServerException.getRawResponse();
                } else {
                    rawResponse = null;
                }
                if ((rawResponse instanceof PlayletChargeItemsResponse) && (playletChargeItemsResponse = (PlayletChargeItemsResponse) rawResponse) != null && (logPb = playletChargeItemsResponse.getLogPb()) != null) {
                    imprId = logPb.getImprId();
                }
                C1700740uFZ.LIZJ(str2, imprId, e);
                compositeDisposable.dispose();
            }

            @Override // io.reactivex.Observer
            public final void onNext(PlayletChargeItemsResponse playletChargeItemsResponse) {
                Integer numValueOf;
                String imprId;
                String imprId2;
                Long lValueOf;
                SeriesStructV2 seriesStructV2;
                SeriesStatsStruct seriesStatsStruct;
                PlayletChargeItemsResponse t2 = playletChargeItemsResponse;
                Intrinsics.checkNotNullParameter(t2, "t");
                List<Aweme> awemes = t2.getAwemes();
                boolean z = true;
                if (awemes != null && !awemes.isEmpty()) {
                    EventBusWrapper.post(new C0G0Z(str, str2, i, t2.getAwemes(), 40));
                } else {
                    DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), "视频加载失败，请稍后重试").show();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("requestPlayletChargeItems size ");
                List<Aweme> awemes2 = t2.getAwemes();
                if (awemes2 != null) {
                    numValueOf = Integer.valueOf(awemes2.size());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(" logId ");
                LogPbBean logPb = t2.getLogPb();
                if (logPb != null) {
                    imprId = logPb.getImprId();
                } else {
                    imprId = null;
                }
                sb.append(imprId);
                ALog.i("PlayletPaymentHelper", StringBuilderCache.release(sb));
                String str3 = str2;
                List<Aweme> awemes3 = t2.getAwemes();
                int i2 = i;
                Long l2 = l;
                LogPbBean logPb2 = t2.getLogPb();
                if (logPb2 != null) {
                    imprId2 = logPb2.getImprId();
                } else {
                    imprId2 = null;
                }
                if (l2 != null) {
                    if (awemes3 != null && awemes3.isEmpty()) {
                        return;
                    }
                    if (i2 != 1) {
                        if (i2 == 2) {
                            Intrinsics.checkNotNull(awemes3);
                            for (Aweme aweme : awemes3) {
                                if (aweme != null && (seriesStructV2 = aweme.seriesInfo) != null && (seriesStatsStruct = seriesStructV2.stats) != null) {
                                    lValueOf = Long.valueOf(seriesStatsStruct.currentEpisode);
                                } else {
                                    lValueOf = null;
                                }
                                if (Intrinsics.areEqual(lValueOf, l2) && C1700740uFZ.LIZIZ(aweme, str3, imprId2)) {
                                    z = false;
                                }
                            }
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("doCustomMonitor success = ");
                        sb2.append(str3);
                        ALog.i("PlayletPaymentHelper", StringBuilderCache.release(sb2));
                        C1700740uFZ.LIZJ(str3, imprId2, null);
                    }
                    Intrinsics.checkNotNull(awemes3);
                    Iterator<T> it = awemes3.iterator();
                    while (it.hasNext()) {
                        if (C1700740uFZ.LIZIZ((Aweme) it.next(), str3, imprId2)) {
                            z = false;
                        }
                    }
                    if (!z) {
                        return;
                    }
                    StringBuilder sb22 = StringBuilderCache.get();
                    sb22.append("doCustomMonitor success = ");
                    sb22.append(str3);
                    ALog.i("PlayletPaymentHelper", StringBuilderCache.release(sb22));
                    C1700740uFZ.LIZJ(str3, imprId2, null);
                }
            }
        });
    }

    public static void LIZ(Integer num, String str, String str2, String str3, JSONObject jSONObject) {
        String str4;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("button_type", num);
        eventMapBuilderNewBuilder.appendParam("enter_from", "playlet");
        eventMapBuilderNewBuilder.appendParam("previous_page", str);
        eventMapBuilderNewBuilder.appendParam("playlet_id", str2);
        eventMapBuilderNewBuilder.appendParam("group_id", str3);
        IAdAppendLogService iAdAppendLogServiceLJIIIIZZ = AdAppendLogUtils.LJIIIIZZ();
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        iAdAppendLogServiceLJIIIIZZ.LJ(eventMapBuilderNewBuilder, jSONObject);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("buy_button_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.playlet.payment.api.PlayletPaymentHelper", "com.ss.android.ugc.aweme.playlet.payment.api.PlayletPaymentHelper", "buyButtonClick", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
        IFeedRawAdLogService iFeedRawAdLogServiceLJLLI = FeedRawAdLogServiceImpl.LJLLI();
        if (num != null && num.intValue() == 2) {
            str4 = "single_set";
        } else {
            str4 = "all_set";
        }
        iFeedRawAdLogServiceLJLLI.LJJIJIIJI("otherclick", str4, "", jSONObject);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJFF(final String str, final Long l, String str2, long j, final int i, final JSONObject jSONObject) {
        long jLongValue;
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        if (!NetworkUtils.isNetworkAvailable(appContextManager.getApplicationContext())) {
            DmtToast.makeNeutralToast(appContextManager.getApplicationContext(), appContextManager.getApplicationContext().getResources().getString(R.string.network_unavailable), 0).show();
            return;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        T t2 = 0;
        if (currentActivity != null) {
            DoubleBallLoadingDialog.Companion.getClass();
            DoubleBallLoadingDialog doubleBallLoadingDialog = new DoubleBallLoadingDialog(currentActivity);
            C1345490l0a.LIZ(currentActivity, doubleBallLoadingDialog, false);
            doubleBallLoadingDialog.setMessage(null);
            doubleBallLoadingDialog.setBackgroundEmpty();
            t2 = doubleBallLoadingDialog;
        }
        objectRef.element = t2;
        final CompositeDisposable compositeDisposable = new CompositeDisposable();
        PlayletOrderApi.LIZ.getClass();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(PlayletOrderApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        PlayletOrderApi playletOrderApi = (PlayletOrderApi) objCreate;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        playletOrderApi.playletOrderCreate(str, i, jLongValue, str2, j).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<PlayletOrderResponse>() { // from class: X.0uFa
            public final /* synthetic */ String e = "playlet";

            @Override // io.reactivex.Observer
            public final void onComplete() {
                compositeDisposable.dispose();
                DoubleBallLoadingDialog doubleBallLoadingDialog2 = objectRef.element;
                if (doubleBallLoadingDialog2 != null) {
                    doubleBallLoadingDialog2.dismiss();
                }
                objectRef.element = null;
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
                compositeDisposable.add(d);
            }

            /* JADX WARN: Removed duplicated region for block: B:22:0x0078  */
            @Override // io.reactivex.Observer
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onError(java.lang.Throwable r7) {
                /*
                    r6 = this;
                    java.lang.String r0 = "e"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    boolean r0 = r7 instanceof com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException
                    r4 = 0
                    if (r0 == 0) goto L78
                    r5 = r7
                    com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException r5 = (com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException) r5
                    java.lang.String r2 = r5.getErrorMsg()
                    if (r2 == 0) goto L34
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "order error msg: "
                    r1.append(r0)
                    r1.append(r2)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.String r0 = "PlayletPaymentHelper"
                    com.ss.android.agilelogger.ALog.i(r0, r1)
                    android.app.Application r1 = com.bytedance.ies.ugc.appcontext.ApplicationHolder.getApplication()
                    r0 = 0
                    com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNeutralToast(r1, r2, r0)
                    r0.show()
                L34:
                    int r1 = r5.getErrorCode()
                    r0 = 700005(0xaae65, float:9.80916E-40)
                    if (r1 != r0) goto L48
                    java.lang.String r3 = r3
                    java.lang.String r2 = r6.e
                    int r1 = r4
                    java.lang.Long r0 = r5
                    X.C1700740uFZ.LJ(r3, r2, r1, r0)
                L48:
                    java.lang.Object r1 = r5.getRawResponse()
                    boolean r0 = r1 instanceof com.ss.android.ugc.aweme.playlet.payment.api.PlayletOrderResponse
                    if (r0 == 0) goto L78
                    com.ss.android.ugc.aweme.playlet.payment.api.PlayletOrderResponse r1 = (com.ss.android.ugc.aweme.playlet.payment.api.PlayletOrderResponse) r1
                    if (r1 == 0) goto L78
                    com.ss.android.ugc.aweme.feed.model.LogPbBean r0 = r1.getLogPb()
                    if (r0 == 0) goto L78
                    java.lang.String r1 = r0.getImprId()
                L5e:
                    java.lang.String r0 = r6.e
                    X.C1700740uFZ.LIZJ(r0, r1, r7)
                    io.reactivex.disposables.CompositeDisposable r0 = r2
                    r0.dispose()
                    kotlin.jvm.internal.Ref$ObjectRef<com.ss.android.ugc.aweme.feed.ui.DoubleBallLoadingDialog> r0 = r7
                    T r0 = r0.element
                    android.app.Dialog r0 = (android.app.Dialog) r0
                    if (r0 == 0) goto L73
                    r0.dismiss()
                L73:
                    kotlin.jvm.internal.Ref$ObjectRef<com.ss.android.ugc.aweme.feed.ui.DoubleBallLoadingDialog> r0 = r7
                    r0.element = r4
                    return
                L78:
                    r1 = r4
                    goto L5e
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1700750uFa.onError(java.lang.Throwable):void");
            }

            /* JADX WARN: Type inference failed for: r0v15, types: [X.0uFc, com.bytedance.ies.xbridge.event.JsEventSubscriber, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r3v0, types: [X.0uFb, com.bytedance.ies.xbridge.event.JsEventSubscriber, java.lang.Object] */
            @Override // io.reactivex.Observer
            public final void onNext(PlayletOrderResponse playletOrderResponse) {
                PlayletOrderResponse t3 = playletOrderResponse;
                Intrinsics.checkNotNullParameter(t3, "t");
                if (!TextUtils.isEmpty(t3.getCjCashierParam())) {
                    String str3 = str;
                    int i2 = i;
                    Long l2 = l;
                    String str4 = this.e;
                    JSONObject jSONObject2 = jSONObject;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("orderSuccess: ");
                    sb.append(str3);
                    ALog.i("PlayletPaymentHelper", StringBuilderCache.release(sb));
                    String cjCashierParam = t3.getCjCashierParam();
                    String string = "";
                    if (cjCashierParam == null) {
                        cjCashierParam = "";
                    }
                    if (cjCashierParam.length() != 0) {
                        String stringValue = SettingsManager.getInstance().getStringValue("series_payment_popup_boarder_url", "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Fmono%2Flynx%2Fwebcast_native_lynx_wallet_douyin%2Fpages%2Frecharge%2Fcoinpay%2Ftemplate.js&enable_lynx_bg=0&gravity=bottom&show_dim=1&height=7500&type=popup");
                        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
                        C281320Atb c281320AtbLIZ = C281310Ata.LIZ(stringValue);
                        String cjCashierParam2 = t3.getCjCashierParam();
                        if (cjCashierParam2 != null) {
                            string = cjCashierParam2;
                        }
                        c281320AtbLIZ.LIZJ("order_info", string);
                        string = c281320AtbLIZ.LIZLLL().toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    }
                    if (string.length() > 0) {
                        SmartRouter.buildRoute(AppContextManager.INSTANCE.getApplicationContext(), string).open();
                        C1700760uFb c1700760uFb = C1700740uFZ.LIZ;
                        if (c1700760uFb != null) {
                            Intrinsics.checkNotNull(c1700760uFb);
                            EventCenter.unregisterJsEventSubscriber("waitDouPayStatus", c1700760uFb);
                            C1700740uFZ.LIZ = null;
                        }
                        ?? r3 = new JsEventSubscriber(str3, jSONObject2, l2, i2, str4) { // from class: X.0uFb
                            public final String a;
                            public final int b;
                            public final Long c;
                            public final String d;
                            public final JSONObject e;

                            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
                            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                                XReadableMap params = jsEvent.getParams();
                                if (params != null) {
                                    int iIntValue = Integer.valueOf(params.getInt("pay_code")).intValue();
                                    if (iIntValue != 2 && iIntValue != 6) {
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("pay_code = ");
                                        sb2.append(iIntValue);
                                        ALog.i("PlayletPaymentHelper", StringBuilderCache.release(sb2));
                                        C1700740uFZ.LIZJ(this.d, null, new JsIllegalArgumentException(iIntValue, ""));
                                    } else {
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("pay_code = ");
                                        sb3.append(iIntValue);
                                        ALog.i("PlayletPaymentHelper", StringBuilderCache.release(sb3));
                                        C1700740uFZ.LJ(this.a, this.d, this.b, this.c);
                                        if (iIntValue == 2) {
                                            Integer numValueOf = Integer.valueOf(this.b);
                                            String str5 = this.d;
                                            String str6 = this.a;
                                            JSONObject jSONObject3 = this.e;
                                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                            eventMapBuilderNewBuilder.appendParam("button_type", numValueOf);
                                            eventMapBuilderNewBuilder.appendParam("enter_from", str5);
                                            eventMapBuilderNewBuilder.appendParam("playlet_id", str6);
                                            IAdAppendLogService iAdAppendLogServiceLJIIIIZZ = AdAppendLogUtils.LJIIIIZZ();
                                            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                                            iAdAppendLogServiceLJIIIIZZ.LJ(eventMapBuilderNewBuilder, jSONObject3);
                                            TrackerAttributionWrapper.mobClickHelperOnEventV3("contentpay_balance_pay_success", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.playlet.payment.api.PlayletPaymentHelper", "com.ss.android.ugc.aweme.playlet.payment.api.PlayletPaymentHelper", "sendPaySuccessEvent", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
                                            FeedRawAdLogServiceImpl.LJLLI().LJJIJIIJI("pay_success", "", "", jSONObject3);
                                        }
                                    }
                                }
                                C1700760uFb c1700760uFb2 = C1700740uFZ.LIZ;
                                if (c1700760uFb2 != null) {
                                    Intrinsics.checkNotNull(c1700760uFb2);
                                    EventCenter.unregisterJsEventSubscriber("waitDouPayStatus", c1700760uFb2);
                                    C1700740uFZ.LIZ = null;
                                }
                            }

                            {
                                Intrinsics.checkNotNullParameter(str3, "seriesId");
                                this.a = str3;
                                this.b = i2;
                                this.c = l2;
                                this.d = str4;
                                this.e = jSONObject2;
                            }
                        };
                        C1700740uFZ.LIZ = r3;
                        Intrinsics.checkNotNull(r3);
                        EventCenter.registerJsEventSubscriber("waitDouPayStatus", r3);
                        C1700770uFc c1700770uFc = C1700740uFZ.LIZIZ;
                        if (c1700770uFc != null) {
                            Intrinsics.checkNotNull(c1700770uFc);
                            EventCenter.unregisterJsEventSubscriber("coin_counter_pay_action", c1700770uFc);
                            C1700740uFZ.LIZIZ = null;
                        }
                        ?? r0 = new JsEventSubscriber(str3, i2, str4, jSONObject2) { // from class: X.0uFc
                            public final String a;
                            public final int b;
                            public final String c;
                            public final JSONObject d;

                            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
                            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                                String string2;
                                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                                XReadableMap params = jsEvent.getParams();
                                if (params != null && (string2 = params.getString("event_name")) != null && Intrinsics.areEqual(string2, "livesdk_recharge_show")) {
                                    Integer numValueOf = Integer.valueOf(this.b);
                                    String str5 = this.c;
                                    String str6 = this.a;
                                    JSONObject jSONObject3 = this.d;
                                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                    eventMapBuilderNewBuilder.appendParam("button_type", numValueOf);
                                    eventMapBuilderNewBuilder.appendParam("enter_from", str5);
                                    eventMapBuilderNewBuilder.appendParam("playlet_id", str6);
                                    IAdAppendLogService iAdAppendLogServiceLJIIIIZZ = AdAppendLogUtils.LJIIIIZZ();
                                    Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                                    iAdAppendLogServiceLJIIIIZZ.LJ(eventMapBuilderNewBuilder, jSONObject3);
                                    TrackerAttributionWrapper.mobClickHelperOnEventV3("contentrecharge_recharge_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.playlet.payment.api.PlayletPaymentHelper", "com.ss.android.ugc.aweme.playlet.payment.api.PlayletPaymentHelper", "sendCashierShowEvent", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
                                    FeedRawAdLogServiceImpl.LJLLI().LJJIJIIJI("othershow", "cashier", "", jSONObject3);
                                }
                                C1700770uFc c1700770uFc2 = C1700740uFZ.LIZIZ;
                                if (c1700770uFc2 != null) {
                                    Intrinsics.checkNotNull(c1700770uFc2);
                                    EventCenter.unregisterJsEventSubscriber("coin_counter_pay_action", c1700770uFc2);
                                    C1700740uFZ.LIZIZ = null;
                                }
                            }

                            {
                                Intrinsics.checkNotNullParameter(str3, "seriesId");
                                this.a = str3;
                                this.b = i2;
                                this.c = str4;
                                this.d = jSONObject2;
                            }
                        };
                        C1700740uFZ.LIZIZ = r0;
                        Intrinsics.checkNotNull(r0);
                        EventCenter.registerJsEventSubscriber("coin_counter_pay_action", r0);
                        return;
                    }
                    return;
                }
                ALog.i("PlayletPaymentHelper", "sendOrderRequest response empty");
            }
        });
    }
}
