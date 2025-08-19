package X;

import Y.ACListenerS75S1100000_30;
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
import com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod;
import com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo;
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
import kotlin.jvm.internal.ALambdaS24S1100100_30;
import kotlin.jvm.internal.ALambdaS555S0200000_30;
import kotlin.jvm.internal.ALambdaS7S2100100_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS8S1101100_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0oNX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1475040oNX extends BaseOpenMethod<JSONObject> {
    public final C1474650oMu h;
    public final List<Integer> i;
    public Context j;
    public volatile boolean k;
    public LiveLoadingDialog l;

    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
    public final String getMethodName() {
        return "payDiamondsV3";
    }

    public final void LJJI(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show recharge dialog, order id: ");
        sb.append(str);
        C1465310o7q.LJFF("PayMethodV3", StringBuilderCache.release(sb));
        Context context = this.j;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context = null;
        }
        Activity activityLIZ = C1295704vQ.LIZ(context);
        if (activityLIZ != null && (activityLIZ instanceof FragmentActivity)) {
            C21155217jn c21155217jn = new C21155217jn(true, "jsb_pay_method", null, 0L, true, 0, 0, "openapi", "call", null, null, null, null, 32364);
            if (this.b.getDataCenter() != null) {
                ((IRechargeServiceExternal) ServiceManager.LJIIJ(IRechargeServiceExternal.class)).showRechargeDialogFragment(activityLIZ, c21155217jn, (InterfaceC21151517jC) null);
            }
        }
    }

    public final void LJJ(long j, String str) {
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS861S0100000_30(this, 363));
        ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a8f5, Long.valueOf(j), LiveCoinConfigUtils.INSTANCE.getCurrencyDesc()));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("orderId", str);
        jSONObject.put("pay_status", 2);
        jSONObject.put("payStatus", 2);
        LJIIZILJ(jSONObject);
        this.k = false;
        OpenPlatformMonitorService openPlatformMonitorService = (OpenPlatformMonitorService) this.b.getService(OpenPlatformMonitorService.class);
        openPlatformMonitorService.getClass();
        openPlatformMonitorService.LJIIL("payDiamondsV3", "ttlive_open_platform_pay_success", LiveTracingMonitor.EventType.BUSSINESS_API_CALL, 0, null, null).LIZLLL();
        C1431040nEZ.LIZLLL(this.b, 4, null, null, 0);
        DataCenter dataCenter = this.b.getDataCenter();
        if (dataCenter != null) {
            dataCenter.lambda$put$1("key_live_game_pay_success", null);
        }
    }

    public static void LJIL(C1475040oNX c1475040oNX, Throwable th) {
        ApiServerException apiServerException;
        String asString;
        JsonObject asJsonObject;
        JsonElement jsonElement;
        c1475040oNX.getClass();
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS861S0100000_30(c1475040oNX, 363));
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
                C1474650oMu c1474650oMu = c1475040oNX.h;
                C1462550o3O.LJFF(c1474650oMu.LJFF, String.valueOf(c1474650oMu.LJ), c0ace.LIZ(), ((BootInfoService) c1475040oNX.b.getService(BootInfoService.class)).LJ(), c1475040oNX.b.isAnchor());
                UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS555S0200000_30(c1475040oNX, c0ace, 41));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.ope9.pay16", "payfa", "java/lang/Exception", ProfileManager.VERSION);
                ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a8f3, LiveCoinConfigUtils.INSTANCE.getCurrencyDesc()));
            }
        } else {
            ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a8f3, LiveCoinConfigUtils.INSTANCE.getCurrencyDesc()));
        }
        c1475040oNX.LJIILJJIL(th);
        c1475040oNX.k = false;
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
    public final void LJIIIZ(JSONObject jSONObject, CallContext context) {
        JSONObject params = jSONObject;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = this.b.getPanelContext();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on call, params: ");
        sb.append(params);
        C1465310o7q.LJFF("PayMethodV3", StringBuilderCache.release(sb));
        Context context2 = null;
        C1431040nEZ.LIZLLL(this.b, 0, null, null, 0);
        final long jOptLong = params.optLong("diamonds");
        final String strOptString = params.optString("tag");
        final String strOptString2 = params.optString("orderId");
        if (this.k) {
            C1465310o7q.LJIIJ("PayMethodV3", "pay not finished");
            OpenPlatformMonitorService.LJIIIIZZ((OpenPlatformMonitorService) this.b.getService(OpenPlatformMonitorService.class), "payDiamondsV3", 1);
            PluginContext pluginContext = this.b;
            OpenApiErrorInfo openApiErrorInfo = OpenApiErrorInfo.EXCEED_FREQ_LIMIT;
            C1431040nEZ.LIZLLL(pluginContext, 1, openApiErrorInfo, null, 0);
            Intrinsics.checkNotNull(strOptString2);
            LJIJJ(openApiErrorInfo, strOptString2, R.string.__res_0x7f11a8f3);
            return;
        }
        this.k = true;
        if (jOptLong >= 1 && strOptString != null && strOptString.length() != 0 && strOptString2 != null && strOptString2.length() != 0) {
            OpenPlatformMonitorService.LJIIIIZZ((OpenPlatformMonitorService) this.b.getService(OpenPlatformMonitorService.class), "payDiamondsV3", 0);
            C1431040nEZ.LIZLLL(this.b, 1, null, null, 0);
            Context context3 = this.j;
            if (context3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
            } else {
                context2 = context3;
            }
            LiveDialog.Builder builder = new LiveDialog.Builder(context2, 4);
            builder.LIZ.LIZLLL = C1621630sBy.LJJIIJ(R.string.__res_0x7f11a8f9, Long.valueOf(jOptLong), LiveCoinConfigUtils.INSTANCE.getCurrencyDesc());
            builder.LIZIZ(0, R.string.__res_0x7f11a8fa, new DialogInterface.OnClickListener() { // from class: X.0oNW
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) throws JSONException {
                    dialogInterface.dismiss();
                    C1465310o7q.LJFF("PayMethodV3", "confirm pay");
                    OpenPlatformMonitorService openPlatformMonitorService = (OpenPlatformMonitorService) this.b.getService(OpenPlatformMonitorService.class);
                    this.getClass();
                    OpenPlatformMonitorService.LJIIIZ(openPlatformMonitorService, "payDiamondsV3", 0);
                    Context context4 = null;
                    C1431040nEZ.LIZLLL(this.b, 2, null, null, 0);
                    C1475040oNX c1475040oNX = this;
                    Context context5 = c1475040oNX.j;
                    if (context5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mContext");
                    } else {
                        context4 = context5;
                    }
                    c1475040oNX.l = ProgressDialogUtil.LIZ(context4, C1621630sBy.LJJIIJ(R.string.__res_0x7f11a8fc, LiveCoinConfigUtils.INSTANCE.getCurrencyDesc()));
                    LiveLoadingDialog liveLoadingDialog = this.l;
                    if (liveLoadingDialog != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(liveLoadingDialog);
                    }
                    this.LJIJI(jOptLong, strOptString2, strOptString);
                    C1474650oMu c1474650oMu = this.h;
                    String str = c1474650oMu.LJFF;
                    String strValueOf = String.valueOf(c1474650oMu.LJ);
                    String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
                    Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
                    C1462070o2c.LJII(str, strValueOf, currentUserIdStr, "confirm");
                }
            });
            builder.LIZLLL(0, true);
            builder.LIZIZ(1, R.string.__res_0x7f11b10f, new ACListenerS75S1100000_30(this, strOptString2, 0));
            builder.LJII();
            return;
        }
        C1465310o7q.LJFF("PayMethodV3", "invalid params");
        OpenPlatformMonitorService.LJIIIIZZ((OpenPlatformMonitorService) this.b.getService(OpenPlatformMonitorService.class), "payDiamondsV3", 1);
        PluginContext pluginContext2 = this.b;
        OpenApiErrorInfo openApiErrorInfo2 = OpenApiErrorInfo.INCORRECT_PARAMS;
        C1431040nEZ.LIZLLL(pluginContext2, 1, openApiErrorInfo2, null, 0);
        Intrinsics.checkNotNull(strOptString2);
        LJIJJ(openApiErrorInfo2, strOptString2, R.string.__res_0x7f11a8f3);
    }

    public final void LJIJJ(OpenApiErrorInfo openApiErrorInfo, String str, int i) {
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS861S0100000_30(this, 363));
        ToastUtil.centerToast(C1621630sBy.LJJIIJ(i, LiveCoinConfigUtils.INSTANCE.getCurrencyDesc()));
        this.k = false;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("orderId", str);
        BaseOpenMethod.LJIILLIIL(this, jSONObject, openApiErrorInfo);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1475040oNX(PluginContext pluginContext, C1474650oMu openApi, Queue<Long> queue) {
        super(pluginContext, queue);
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        Intrinsics.checkNotNullParameter(openApi, "openApi");
        this.h = openApi;
        this.i = CollectionsKt__CollectionsKt.mutableListOf(10011, 4014044, 10001, 4014016, 400001, 4014048, 41104, 4005238);
    }

    public final void LJIJ(int i, long j, String str) {
        C1465310o7q.LJFF("PayMethodV3", "fetch order status, order id: ", str, ", diamonds: ", Long.valueOf(j), ", query times: ", Integer.valueOf(i));
        if (i <= 0) {
            OpenApiErrorInfo openApiErrorInfo = OpenApiErrorInfo.UNKNOWN_ORDER_STATUS;
            LJIJJ(openApiErrorInfo, str, R.string.__res_0x7f11a8f6);
            C1431040nEZ.LIZLLL(this.b, 4, openApiErrorInfo, null, -1);
            return;
        }
        Lazy<LiveOpenGameClient> lazy = LiveOpenGameClient.LIZLLL;
        AudienceGameNetApi audienceGameNetApi = (AudienceGameNetApi) C1458540nwv.LIZ().LIZ(AudienceGameNetApi.class);
        C1474650oMu c1474650oMu = this.h;
        Observable observableDelaySubscription = audienceGameNetApi.queryOrderStatus(c1474650oMu.LIZ, str, c1474650oMu.LIZIZ).compose(new C1431050nEa(this.b, "/webcast/openapi/business/diamond/query/")).delaySubscription(200L, TimeUnit.MILLISECONDS);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = observableDelaySubscription.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS8S1101100_30(this, j, str, i, 0), 265), new AConsumerS117S0100000_30((Function1) new ALambdaS8S1101100_30(str, this, j, i, 1), 265));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        LJIIIIZZ(disposableSubscribe);
    }

    public final void LJIJI(long j, String str, String str2) throws JSONException {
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
        Observable<R> observableCompose = audienceGameNetApi.payDiamondV3(str3, j2, str, j, str2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString).compose(new C1431050nEa(this.b, "/webcast/openapi/business/order/pay/"));
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = observableCompose.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS24S1100100_30(str, this, j, 2), 265), new AConsumerS117S0100000_30((Function1) new ALambdaS7S2100100_30(str, this, j, str2, 1), 265));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        LJIIIIZZ(disposableSubscribe);
    }
}
