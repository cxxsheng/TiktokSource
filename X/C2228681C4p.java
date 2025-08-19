package X;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.request.contextservice.CpRequestService;
import com.bytedance.bdp.appbase.request.contextservice.entity.RequestData;
import com.bytedance.bdp.appbase.request.contextservice.entity.RequestHeaders;
import com.bytedance.bdp.appbase.request.contextservice.entity.http.HttpRequestCallback;
import com.bytedance.bdp.appbase.request.contextservice.entity.http.HttpRequestResult;
import com.bytedance.bdp.appbase.request.contextservice.entity.http.HttpRequestTask;
import com.bytedance.bdp.appbase.service.protocol.identifier.IdentifierService;
import com.bytedance.bdp.bdpbase.util.StackUtil;
import com.bytedance.bdp.cpapi.impl.helper.ArrayBufferUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1C4p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2228681C4p {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Throwable th) {
        if (th == null) {
            return "null throwable";
        }
        BdpLogger.e("UCCreateRequestTask", "nativeException throwable", th);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("native exception ");
        sb.append(th);
        sb.append(" stack:");
        sb.append(StackUtil.getStackInfoFromThrowable(th, 0, 1));
        return StringBuilderCache.release(sb);
    }

    public static int LIZIZ(BdpAppContext appContext, C0JNK paramParser, final C0JNH request) {
        byte[] dataFromArrayBuffer;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(request, "request");
        BdpLogger.d("UCCreateRequestTask", "isInner:", Boolean.TRUE, "url:", paramParser.LIZ, "method:", paramParser.LIZIZ, "header:", paramParser.LIZJ, "data:", paramParser.LIZLLL);
        long j = paramParser.LJIIJ;
        boolean z = paramParser.LJ;
        boolean z2 = paramParser.LJFF;
        int requestIdentifyId = ((IdentifierService) appContext.getService(IdentifierService.class)).getRequestIdentifyId();
        CpRequestService cpRequestService = (CpRequestService) appContext.getService(CpRequestService.class);
        HttpRequestTask.Builder builderCreate = HttpRequestTask.Builder.create(paramParser.LIZ, paramParser.LIZIZ);
        builderCreate.taskId(requestIdentifyId);
        builderCreate.headers(new RequestHeaders(paramParser.LIZJ));
        String str = paramParser.LIZLLL;
        JSONArray jSONArray = paramParser.LJII;
        if (jSONArray != null) {
            dataFromArrayBuffer = ArrayBufferUtil.getDataFromArrayBuffer(jSONArray);
        } else {
            dataFromArrayBuffer = null;
        }
        builderCreate.data(new RequestData(str, dataFromArrayBuffer));
        builderCreate.responseType(paramParser.LJI);
        HttpRequestTask.ExtraParam.Builder builderCreate2 = HttpRequestTask.ExtraParam.Builder.create();
        builderCreate2.isDeveloperRequest(false);
        builderCreate2.usePrefetchCache(false);
        builderCreate2.useCloud(paramParser.LJIIIIZZ);
        builderCreate2.useDouyinCloud(false);
        builderCreate2.withCommonParams(z2);
        builderCreate2.appendHostCookie(paramParser.LJIIIZ);
        builderCreate2.useTTNetWithHostParams(z);
        builderCreate2.timeout(Long.valueOf(j));
        builderCreate2.enableCache(false);
        builderCreate2.fromSource(BdpFromSource.inner_bundle);
        builderCreate2.allowMaxFileSize(209715200L);
        builderCreate.extraParam(builderCreate2.build());
        HttpRequestTask httpRequestTaskBuild = builderCreate.build();
        Intrinsics.checkNotNullExpressionValue(httpRequestTaskBuild, "create(paramParser.url, …\n                .build()");
        cpRequestService.asyncRequest(httpRequestTaskBuild, new HttpRequestCallback() { // from class: X.1C4g
            @Override // com.bytedance.bdp.appbase.request.contextservice.entity.http.HttpRequestCallback
            public final void onRequestAbort(HttpRequestTask requestTask) throws JSONException {
                Intrinsics.checkNotNullParameter(requestTask, "requestTask");
                C0JNI c0jni = new C0JNI();
                c0jni.LIZ.put("requestTaskId", requestTask.taskId);
                c0jni.LIZ.put("state", "fail");
                c0jni.LIZ.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, "abort");
                request.onResult(c0jni);
            }

            @Override // com.bytedance.bdp.appbase.request.contextservice.entity.http.HttpRequestCallback
            public final void onRequestFinish(HttpRequestResult requestResult) throws JSONException {
                JSONArray jSONArrayFillDataInArrayBuffer;
                String strLIZ;
                String str2;
                JSONObject json;
                RequestData requestData;
                byte[] bArr;
                Intrinsics.checkNotNullParameter(requestResult, "requestResult");
                String str3 = null;
                if (TextUtils.equals(requestResult.responseType, "arraybuffer") && (requestData = requestResult.data) != null && (bArr = requestData.bufferData) != null) {
                    jSONArrayFillDataInArrayBuffer = ArrayBufferUtil.fillDataInArrayBuffer(bArr);
                } else {
                    jSONArrayFillDataInArrayBuffer = null;
                }
                Throwable th = requestResult.failThrowable;
                if (th != null) {
                    strLIZ = C2228681C4p.LIZ(th);
                } else {
                    strLIZ = requestResult.message;
                }
                C0JNI c0jni = new C0JNI();
                c0jni.LIZ.put("requestTaskId", requestResult.requestId);
                if (requestResult.success) {
                    str2 = "success";
                } else {
                    str2 = "fail";
                }
                c0jni.LIZ.put("state", str2);
                RequestHeaders requestHeaders = requestResult.headers;
                if (requestHeaders != null) {
                    json = requestHeaders.toJson();
                } else {
                    json = null;
                }
                c0jni.LIZ.put("header", json);
                c0jni.LIZ.put("statusCode", Integer.valueOf(requestResult.statusCode));
                boolean z3 = true;
                if (requestResult.getExtraParam().prefetchStatus != 1) {
                    z3 = false;
                }
                c0jni.LIZ.put("isPrefetch", Boolean.valueOf(z3));
                c0jni.LIZ.put("prefetchDetail", Integer.valueOf(requestResult.getExtraParam().prefetchDetail));
                RequestData requestData2 = requestResult.data;
                if (requestData2 != null) {
                    str3 = requestData2.stringData;
                }
                c0jni.LIZ.put("data", str3);
                c0jni.LIZ.put("__nativeBuffers__", jSONArrayFillDataInArrayBuffer);
                c0jni.LIZ.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, strLIZ);
                request.onResult(c0jni);
            }
        });
        return requestIdentifyId;
    }
}
