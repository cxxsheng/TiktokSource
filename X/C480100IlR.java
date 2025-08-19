package X;

import android.net.Uri;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.AbsNetRequester;
import com.bytedance.bdp.appbase.netapi.base.DefLocalErrorCode;
import com.bytedance.bdp.appbase.netapi.base.ErrorCode;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.ReqInfoCollect;
import com.bytedance.bdp.appbase.netapi.base.ReqParamError;
import com.bytedance.bdp.appbase.netapi.base.RequestCallback;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequest;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponse;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0IlR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C480100IlR extends AbsNetRequester {
    public final BdpAppContext appContext;

    public void check_CheckAuditResult_RequestValidOrThrow(Map<String, String> queries, Map<String, String> reqHeader) {
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
    }

    public void check_CheckAuditResult_ResultValidOrThrow(C480160IlX data, Map<String, String> respHeader, Map<String, String> queries, Map<String, String> reqHeader) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(respHeader, "respHeader");
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
    }

    public void check_CreateAuditTask_RequestValidOrThrow(Map<String, String> queries, Map<String, String> reqHeader, C480130IlU postData) {
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
        Intrinsics.checkNotNullParameter(postData, "postData");
    }

    public void check_CreateAuditTask_ResultValidOrThrow(C480170IlY data, Map<String, String> respHeader, Map<String, String> queries, Map<String, String> reqHeader, C480130IlU postData) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(respHeader, "respHeader");
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
        Intrinsics.checkNotNullParameter(postData, "postData");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C480100IlR(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
    }

    public final void requestCheckAuditResult(final C480090IlQ params, final RequestCallback<C480160IlX> callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final ReqInfoCollect reqInfoCollect = new ReqInfoCollect("checkAuditResult");
        stageCreate(reqInfoCollect);
        Runnable runnable = new Runnable() { // from class: X.0IlP
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                NetResult<C480160IlX> netResult;
                C480090IlQ c480090IlQ;
                String str;
                try {
                    this.a.stageStartUp(reqInfoCollect, "https://developer.toutiao.com", "/api/apps/live_audit/check_audit_result");
                    c480090IlQ = params;
                } finally {
                    try {
                        this.a.stageFinish(reqInfoCollect, netResult, "");
                        callback.onResult(netResult);
                        return;
                    } catch (Throwable th) {
                    }
                }
                if (c480090IlQ.LIZ.length() == 0) {
                    str = "queryAid is empty!";
                } else if (c480090IlQ.LIZIZ.length() == 0) {
                    str = "queryAppid is empty!";
                } else if (c480090IlQ.LIZJ.length() == 0) {
                    str = "queryAuditids is empty!";
                } else {
                    HashMap map = new HashMap();
                    map.put("aid", params.LIZ);
                    map.put(Constants.APP_ID, params.LIZIZ);
                    map.put("audit_ids", params.LIZJ);
                    Uri.Builder builderPath = Uri.parse("https://developer.toutiao.com").buildUpon().path("/api/apps/live_audit/check_audit_result");
                    for (Map.Entry entry : map.entrySet()) {
                        builderPath.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                    }
                    BdpRequest bdpRequest = new BdpRequest();
                    bdpRequest.setUrl(builderPath.build().toString());
                    bdpRequest.setMethod("GET");
                    bdpRequest.setNeedAddCommonParam(true);
                    C480100IlR c480100IlR = this.a;
                    Map<String, String> headers = bdpRequest.getHeaders();
                    Intrinsics.checkNotNullExpressionValue(headers, "request.headers");
                    c480100IlR.check_CheckAuditResult_RequestValidOrThrow(map, headers);
                    this.a.stageRequest(reqInfoCollect, map, bdpRequest);
                    BdpResponse bdpResponseDoRequest = this.a.doRequest("checkAuditResult", bdpRequest);
                    this.a.stageResponse(reqInfoCollect, bdpResponseDoRequest);
                    if (bdpResponseDoRequest.isSuccessful()) {
                        JSONObject jSONObject = new JSONObject(bdpResponseDoRequest.getStringBody());
                        int i = jSONObject.getInt("err_no");
                        if (i == 0) {
                            C480160IlX c480160IlXLIZ = C480140IlV.LIZ(jSONObject);
                            C480100IlR c480100IlR2 = this.a;
                            Map<String, String> headers2 = bdpResponseDoRequest.getHeaders();
                            Intrinsics.checkNotNullExpressionValue(headers2, "response.headers");
                            Map<String, String> headers3 = bdpRequest.getHeaders();
                            Intrinsics.checkNotNullExpressionValue(headers3, "request.headers");
                            c480100IlR2.check_CheckAuditResult_ResultValidOrThrow(c480160IlXLIZ, headers2, map, headers3);
                            ErrorCode errorCode = DefLocalErrorCode.success;
                            netResult = new NetResult<>(c480160IlXLIZ, jSONObject, bdpResponseDoRequest.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
                        } else {
                            netResult = new NetResult<>(null, jSONObject, bdpResponseDoRequest.getHeaders(), this.a.createErrorInfo(Integer.valueOf(i), jSONObject.optString("err_tips"), null, null));
                        }
                    } else {
                        C480100IlR c480100IlR3 = this.a;
                        int code = bdpResponseDoRequest.getCode();
                        String message = bdpResponseDoRequest.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        netResult = new NetResult<>(null, null, bdpResponseDoRequest.getHeaders(), c480100IlR3.createNetErrorInfo(code, message, bdpResponseDoRequest.getThrowable()));
                    }
                    this.a.stageFinish(reqInfoCollect, netResult, "");
                    callback.onResult(netResult);
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("API : checkAuditResult request param ");
                sb.append(str);
                throw new ReqParamError(StringBuilderCache.release(sb));
            }
        };
        BdpTask.Builder builderBuildTask = buildTask("checkAuditResult");
        if (builderBuildTask == null) {
            builderBuildTask = new BdpTask.Builder();
        }
        builderBuildTask.lifecycleOnlyDestroy(this.appContext);
        builderBuildTask.onIO();
        builderBuildTask.runnable(runnable);
        builderBuildTask.start();
    }

    public final void requestCreateAuditTask(final C480120IlT params, final RequestCallback<C480170IlY> callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final ReqInfoCollect reqInfoCollect = new ReqInfoCollect("CreateAuditTask");
        stageCreate(reqInfoCollect);
        Runnable runnable = new Runnable() { // from class: X.0IlS
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                NetResult<C480170IlY> netResult;
                String strLIZ;
                try {
                    this.a.stageStartUp(reqInfoCollect, "https://developer.toutiao.com", "/api/apps/live_audit/create_audit_task");
                    strLIZ = params.LIZ();
                } finally {
                    try {
                        this.a.stageFinish(reqInfoCollect, netResult, "");
                        callback.onResult(netResult);
                        return;
                    } catch (Throwable th) {
                    }
                }
                if (strLIZ == null) {
                    HashMap map = new HashMap();
                    Uri.Builder builderPath = Uri.parse("https://developer.toutiao.com").buildUpon().path("/api/apps/live_audit/create_audit_task");
                    for (Map.Entry entry : map.entrySet()) {
                        builderPath.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                    }
                    BdpRequest bdpRequest = new BdpRequest();
                    bdpRequest.setUrl(builderPath.build().toString());
                    bdpRequest.setMethod("POST");
                    bdpRequest.setNeedAddCommonParam(true);
                    bdpRequest.addHeader("Content-Type", "application/json");
                    C480130IlU c480130IlU = params.LIZ;
                    c480130IlU.getClass();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("aid", c480130IlU.LIZ);
                    jSONObject.put(Constants.APP_ID, c480130IlU.LIZIZ);
                    jSONObject.put("audit_url", c480130IlU.LIZJ);
                    bdpRequest.setData(this.a.postJsonToBytes(jSONObject, bdpRequest));
                    C480100IlR c480100IlR = this.a;
                    Map<String, String> headers = bdpRequest.getHeaders();
                    Intrinsics.checkNotNullExpressionValue(headers, "request.headers");
                    c480100IlR.check_CreateAuditTask_RequestValidOrThrow(map, headers, c480130IlU);
                    this.a.stageRequest(reqInfoCollect, map, bdpRequest);
                    BdpResponse bdpResponseDoRequest = this.a.doRequest("CreateAuditTask", bdpRequest);
                    this.a.stageResponse(reqInfoCollect, bdpResponseDoRequest);
                    if (bdpResponseDoRequest.isSuccessful()) {
                        JSONObject jSONObject2 = new JSONObject(bdpResponseDoRequest.getStringBody());
                        int i = jSONObject2.getInt("err_no");
                        if (i == 0) {
                            C480170IlY c480170IlYLIZ = C480150IlW.LIZ(jSONObject2);
                            C480100IlR c480100IlR2 = this.a;
                            Map<String, String> headers2 = bdpResponseDoRequest.getHeaders();
                            Intrinsics.checkNotNullExpressionValue(headers2, "response.headers");
                            Map<String, String> headers3 = bdpRequest.getHeaders();
                            Intrinsics.checkNotNullExpressionValue(headers3, "request.headers");
                            c480100IlR2.check_CreateAuditTask_ResultValidOrThrow(c480170IlYLIZ, headers2, map, headers3, c480130IlU);
                            ErrorCode errorCode = DefLocalErrorCode.success;
                            netResult = new NetResult<>(c480170IlYLIZ, jSONObject2, bdpResponseDoRequest.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
                        } else {
                            netResult = new NetResult<>(null, jSONObject2, bdpResponseDoRequest.getHeaders(), this.a.createErrorInfo(Integer.valueOf(i), jSONObject2.optString("err_tips"), null, null));
                        }
                    } else {
                        C480100IlR c480100IlR3 = this.a;
                        int code = bdpResponseDoRequest.getCode();
                        String message = bdpResponseDoRequest.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        netResult = new NetResult<>(null, null, bdpResponseDoRequest.getHeaders(), c480100IlR3.createNetErrorInfo(code, message, bdpResponseDoRequest.getThrowable()));
                    }
                    this.a.stageFinish(reqInfoCollect, netResult, "");
                    callback.onResult(netResult);
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("API : CreateAuditTask request param ");
                sb.append(strLIZ);
                throw new ReqParamError(StringBuilderCache.release(sb));
            }
        };
        BdpTask.Builder builderBuildTask = buildTask("CreateAuditTask");
        if (builderBuildTask == null) {
            builderBuildTask = new BdpTask.Builder();
        }
        builderBuildTask.lifecycleOnlyDestroy(this.appContext);
        builderBuildTask.onIO();
        builderBuildTask.runnable(runnable);
        builderBuildTask.start();
    }
}
