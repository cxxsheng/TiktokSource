package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.request.contextservice.CpRequestService;
import com.bytedance.bdp.appbase.request.contextservice.entity.RequestData;
import com.bytedance.bdp.appbase.request.contextservice.entity.RequestHeaders;
import com.bytedance.bdp.appbase.request.contextservice.entity.http.HttpRequestCallback;
import com.bytedance.bdp.appbase.request.contextservice.entity.http.HttpRequestResult;
import com.bytedance.bdp.appbase.request.contextservice.entity.http.HttpRequestTask;
import com.bytedance.bdp.appbase.service.protocol.identifier.IdentifierService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1C4q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2228691C4q {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(BdpAppContext bdpAppContext, final InterfaceC494580JKz interfaceC494580JKz, String str) {
        String appId;
        IAppInfo appInfo;
        if (bdpAppContext != null && (appInfo = bdpAppContext.getAppInfo()) != null) {
            appId = appInfo.getAppId();
        } else {
            appId = null;
        }
        String strOptString = "";
        if (TextUtils.isEmpty(appId)) {
            BdpLogger.i("GetShareVideoId", "get share videoId: appId is null");
            interfaceC494580JKz.LIZ("");
            return;
        }
        JSONObject jSONObjectLIZJ = C472780IZd.LIZJ("bdp_tmg_jssdk_configs");
        if (jSONObjectLIZJ != null) {
            strOptString = jSONObjectLIZJ.optString("base_domain");
            Intrinsics.checkNotNullExpressionValue(strOptString, "configs.optString(\"base_domain\")");
        }
        if (TextUtils.isEmpty(strOptString)) {
            strOptString = "developer.toutiao.com";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(strOptString);
        sb.append("/api/apps/game/bridge/get_video_id");
        String strRelease = StringBuilderCache.release(sb);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Constants.APP_ID, appId);
        if (!TextUtils.isEmpty(str)) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("videoTag", str);
            jSONObject.put(MiPushMessage.KEY_EXTRA, jSONObject2);
        }
        LIZIZ(bdpAppContext, strRelease, "POST", null, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), new InterfaceC1799260woT() { // from class: X.0JL2
            @Override // X.InterfaceC1799260woT
            public final void LIZ(String state, String str2, String str3) {
                String strOptString2;
                Intrinsics.checkNotNullParameter(state, "state");
                if (TextUtils.equals(state, "success") && str3 != null) {
                    JSONObject jSONObjectOptJSONObject = new JSONObject(str3).optJSONObject("data");
                    if (jSONObjectOptJSONObject == null || (strOptString2 = jSONObjectOptJSONObject.optString("video_id")) == null) {
                        strOptString2 = "";
                    }
                    if (!TextUtils.isEmpty(strOptString2)) {
                        InterfaceC494580JKz interfaceC494580JKz2 = interfaceC494580JKz;
                        if (interfaceC494580JKz2 != null) {
                            interfaceC494580JKz2.LIZ(strOptString2);
                            return;
                        }
                        return;
                    }
                }
                InterfaceC494580JKz interfaceC494580JKz3 = interfaceC494580JKz;
                if (interfaceC494580JKz3 != null) {
                    interfaceC494580JKz3.LIZ("");
                }
            }
        });
    }

    public static void LIZIZ(BdpAppContext bdpAppContext, String url, String method, JSONObject jSONObject, String str, final InterfaceC1799260woT listener) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (bdpAppContext == null) {
            listener.LIZ("fail", "context is null", null);
            return;
        }
        if (TextUtils.isEmpty(method)) {
            method = "POST";
        }
        BdpLogger.d("GetShareVideoId", "url:", url, "method:", method, "header:", jSONObject, "data:", str);
        int requestIdentifyId = ((IdentifierService) bdpAppContext.getService(IdentifierService.class)).getRequestIdentifyId();
        HttpRequestTask.Builder builderCreate = HttpRequestTask.Builder.create(url, method);
        builderCreate.taskId(requestIdentifyId);
        builderCreate.headers(new RequestHeaders(jSONObject));
        builderCreate.data(new RequestData(str));
        builderCreate.responseType("text");
        HttpRequestTask httpRequestTaskBuild = builderCreate.build();
        Intrinsics.checkNotNullExpressionValue(httpRequestTaskBuild, "create(url, method)\n    …ype)\n            .build()");
        try {
            BdpLogger.d("GetShareVideoId", "requestTask:", httpRequestTaskBuild);
            CpRequestService cpRequestService = (CpRequestService) bdpAppContext.getService(CpRequestService.class);
            if (cpRequestService != null) {
                cpRequestService.asyncRequest(httpRequestTaskBuild, new HttpRequestCallback() { // from class: X.1C4h
                    @Override // com.bytedance.bdp.appbase.request.contextservice.entity.http.HttpRequestCallback
                    public final void onRequestAbort(HttpRequestTask requestTask) {
                        Intrinsics.checkNotNullParameter(requestTask, "requestTask");
                        listener.LIZ("fail", "abort", null);
                    }

                    @Override // com.bytedance.bdp.appbase.request.contextservice.entity.http.HttpRequestCallback
                    public final void onRequestFinish(HttpRequestResult requestResult) {
                        String message;
                        String str2;
                        String str3;
                        Intrinsics.checkNotNullParameter(requestResult, "requestResult");
                        Throwable th = requestResult.failThrowable;
                        if (th != null) {
                            message = th.getMessage();
                            if (message == null) {
                                message = "";
                            }
                        } else {
                            message = requestResult.message;
                        }
                        InterfaceC1799260woT interfaceC1799260woT = listener;
                        if (requestResult.success) {
                            str2 = "success";
                        } else {
                            str2 = "fail";
                        }
                        RequestData requestData = requestResult.data;
                        if (requestData != null) {
                            str3 = requestData.stringData;
                        } else {
                            str3 = null;
                        }
                        interfaceC1799260woT.LIZ(str2, message, str3);
                    }
                });
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.min1.ubasicbase.uc.se.sha.ucs1", "re", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("GetShareVideoId", "addRequest", th);
            listener.LIZ("fail", "abort", null);
        }
    }
}
