package com.bytedance.android.live.broadcastgame.opengame.openapi;

import X.C0ACE;
import X.C0E5W;
import X.C1295704vQ;
import X.C1431040nEZ;
import X.C1431050nEa;
import X.C1458540nwv;
import X.C1462550o3O;
import X.C1465310o7q;
import X.C1474650oMu;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C1951107dq;
import X.C21155217jn;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C945080aal;
import X.InterfaceC21151517jC;
import Y.ACListenerS554S0100000_30;
import Y.AConsumerS117S0100000_30;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.broadcastgame.opengame.network.AudienceGameNetApi;
import com.bytedance.android.live.broadcastgame.opengame.network.LiveOpenGameClient;
import com.bytedance.android.live.broadcastgame.opengame.openapi.PayMethod;
import com.bytedance.android.live.broadcastgame.opengame.runtime.BootInfoService;
import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import com.bytedance.android.live.broadcastgame.opengame.service.OpenPlatformMonitorService;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.recharge.IRechargeServiceExternal;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.Mob;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.utils.LiveCoinConfigUtils;
import com.bytedance.android.livesdk.utils.ProgressDialogUtil;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdk.widget.LiveLoadingDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS14S0101100_30;
import kotlin.jvm.internal.ALambdaS24S1100100_30;
import kotlin.jvm.internal.ALambdaS555S0200000_30;
import kotlin.jvm.internal.ALambdaS7S2100100_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class PayMethod extends BaseOpenMethod<JSONObject> {
    public static final /* synthetic */ int o = 0;
    public final C1474650oMu h;
    public final DataCenter i;
    public final List<Integer> j;
    public String k;
    public Context l;

    /* renamed from: m, reason: collision with root package name */
    public LiveLoadingDialog f5718m;
    public volatile boolean n;

    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
    public final String getMethodName() {
        return "payDiamonds";
    }

    public final void LJIJI() {
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS861S0100000_30(this, 362));
    }

    public final void LJJIFFI() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show recharge dialog, order id: ");
        sb.append(this.k);
        C1465310o7q.LJFF("PayMethod", StringBuilderCache.release(sb));
        Context context = this.l;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context = null;
        }
        Activity activityLIZ = C1295704vQ.LIZ(context);
        if (activityLIZ != null && (activityLIZ instanceof FragmentActivity)) {
            C21155217jn c21155217jn = new C21155217jn(true, "jsb_pay_method", null, 0L, true, 0, 0, "openapi", "call", null, null, null, null, 32364);
            if (this.i != null) {
                ((IRechargeServiceExternal) ServiceManager.LJIIJ(IRechargeServiceExternal.class)).showRechargeDialogFragment(activityLIZ, c21155217jn, (InterfaceC21151517jC) null);
            }
        }
    }

    public final void LJIJJLI(OpenApiErrorInfo openApiErrorInfo) throws JSONException {
        LJIJI();
        ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a8f3, LiveCoinConfigUtils.INSTANCE.getCurrencyDesc()));
        LJIILIIL(openApiErrorInfo, null);
        this.n = false;
    }

    public final void LJIL(Throwable th) {
        ApiServerException apiServerException;
        String asString;
        JsonObject asJsonObject;
        JsonElement jsonElement;
        LJIJI();
        String asString2 = null;
        if (th instanceof CustomApiServerException) {
            apiServerException = (ApiServerException) th;
        } else {
            apiServerException = null;
        }
        if (apiServerException != null) {
            try {
                JsonParser jsonParser = C0E5W.LIZLLL;
                JsonElement jsonElement2 = jsonParser.parse(apiServerException.getExtra());
                if (jsonElement2 == null || (asJsonObject = jsonElement2.getAsJsonObject()) == null || (jsonElement = asJsonObject.get("control_content_msg")) == null || (asString = jsonElement.getAsString()) == null) {
                    asString = "";
                }
                JsonObject asJsonObject2 = jsonParser.parse(asString).getAsJsonObject();
                C0ACE c0ace = (C0ACE) GsonHelper.get().fromJson((JsonElement) asJsonObject2, C0ACE.class);
                JsonElement jsonElement3 = asJsonObject2.get("toast_msg");
                if (jsonElement3 != null) {
                    asString2 = jsonElement3.getAsString();
                }
                c0ace.i = asString2;
                C1474650oMu c1474650oMu = this.h;
                C1462550o3O.LJFF(c1474650oMu.LJFF, String.valueOf(c1474650oMu.LJ), c0ace.LIZ(), ((BootInfoService) this.b.getService(BootInfoService.class)).LJ(), this.b.isAnchor());
                UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS555S0200000_30(this, c0ace, 40));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.ope9.pay24", "payfa", "java/lang/Exception", ProfileManager.VERSION);
                ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a8f3, LiveCoinConfigUtils.INSTANCE.getCurrencyDesc()));
            }
        } else {
            ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a8f3, LiveCoinConfigUtils.INSTANCE.getCurrencyDesc()));
        }
        LJIILJJIL(th);
        this.n = false;
    }

    public final void LJJ(OpenApiErrorInfo openApiErrorInfo, int i) throws JSONException {
        LJIJI();
        ToastUtil.centerToast(C1621630sBy.LJJIIJ(i, LiveCoinConfigUtils.INSTANCE.getCurrencyDesc()));
        this.n = false;
        LJIILIIL(openApiErrorInfo, null);
    }

    public final void LJJI(long j, String str) throws JSONException {
        LJIJI();
        ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a8f5, Long.valueOf(j), LiveCoinConfigUtils.INSTANCE.getCurrencyDesc()));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("orderId", str);
        LJIIZILJ(jSONObject);
        this.n = false;
        OpenPlatformMonitorService openPlatformMonitorService = (OpenPlatformMonitorService) this.b.getService(OpenPlatformMonitorService.class);
        openPlatformMonitorService.getClass();
        openPlatformMonitorService.LJIIL("payDiamonds", "ttlive_open_platform_pay_success", LiveTracingMonitor.EventType.BUSSINESS_API_CALL, 0, null, null).LIZLLL();
        C1431040nEZ.LIZIZ(this.b, 4, null, null, 0);
        DataCenter dataCenter = this.b.getDataCenter();
        if (dataCenter != null) {
            dataCenter.lambda$put$1("key_live_game_pay_success", null);
        }
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
    public final void LJIIIZ(JSONObject jSONObject, CallContext context) throws JSONException {
        JSONObject json = jSONObject;
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(context, "context");
        this.l = this.b.getPanelContext();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on call, params: ");
        sb.append(json);
        C1465310o7q.LJFF("PayMethod", StringBuilderCache.release(sb));
        Context context2 = null;
        C1431040nEZ.LIZIZ(this.b, 0, null, null, 0);
        if (this.n) {
            C1465310o7q.LJIIJ("PayMethod", "pay not finished");
            OpenPlatformMonitorService.LJIIIIZZ((OpenPlatformMonitorService) this.b.getService(OpenPlatformMonitorService.class), "payDiamonds", 1);
            PluginContext pluginContext = this.b;
            OpenApiErrorInfo openApiErrorInfo = OpenApiErrorInfo.EXCEED_FREQ_LIMIT;
            C1431040nEZ.LIZIZ(pluginContext, 1, openApiErrorInfo, null, 0);
            LJIJJLI(openApiErrorInfo);
            return;
        }
        this.n = true;
        final long jOptLong = json.optLong("diamonds");
        final String strOptString = json.optString("tag");
        if (jOptLong >= 1 && strOptString != null && strOptString.length() != 0) {
            OpenPlatformMonitorService.LJIIIIZZ((OpenPlatformMonitorService) this.b.getService(OpenPlatformMonitorService.class), "payDiamonds", 0);
            C1431040nEZ.LIZIZ(this.b, 1, null, null, 0);
            Context context3 = this.l;
            if (context3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
            } else {
                context2 = context3;
            }
            LiveDialog.Builder builder = new LiveDialog.Builder(context2, 4);
            builder.LIZ.LIZLLL = C1621630sBy.LJJIIJ(R.string.__res_0x7f11a8f9, Long.valueOf(jOptLong), LiveCoinConfigUtils.INSTANCE.getCurrencyDesc());
            builder.LIZIZ(0, R.string.__res_0x7f11a8fa, new DialogInterface.OnClickListener() { // from class: X.0oNV
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                    C1465310o7q.LJFF("PayMethod", "confirm pay");
                    OpenPlatformMonitorService openPlatformMonitorService = (OpenPlatformMonitorService) this.a.b.getService(OpenPlatformMonitorService.class);
                    this.a.getClass();
                    OpenPlatformMonitorService.LJIIIZ(openPlatformMonitorService, "payDiamonds", 0);
                    Context context4 = null;
                    C1431040nEZ.LIZIZ(this.a.b, 2, null, null, 0);
                    PayMethod payMethod = this.a;
                    Context context5 = payMethod.l;
                    if (context5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mContext");
                    } else {
                        context4 = context5;
                    }
                    payMethod.f5718m = ProgressDialogUtil.LIZ(context4, C1621630sBy.LJJIIJ(R.string.__res_0x7f11a8fc, LiveCoinConfigUtils.INSTANCE.getCurrencyDesc()));
                    LiveLoadingDialog liveLoadingDialog = this.a.f5718m;
                    if (liveLoadingDialog != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(liveLoadingDialog);
                    }
                    PayMethod payMethod2 = this.a;
                    long j = jOptLong;
                    String str = strOptString;
                    payMethod2.getClass();
                    C1465310o7q.LJFF("PayMethod", "create order id");
                    Lazy<LiveOpenGameClient> lazy = LiveOpenGameClient.LIZLLL;
                    AudienceGameNetApi audienceGameNetApi = (AudienceGameNetApi) C1458540nwv.LIZ().LIZ(AudienceGameNetApi.class);
                    C1474650oMu c1474650oMu = payMethod2.h;
                    Disposable disposableSubscribe = audienceGameNetApi.createOrderId(c1474650oMu.LIZ, c1474650oMu.LIZIZ).compose(new C1431050nEa(payMethod2.b, "/webcast/openapi/business/order/gen_id/")).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS24S1100100_30(payMethod2, j, str, 0), 259), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(payMethod2, 574), 259));
                    Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                    payMethod2.LJIIIIZZ(disposableSubscribe);
                    C1474650oMu c1474650oMu2 = this.a.h;
                    String str2 = c1474650oMu2.LJFF;
                    String strValueOf = String.valueOf(c1474650oMu2.LJ);
                    String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
                    Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
                    C1462070o2c.LJII(str2, strValueOf, currentUserIdStr, "confirm");
                }
            });
            builder.LIZLLL(0, true);
            builder.LIZIZ(1, R.string.__res_0x7f11b10f, new ACListenerS554S0100000_30(this, 30));
            builder.LJII();
            return;
        }
        C1465310o7q.LJFF("PayMethod", "invalid params");
        OpenPlatformMonitorService.LJIIIIZZ((OpenPlatformMonitorService) this.b.getService(OpenPlatformMonitorService.class), "payDiamonds", 1);
        PluginContext pluginContext2 = this.b;
        OpenApiErrorInfo openApiErrorInfo2 = OpenApiErrorInfo.INCORRECT_PARAMS;
        C1431040nEZ.LIZIZ(pluginContext2, 1, openApiErrorInfo2, null, 0);
        LJIJJLI(openApiErrorInfo2);
    }

    public final void LJIJ(int i, long j) throws JSONException {
        C1465310o7q.LJFF("PayMethod", "fetch order status, order id: ", this.k, ", diamonds: ", Long.valueOf(j), ", query times: ", Integer.valueOf(i));
        if (i <= 0) {
            OpenApiErrorInfo openApiErrorInfo = OpenApiErrorInfo.UNKNOWN_ORDER_STATUS;
            LJJ(openApiErrorInfo, R.string.__res_0x7f11a8f6);
            C1431040nEZ.LIZIZ(this.b, 4, openApiErrorInfo, null, -1);
        } else {
            Lazy<LiveOpenGameClient> lazy = LiveOpenGameClient.LIZLLL;
            AudienceGameNetApi audienceGameNetApi = (AudienceGameNetApi) C1458540nwv.LIZ().LIZ(AudienceGameNetApi.class);
            C1474650oMu c1474650oMu = this.h;
            Disposable disposableSubscribe = audienceGameNetApi.queryOrderStatus(c1474650oMu.LIZ, this.k, c1474650oMu.LIZIZ).compose(new C1431050nEa(this.b, "/webcast/openapi/business/diamond/query/")).delaySubscription(200L, TimeUnit.MILLISECONDS).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS14S0101100_30(this, j, i, 0), 259), new AConsumerS117S0100000_30((Function1) new ALambdaS14S0101100_30(this, j, i, 1), 259));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            LJIIIIZZ(disposableSubscribe);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PayMethod(PluginContext pluginContext, C1474650oMu openApi, Queue<Long> queue) {
        super(pluginContext, queue);
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        Intrinsics.checkNotNullParameter(openApi, "openApi");
        this.h = openApi;
        this.i = pluginContext.getDataCenter();
        this.j = CollectionsKt__CollectionsKt.mutableListOf(10011, 4014044, 10001, 4014016, 400001, 4014048);
        this.k = "";
    }

    public final void LJIJJ(long j, String str, String str2) throws JSONException {
        Lazy<LiveOpenGameClient> lazy = LiveOpenGameClient.LIZLLL;
        AudienceGameNetApi audienceGameNetApi = (AudienceGameNetApi) C1458540nwv.LIZ().LIZ(AudienceGameNetApi.class);
        C1474650oMu c1474650oMu = this.h;
        String str3 = c1474650oMu.LIZ;
        long j2 = c1474650oMu.LIZIZ;
        JSONObject jSONObject = new JSONObject();
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        String value = Mob.CC.getValue("enter_from_merge", filter);
        String value2 = Mob.CC.getValue("enter_method", filter);
        String value3 = Mob.CC.getValue("action_type", filter);
        Intrinsics.checkNotNull(value);
        if (value.length() > 0) {
            jSONObject.put("enter_from_merge", value);
        }
        Intrinsics.checkNotNull(value2);
        if (value2.length() > 0) {
            jSONObject.put("enter_method", value2);
        }
        Intrinsics.checkNotNull(value3);
        if (value3.length() > 0) {
            jSONObject.put("action_type", value3);
        }
        if (this.b.getDataCenter() != null) {
            jSONObject.put("live_room_type", C1951107dq.LIZ());
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        Observable<R> observableCompose = audienceGameNetApi.payDiamond(str3, j2, str, j, str2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString).compose(new C1431050nEa(this.b, "/webcast/openapi/business/diamond/pay/"));
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = observableCompose.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS24S1100100_30(str, this, j, 1), 259), new AConsumerS117S0100000_30((Function1) new ALambdaS7S2100100_30(str, this, j, str2, 0), 259));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        LJIIIIZZ(disposableSubscribe);
    }
}
