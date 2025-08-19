package com.bytedance.android.live.broadcastgame.opengame.openapi;

import X.C0E5W;
import X.C0URG;
import X.C1428370nAG;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.exception.NetworkErrorException;
import com.bytedance.android.live.broadcastgame.opengame.network.model.OpenPlatformRespExtra;
import com.bytedance.android.live.broadcastgame.opengame.runtime.BootInfoService;
import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import com.bytedance.android.live.broadcastgame.opengame.service.OpenPlatformMonitorService;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import io.reactivex.disposables.Disposable;
import java.net.SocketTimeoutException;
import java.util.List;
import java.util.Queue;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS967S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public abstract class BaseOpenMethod<P> extends BaseStatefulMethod<P, JSONObject> {
    public static final int g = OpenApiErrorInfo.INCORRECT_PARAMS.getErrorCode();
    public final /* synthetic */ C1428370nAG a;
    public final PluginContext b;
    public final Queue<Long> c;
    public final List<String> d;
    public boolean e;
    public String f;

    public final void LJIIIIZZ(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        this.a.LIZ(disposable);
    }

    public abstract void LJIIIZ(P p, CallContext callContext);

    public void LJIIJJI() {
        this.a.LIZIZ();
    }

    public abstract String getMethodName();

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        LJIIJJI();
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onDestroy() {
        super.onDestroy();
        this.e = false;
    }

    public final void LJIIZILJ(JSONObject jSONObject) throws JSONException {
        OpenPlatformMonitorService openPlatformMonitorService = (OpenPlatformMonitorService) this.b.getService(OpenPlatformMonitorService.class);
        String method = getMethodName();
        openPlatformMonitorService.getClass();
        Intrinsics.checkNotNullParameter(method, "method");
        openPlatformMonitorService.LJIIL(method, "ttlive_open_platform_openapi_execute", LiveTracingMonitor.EventType.BUSSINESS_API_CALL, 0, null, null).LIZLLL();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("errCode", 0);
        if (jSONObject == null) {
            finishWithResult(jSONObject2);
        } else {
            jSONObject.put("errCode", 0);
            finishWithResult(jSONObject);
        }
    }

    public final synchronized boolean LJIIJ(String method) {
        Intrinsics.checkNotNullParameter(method, "method");
        C0URG c0urgLIZLLL = ((BootInfoService) this.b.getService(BootInfoService.class)).LIZLLL(method);
        if (c0urgLIZLLL == null) {
            OpenApiErrorInfo openApiErrorInfo = OpenApiErrorInfo.NO_REQUEST_PERMISSION;
            LJIILIIL(openApiErrorInfo, null);
            ((OpenPlatformMonitorService) this.b.getService(OpenPlatformMonitorService.class)).LJII(1, Integer.valueOf(openApiErrorInfo.getErrorCode()), getMethodName(), "没有调用权限");
            return false;
        }
        int i = c0urgLIZLLL.LIZ;
        int i2 = c0urgLIZLLL.LIZIZ;
        if (this.d.contains(method) || i2 == 0 || this.c == null) {
            return true;
        }
        if (i == 0) {
            OpenPlatformMonitorService openPlatformMonitorService = (OpenPlatformMonitorService) this.b.getService(OpenPlatformMonitorService.class);
            String methodName = getMethodName();
            OpenApiErrorInfo openApiErrorInfo2 = OpenApiErrorInfo.NO_REQUEST_PERMISSION;
            openPlatformMonitorService.LJII(1, Integer.valueOf(openApiErrorInfo2.getErrorCode()), methodName, "没有调用权限");
            LJIILIIL(openApiErrorInfo2, null);
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.c.size() < i) {
            this.c.offer(Long.valueOf(jCurrentTimeMillis));
            return true;
        }
        Long lPeek = this.c.peek();
        Intrinsics.checkNotNull(lPeek);
        if (jCurrentTimeMillis - lPeek.longValue() <= i2 * 1000) {
            OpenPlatformMonitorService openPlatformMonitorService2 = (OpenPlatformMonitorService) this.b.getService(OpenPlatformMonitorService.class);
            String methodName2 = getMethodName();
            OpenApiErrorInfo openApiErrorInfo3 = OpenApiErrorInfo.EXCEED_FREQ_LIMIT;
            openPlatformMonitorService2.LJII(1, Integer.valueOf(openApiErrorInfo3.getErrorCode()), methodName2, "超出调用频率限制");
            LJIILIIL(openApiErrorInfo3, null);
            return false;
        }
        this.c.poll();
        this.c.offer(Long.valueOf(jCurrentTimeMillis));
        return true;
    }

    public final void LJIILJJIL(Throwable th) throws JSONException {
        String errorMsg;
        JsonObject asJsonObject;
        int errorCode;
        String errorMsg2;
        if (th instanceof CustomApiServerException) {
            ApiServerException apiServerException = (ApiServerException) th;
            ALambdaS967S0100000_30 aLambdaS967S0100000_30 = new ALambdaS967S0100000_30(this, 39);
            Intrinsics.checkNotNullParameter(apiServerException, "<this>");
            String extra = apiServerException.getExtra();
            if (extra != null && extra.length() > 0) {
                try {
                    JsonElement jsonElement = C0E5W.LIZLLL.parse(extra);
                    if (jsonElement != null && (asJsonObject = jsonElement.getAsJsonObject()) != null) {
                        OpenPlatformRespExtra openPlatformRespExtra = (OpenPlatformRespExtra) GsonHelper.get().fromJson((JsonElement) asJsonObject, OpenPlatformRespExtra.class);
                        if (openPlatformRespExtra != null) {
                            errorCode = openPlatformRespExtra.errorCode;
                            errorMsg2 = openPlatformRespExtra.errorMsg;
                            if (errorMsg2 == null) {
                            }
                            aLambdaS967S0100000_30.invoke(Integer.valueOf(errorCode), errorMsg2);
                            return;
                        }
                        errorCode = OpenApiErrorInfo.INTERNAL_ERROR.getErrorCode();
                        errorMsg2 = OpenApiErrorInfo.INTERNAL_ERROR.getErrorMsg();
                        aLambdaS967S0100000_30.invoke(Integer.valueOf(errorCode), errorMsg2);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.ope9.BaseOpenMethod", "ger", "java/lang/Exception", ProfileManager.VERSION);
                    OpenApiErrorInfo openApiErrorInfo = OpenApiErrorInfo.INTERNAL_ERROR;
                    aLambdaS967S0100000_30.invoke(Integer.valueOf(openApiErrorInfo.getErrorCode()), openApiErrorInfo.getErrorMsg());
                    return;
                }
            }
            OpenApiErrorInfo openApiErrorInfo2 = OpenApiErrorInfo.INTERNAL_ERROR;
            aLambdaS967S0100000_30.invoke(Integer.valueOf(openApiErrorInfo2.getErrorCode()), openApiErrorInfo2.getErrorMsg());
            return;
        }
        if (!(th instanceof NetworkErrorException) && !(th instanceof SocketTimeoutException)) {
            OpenApiErrorInfo openApiErrorInfo3 = OpenApiErrorInfo.INTERNAL_ERROR;
            int errorCode2 = openApiErrorInfo3.getErrorCode();
            if (th == null || (errorMsg = th.toString()) == null || (errorMsg.length() == 0 && (errorMsg = openApiErrorInfo3.getErrorMsg()) == null)) {
                errorMsg = openApiErrorInfo3.getErrorMsg();
            }
            LJIIL(errorCode2, null, errorMsg);
            return;
        }
        LJIILIIL(OpenApiErrorInfo.NETWORK_ERROR, null);
    }

    public final void LJIILIIL(OpenApiErrorInfo errorInfo, Throwable th) throws JSONException {
        Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
        LJIIL(errorInfo.getErrorCode(), null, errorInfo.getErrorMsg());
    }

    public BaseOpenMethod(PluginContext pluginContext, Queue<Long> queue) {
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        this.a = new C1428370nAG();
        this.b = pluginContext;
        this.c = queue;
        this.d = CollectionsKt__CollectionsKt.mutableListOf("log");
        this.e = true;
        this.f = "";
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public void invoke(P params, CallContext context) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        OpenPlatformMonitorService openPlatformMonitorService = (OpenPlatformMonitorService) this.b.getService(OpenPlatformMonitorService.class);
        String method = getMethodName();
        openPlatformMonitorService.getClass();
        Intrinsics.checkNotNullParameter(method, "method");
        openPlatformMonitorService.LJIIL(method, "ttlive_open_platform_openapi_call", LiveTracingMonitor.EventType.BUSSINESS_API_CALL, 0, null, null).LIZLLL();
        if (LJIIJ(getMethodName())) {
            ((OpenPlatformMonitorService) this.b.getService(OpenPlatformMonitorService.class)).LJII(0, null, getMethodName(), null);
            if (this.f.length() == 0) {
                String url = context.getUrl();
                if (url == null) {
                    url = "";
                }
                this.f = url;
            }
            LJIIIZ(params, context);
        }
    }

    public static void LJIILLIIL(BaseOpenMethod baseOpenMethod, JSONObject jSONObject, OpenApiErrorInfo errorInfo) throws JSONException {
        baseOpenMethod.getClass();
        Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
        baseOpenMethod.LJIIL(errorInfo.getErrorCode(), jSONObject, errorInfo.getErrorMsg());
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0009  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL(int r9, org.json.JSONObject r10, java.lang.String r11) throws org.json.JSONException {
        /*
            r8 = this;
            java.lang.String r4 = "errMsg"
            r7 = r11
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r4)
            switch(r9) {
                case 408: goto L5a;
                case 10001: goto L5d;
                case 10002: goto L5d;
                case 10003: goto L60;
                case 10004: goto L63;
                case 10011: goto L66;
                case 10013: goto L69;
                case 20003: goto L6c;
                case 20087: goto L6f;
                case 40023: goto L72;
                case 40033: goto L75;
                case 41001: goto L78;
                case 90203: goto L7b;
                case 90204: goto L7b;
                case 90504: goto L7e;
                case 4001010: goto L5d;
                case 4001011: goto L5d;
                case 4005024: goto L75;
                case 4008074: goto L81;
                case 4014016: goto L84;
                case 4014023: goto L87;
                case 4014031: goto L63;
                case 4014034: goto L8a;
                case 4014035: goto L8d;
                case 4014036: goto L90;
                case 4014038: goto L66;
                case 4014040: goto L63;
                case 4014044: goto L93;
                case 4014045: goto L75;
                case 4014047: goto L7e;
                case 4014048: goto L7e;
                case 4014052: goto L7e;
                case 4019001: goto L96;
                default: goto L9;
            }
        L9:
            r3 = r9
            r2 = r7
        Lb:
            r5 = 1
            java.lang.String r0 = "errCode"
            if (r10 != 0) goto L4a
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            r1.put(r0, r3)
            int r0 = r7.length()
            if (r0 <= 0) goto L21
            r1.put(r4, r2)
        L21:
            r8.finishWithResult(r1)
        L24:
            com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext r1 = r8.b
            java.lang.Class<com.bytedance.android.live.broadcastgame.opengame.service.OpenPlatformMonitorService> r0 = com.bytedance.android.live.broadcastgame.opengame.service.OpenPlatformMonitorService.class
            X.0oA4 r1 = r1.getService(r0)
            com.bytedance.android.live.broadcastgame.opengame.service.OpenPlatformMonitorService r1 = (com.bytedance.android.live.broadcastgame.opengame.service.OpenPlatformMonitorService) r1
            java.lang.String r2 = r8.getMethodName()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r9)
            r1.getClass()
            java.lang.String r0 = "method"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r3 = "ttlive_open_platform_openapi_execute"
            com.bytedance.android.live.core.monitor.LiveTracingMonitor$EventType r4 = com.bytedance.android.live.core.monitor.LiveTracingMonitor.EventType.BUSSINESS_API_CALL
            X.0oCs r0 = r1.LJIIL(r2, r3, r4, r5, r6, r7)
            r0.LIZLLL()
            return
        L4a:
            r10.put(r0, r3)
            int r0 = r7.length()
            if (r0 <= 0) goto L56
            r10.put(r4, r2)
        L56:
            r8.finishWithResult(r10)
            goto L24
        L5a:
            com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo r0 = com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo.NET_REQUEST_TIMEOUT
            goto L98
        L5d:
            com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo r0 = com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo.INTERNAL_ERROR
            goto L98
        L60:
            com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo r0 = com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo.SIGNATURE_ERROR
            goto L98
        L63:
            com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo r0 = com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo.DATA_NOT_EXIST
            goto L98
        L66:
            com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo r0 = com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo.INCORRECT_PARAMS
            goto L98
        L69:
            com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo r0 = com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo.INVALID_URL_PARAMS
            goto L98
        L6c:
            com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo r0 = com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo.NOT_LOGIN
            goto L98
        L6f:
            com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo r0 = com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo.ILLEGAL_APP_ID
            goto L98
        L72:
            com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo r0 = com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo.NET_REQUEST_RESPONSE_INCOMPATIBLE
            goto L98
        L75:
            com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo r0 = com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo.DATA_ALREADY_EXIST
            goto L98
        L78:
            com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo r0 = com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo.ACCOUNT_EXCEPTION
            goto L98
        L7b:
            com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo r0 = com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo.NET_REQUEST_CONCURRENCY_EXCEED_LIMIT
            goto L98
        L7e:
            com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo r0 = com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo.INCORRECT_PARAMS
            goto L98
        L81:
            com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo r0 = com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo.REWARD_REACH_LIMIT
            goto L98
        L84:
            com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo r0 = com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo.APP_NOT_LAUNCH
            goto L98
        L87:
            com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo r0 = com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo.USER_NOT_IN_ROOM
            goto L98
        L8a:
            com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo r0 = com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo.EXCEED_FREQ_LIMIT
            goto L98
        L8d:
            com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo r0 = com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo.SENSITIVE_WORD_DETECTED
            goto L98
        L90:
            com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo r0 = com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo.INVALID_ACCESS_TOKEN
            goto L98
        L93:
            com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo r0 = com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo.PAY_DIAMONDS_REACH_LIMIT
            goto L98
        L96:
            com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo r0 = com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo.LOGIN_OUT_DATE
        L98:
            if (r0 == 0) goto L9
            int r3 = r0.getErrorCode()
            java.lang.String r2 = r0.getErrorMsg()
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod.LJIIL(int, org.json.JSONObject, java.lang.String):void");
    }
}
