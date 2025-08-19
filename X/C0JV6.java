package X;

import android.net.Uri;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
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
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0JV6, reason: invalid class name */
/* loaded from: classes4.dex */
public class C0JV6 extends AbsNetRequester {
    public void check_GetPreview_RequestValidOrThrow(Map<String, String> queries, Map<String, String> reqHeader, C0JV8 postData) {
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
        Intrinsics.checkNotNullParameter(postData, "postData");
    }

    public void check_GetPreview_ResultValidOrThrow(C2230221CAn data, Map<String, String> respHeader, Map<String, String> queries, Map<String, String> reqHeader, C0JV8 postData) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(respHeader, "respHeader");
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
        Intrinsics.checkNotNullParameter(postData, "postData");
    }

    public final void requestGetPreview(final C0JV7 params, final RequestCallback<C2230221CAn> callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final ReqInfoCollect reqInfoCollect = new ReqInfoCollect("getPreview");
        stageCreate(reqInfoCollect);
        Runnable runnable = new Runnable() { // from class: X.0JV5
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                NetResult<C2230221CAn> netResult;
                String strLIZ;
                try {
                    this.a.stageStartUp(reqInfoCollect, "https://ma.zijieapi.com", "/api/apps/v1/live/get_preview");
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
                    Uri.Builder builderPath = Uri.parse("https://ma.zijieapi.com").buildUpon().path("/api/apps/v1/live/get_preview");
                    for (Map.Entry entry : map.entrySet()) {
                        builderPath.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                    }
                    BdpRequest bdpRequest = new BdpRequest();
                    bdpRequest.setUrl(builderPath.build().toString());
                    bdpRequest.setMethod("POST");
                    bdpRequest.setNeedAddCommonParam(true);
                    bdpRequest.addHeader("Content-Type", "application/json");
                    C0JV8 c0jv8 = params.LIZ;
                    bdpRequest.setData(this.a.postJsonToBytes(c0jv8.LIZ(), bdpRequest));
                    C0JV6 c0jv6 = this.a;
                    Map<String, String> headers = bdpRequest.getHeaders();
                    Intrinsics.checkNotNullExpressionValue(headers, "request.headers");
                    c0jv6.check_GetPreview_RequestValidOrThrow(map, headers, c0jv8);
                    this.a.stageRequest(reqInfoCollect, map, bdpRequest);
                    BdpResponse bdpResponseDoRequest = this.a.doRequest("getPreview", bdpRequest);
                    this.a.stageResponse(reqInfoCollect, bdpResponseDoRequest);
                    if (bdpResponseDoRequest.isSuccessful()) {
                        JSONObject jSONObject = new JSONObject(bdpResponseDoRequest.getStringBody());
                        int i = jSONObject.getInt("err_no");
                        if (i == 0) {
                            C2230221CAn c2230221CAnLIZ = C2230201CAl.LIZ(jSONObject);
                            C0JV6 c0jv62 = this.a;
                            Map<String, String> headers2 = bdpResponseDoRequest.getHeaders();
                            Intrinsics.checkNotNullExpressionValue(headers2, "response.headers");
                            Map<String, String> headers3 = bdpRequest.getHeaders();
                            Intrinsics.checkNotNullExpressionValue(headers3, "request.headers");
                            c0jv62.check_GetPreview_ResultValidOrThrow(c2230221CAnLIZ, headers2, map, headers3, c0jv8);
                            ErrorCode errorCode = DefLocalErrorCode.success;
                            netResult = new NetResult<>(c2230221CAnLIZ, jSONObject, bdpResponseDoRequest.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
                        } else {
                            netResult = new NetResult<>(null, jSONObject, bdpResponseDoRequest.getHeaders(), this.a.createErrorInfo(Integer.valueOf(i), jSONObject.optString("err_tips"), C0J0E.LIZ, null));
                        }
                    } else {
                        C0JV6 c0jv63 = this.a;
                        int code = bdpResponseDoRequest.getCode();
                        String message = bdpResponseDoRequest.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        netResult = new NetResult<>(null, null, bdpResponseDoRequest.getHeaders(), c0jv63.createNetErrorInfo(code, message, bdpResponseDoRequest.getThrowable()));
                    }
                    this.a.stageFinish(reqInfoCollect, netResult, "");
                    callback.onResult(netResult);
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("API : getPreview request param ");
                sb.append(strLIZ);
                throw new ReqParamError(StringBuilderCache.release(sb));
            }
        };
        BdpTask.Builder builderBuildTask = buildTask("getPreview");
        if (builderBuildTask == null) {
            builderBuildTask = new BdpTask.Builder();
        }
        builderBuildTask.onIO();
        builderBuildTask.runnable(runnable);
        builderBuildTask.start();
    }
}
