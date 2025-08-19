package com.bytedance.android.live.broadcastgame.opengame.openapi;

import X.C1428350nAE;
import X.C1475950oP0;
import X.C1475990oP4;
import X.C554001z5;
import Y.AConsumerS117S0100000_30;
import Y.AFunctionS463S0100000_30;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.broadcastgame.opengame.cloud.CloudConstant$Method;
import com.bytedance.android.live.broadcastgame.opengame.cloud.CloudExecutor;
import com.bytedance.android.live.broadcastgame.opengame.cloud.CloudNetworkExecutor;
import com.bytedance.android.live.broadcastgame.opengame.cloud.CloudResultType$ClientResultType;
import com.bytedance.android.live.broadcastgame.opengame.cloud.CloudResultType$OpenPlatformServerResultType;
import com.bytedance.android.live.broadcastgame.opengame.cloud.CloudSPHelper;
import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.utils.ErrorUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.TimeoutException;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS56S0100100_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class CloudCallContainerMethod extends BaseOpenMethod<C1475950oP0> {
    public final CloudExecutor h;

    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
    public final String getMethodName() {
        return "callContainer";
    }

    public final void LJIJ(Throwable th) {
        ALogger.i("CloudCallContainerMethod_onResponseFailed", th.toString());
        if (th instanceof TimeoutException) {
            LJIILIIL(OpenApiErrorInfo.NET_REQUEST_TIMEOUT, null);
            return;
        }
        CloudResultType$ClientResultType cloudResultType$ClientResultType = CloudResultType$ClientResultType.NetworkError;
        int errNo = cloudResultType$ClientResultType.getErrNo();
        String str = String.format(cloudResultType$ClientResultType.getErrMsg(), Arrays.copyOf(new Object[]{ErrorUtilsKt.errorMsg(th), Integer.valueOf(C1428350nAE.LIZ(th))}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        LJIIL(errNo, null, str);
    }

    public final void LJIJI(C1475950oP0 c1475950oP0) {
        CloudConstant$Method cloudConstant$Method;
        String string;
        String str;
        byte[] bytes;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ALogger.i("CloudCallContainerMethod_realCall", "call container start");
        CloudNetworkExecutor cloudNetworkExecutorLIZLLL = this.h.LIZLLL();
        CloudConstant$Method cloudConstant$Method2 = CloudConstant$Method.POST;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, String> mapLIZJ = c1475950oP0.LIZJ();
        if (mapLIZJ != null) {
            linkedHashMap.putAll(mapLIZJ);
        }
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("X-TT-ENVID", c1475950oP0.LIZIZ());
        pairArr[1] = TuplesKt.to("X-TT-SERVICEID", c1475950oP0.LJFF());
        pairArr[2] = TuplesKt.to("X-TT-PATH", c1475950oP0.LJ());
        C1475990oP4 c1475990oP4 = CloudConstant$Method.Companion;
        String strLIZLLL = c1475950oP0.LIZLLL();
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String upperCase = strLIZLLL.toUpperCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        c1475990oP4.getClass();
        CloudConstant$Method[] cloudConstant$MethodArrValues = CloudConstant$Method.values();
        ArrayList arrayList = new ArrayList();
        for (CloudConstant$Method cloudConstant$Method3 : cloudConstant$MethodArrValues) {
            if (Intrinsics.areEqual(upperCase, cloudConstant$Method3.name())) {
                arrayList.add(cloudConstant$Method3);
            }
        }
        if (!(!arrayList.isEmpty()) || (cloudConstant$Method = (CloudConstant$Method) arrayList.get(0)) == null) {
            cloudConstant$Method = CloudConstant$Method.GET;
        }
        pairArr[3] = TuplesKt.to("X-TT-METHOD", cloudConstant$Method.name());
        pairArr[4] = TuplesKt.to("X-TT-APPID", this.h.LIZ);
        String appVersion = this.b.getPluginInfo().LIZJ;
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        try {
            StringBuilder sb = new StringBuilder();
            String property = System.getProperty("http.agent");
            if (property == null) {
                property = null;
            }
            sb.append(property);
            sb.append(' ');
            sb.append(((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).appName());
            sb.append('/');
            sb.append(((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).getVersionCode());
            sb.append(" ToutiaoMicroApp/");
            sb.append(LivePluginProperties.LIVE_OPEN_PLATFORM_JS_SDK_VERSION.LIZ());
            sb.append(" PluginVersion/");
            sb.append(appVersion);
            string = sb.toString();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.clo3.clo22", "gusag", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.d("CloudNetworkUtil_getUserAgent", ErrorUtilsKt.errorMsg(e));
            string = "android";
        }
        pairArr[5] = TuplesKt.to("User-Agent", string);
        String appId = this.b.getPluginInfo().LIZIZ;
        String appVersion2 = this.b.getPluginInfo().LIZJ;
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(appVersion2, "appVersion");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("https://tmaservice.developer.toutiao.com?appid=");
        sb2.append(appId);
        sb2.append("&version=");
        sb2.append(appVersion2);
        pairArr[6] = TuplesKt.to("Referer", StringBuilderCache.release(sb2));
        Map from = MapsKt__MapsKt.mapOf(pairArr);
        Intrinsics.checkNotNullParameter(from, "from");
        Set setKeySet = linkedHashMap.keySet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : setKeySet) {
            if (C554001z5.LIZ((String) obj, from)) {
                arrayList2.add(obj);
            }
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            linkedHashMap.remove(it.next());
        }
        linkedHashMap.putAll(from);
        if (!C554001z5.LIZ("Content-Type", linkedHashMap)) {
            linkedHashMap.put("Content-Type", "application/json");
        }
        Lazy lazy = CloudSPHelper.LIZ;
        if (CloudSPHelper.LIZLLL(this.h.LIZ)) {
            String value = CloudSPHelper.LIZ(this.h.LIZ);
            Intrinsics.checkNotNullParameter(value, "value");
            if (C554001z5.LIZ("X-TT-SID", linkedHashMap)) {
                linkedHashMap.remove("X-TT-SID");
            }
            linkedHashMap.put("X-TT-SID", value);
        }
        IService iServiceLJIIJ = ServiceManager.LJIIJ(IHostContext.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        IHostContext iHostContext = (IHostContext) iServiceLJIIJ;
        Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("aid", String.valueOf(iHostContext.appId())), TuplesKt.to("version_code", iHostContext.getVersionCode()), TuplesKt.to("device_platform", iHostContext.getDevicePlatform()));
        Object objLIZ = c1475950oP0.LIZ();
        if (objLIZ instanceof String) {
            str = (String) objLIZ;
        } else {
            str = null;
        }
        if (str != null) {
            bytes = str.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        } else {
            bytes = "".getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        }
        cloudNetworkExecutorLIZLLL.LIZIZ("https://dycloud.volces.com", cloudConstant$Method2, "/api/gateway/service/v1/", linkedHashMap, mapMapOf, bytes, c1475950oP0.LJI(), false, new Function4<Integer, String, JSONObject, String, Unit>() { // from class: com.bytedance.android.live.broadcastgame.opengame.openapi.CloudCallContainerMethod$realCall$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str2, JSONObject jSONObject, String str3) throws JSONException {
                int iIntValue = num.intValue();
                JSONObject header = jSONObject;
                String data = str3;
                Intrinsics.checkNotNullParameter(str2, "<unused var>");
                Intrinsics.checkNotNullParameter(header, "header");
                Intrinsics.checkNotNullParameter(data, "data");
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("call container success, duration = ");
                sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
                ALogger.i("CloudCallContainerMethod_realCall", StringBuilderCache.release(sb3));
                CloudCallContainerMethod cloudCallContainerMethod = this;
                cloudCallContainerMethod.getClass();
                JSONObject jSONObject2 = new JSONObject();
                String strValueOf = String.valueOf(C554001z5.LIZIZ("X-Status-Code", header));
                String strValueOf2 = String.valueOf(C554001z5.LIZIZ("X-Status-Message", header));
                C554001z5.LIZIZ("X-Tt-LogID", header);
                C554001z5.LIZIZ("X-Now", header);
                if (Intrinsics.areEqual(strValueOf, String.valueOf(CloudResultType$OpenPlatformServerResultType.Success.getErrNo()))) {
                    jSONObject2.put("statusCode", iIntValue);
                    jSONObject2.put("header", header);
                    jSONObject2.put("data", data);
                    jSONObject2.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, CloudResultType$ClientResultType.Success.getErrMsg());
                    cloudCallContainerMethod.LJIIZILJ(jSONObject2);
                } else {
                    CloudResultType$ClientResultType cloudResultType$ClientResultType = CloudResultType$ClientResultType.ServerError;
                    int errNo = cloudResultType$ClientResultType.getErrNo();
                    String str4 = String.format(cloudResultType$ClientResultType.getErrMsg(), Arrays.copyOf(new Object[]{strValueOf2, strValueOf}, 2));
                    Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                    cloudCallContainerMethod.LJIIL(errNo, null, str4);
                }
                return Unit.INSTANCE;
            }
        }, new ALambdaS56S0100100_30(jCurrentTimeMillis, this, 16));
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
    public final void LJIIIZ(C1475950oP0 params, CallContext context) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        Disposable disposableSubscribe = Single.just(params).subscribeOn(Schedulers.io()).map(new AFunctionS463S0100000_30((Function1) new ALambdaS914S0100000_30(this, 559), 14)).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(112), 254), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 560), 254));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        LJIIIIZZ(disposableSubscribe);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloudCallContainerMethod(PluginContext pluginContext, CloudExecutor cloudExecutor, Queue<Long> queue) {
        super(pluginContext, queue);
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        Intrinsics.checkNotNullParameter(cloudExecutor, "cloudExecutor");
        this.h = cloudExecutor;
    }
}
