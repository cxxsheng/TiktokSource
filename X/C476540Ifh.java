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

/* renamed from: X.0Ifh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C476540Ifh extends AbsNetRequester {
    public final BdpAppContext LIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C476540Ifh(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZ = appContext;
    }

    public final void LIZ(final C476560Ifj params, final RequestCallback<C2227781C1d> callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final ReqInfoCollect reqInfoCollect = new ReqInfoCollect("GetFloatball");
        stageCreate(reqInfoCollect);
        final C476550Ifi c476550Ifi = (C476550Ifi) this;
        Runnable runnable = new Runnable() { // from class: X.0Ifg
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                NetResult<C2227781C1d> netResult;
                String gameHostUrl;
                try {
                    gameHostUrl = c476550Ifi.getGameHostUrl("GetFloatball");
                    c476550Ifi.stageStartUp(reqInfoCollect, gameHostUrl, "/mgplatform/api/promotion/get_floatball");
                } finally {
                    try {
                        c476550Ifi.stageFinish(reqInfoCollect, netResult, "micro_game");
                        callback.onResult(netResult);
                    } catch (Throwable th) {
                    }
                }
                if (params.LIZ.length() == 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("API : GetFloatball request param ");
                    sb.append("queryFloatballtype is empty!");
                    throw new ReqParamError(StringBuilderCache.release(sb));
                }
                HashMap map = new HashMap();
                map.put("aid", c476550Ifi.getAidParam());
                map.put("device_id", c476550Ifi.getDeviceIdParam());
                c476550Ifi.getClass();
                if ("Android".length() == 0) {
                    throw new ReqParamError("device_platform is empty!");
                }
                map.put("device_platform", "Android");
                map.put("x-tma-host-sessionid", c476550Ifi.getHostSessionParam());
                map.put("os", c476550Ifi.getOSTypeParam());
                map.put(Constants.EXTRA_KEY_APP_VERSION, c476550Ifi.getHostVersionCodeParam());
                map.put("version_name", c476550Ifi.getHostVersionCodeParam());
                map.put(Constants.APP_ID, c476550Ifi.getAppIdParam());
                map.put("version_code", c476550Ifi.getHostVersionCodeParam());
                map.put("floatball_type", params.LIZ);
                Uri.Builder builderPath = Uri.parse(gameHostUrl).buildUpon().path("/mgplatform/api/promotion/get_floatball");
                for (Map.Entry entry : map.entrySet()) {
                    builderPath.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                }
                BdpRequest bdpRequest = new BdpRequest();
                bdpRequest.setUrl(builderPath.build().toString());
                bdpRequest.setMethod("GET");
                bdpRequest.addHeader("X-Tma-Host-Sessionid", c476550Ifi.getHostSessionParam());
                C476540Ifh c476540Ifh = c476550Ifi;
                Intrinsics.checkNotNullExpressionValue(bdpRequest.getHeaders(), "request.headers");
                c476540Ifh.getClass();
                c476550Ifi.stageRequest(reqInfoCollect, map, bdpRequest);
                BdpResponse bdpResponseDoRequest = c476550Ifi.doRequest("GetFloatball", bdpRequest);
                c476550Ifi.stageResponse(reqInfoCollect, bdpResponseDoRequest);
                if (bdpResponseDoRequest.isSuccessful()) {
                    JSONObject jSONObject = new JSONObject(bdpResponseDoRequest.getStringBody());
                    int i = jSONObject.getInt("err_no");
                    if (i == 0) {
                        C2227781C1d data = C1C1X.LIZ(jSONObject);
                        C476540Ifh c476540Ifh2 = c476550Ifi;
                        Intrinsics.checkNotNullExpressionValue(bdpResponseDoRequest.getHeaders(), "response.headers");
                        Intrinsics.checkNotNullExpressionValue(bdpRequest.getHeaders(), "request.headers");
                        c476540Ifh2.getClass();
                        Intrinsics.checkNotNullParameter(data, "data");
                        ErrorCode errorCode = DefLocalErrorCode.success;
                        netResult = new NetResult<>(data, jSONObject, bdpResponseDoRequest.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
                    } else {
                        netResult = new NetResult<>(null, jSONObject, bdpResponseDoRequest.getHeaders(), c476550Ifi.createErrorInfo(Integer.valueOf(i), jSONObject.optString("err_msg"), null, null));
                    }
                } else {
                    C476540Ifh c476540Ifh3 = c476550Ifi;
                    int code = bdpResponseDoRequest.getCode();
                    String message = bdpResponseDoRequest.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    netResult = new NetResult<>(null, null, bdpResponseDoRequest.getHeaders(), c476540Ifh3.createNetErrorInfo(code, message, bdpResponseDoRequest.getThrowable()));
                }
                c476550Ifi.stageFinish(reqInfoCollect, netResult, "micro_game");
                callback.onResult(netResult);
            }
        };
        BdpTask.Builder builderBuildTask = buildTask("GetFloatball");
        if (builderBuildTask == null) {
            builderBuildTask = new BdpTask.Builder();
        }
        builderBuildTask.lifecycleOnlyDestroy(this.LIZ);
        builderBuildTask.onIO();
        builderBuildTask.runnable(runnable);
        builderBuildTask.start();
    }
}
