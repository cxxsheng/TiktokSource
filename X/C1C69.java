package X;

import android.net.Uri;
import com.bytedance.bdp.app.miniapp.se.cloud.AwemeCloudConstant$RefreshFromSource;
import com.bytedance.bdp.app.miniapp.se.cloud.AwemeCloudConstant$ResultType;
import com.bytedance.bdp.app.miniapp.se.cloud.AwemeCloudHelper;
import com.bytedance.bdp.app.miniapp.se.cloud.AwemeCloudRequester;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.cloud.CreateCloudSocketTaskSyncApiHandler;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService;
import com.bytedance.bdp.appbase.service.protocol.request.IWebSocketInterceptor;
import com.bytedance.bdp.appbase.service.protocol.request.NetRequestService;
import com.bytedance.bdp.appbase.service.protocol.request.entity.SocketRequest;
import com.bytedance.bdp.cpapi.impl.helper.ArrayBufferUtil;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetHeaders;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1C69, reason: invalid class name */
/* loaded from: classes43.dex */
public abstract class C1C69 extends AbsSyncApiHandler {
    public final BdpAppContext LIZ;

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
    public final ApiCallbackData handleApi(final ApiInvokeInfo apiInvokeInfo) {
        String str;
        C1C6E c1c6e = new C1C6E(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c1c6e.LIZ;
        if (apiCallbackData != null) {
            return apiCallbackData;
        }
        final CreateCloudSocketTaskSyncApiHandler createCloudSocketTaskSyncApiHandler = (CreateCloudSocketTaskSyncApiHandler) this;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        String str2 = createCloudSocketTaskSyncApiHandler.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("path: ");
        sb.append(c1c6e.LIZIZ);
        sb.append(", evnId: ");
        sb.append(c1c6e.LIZJ);
        sb.append(", serviceId: ");
        sb.append(c1c6e.LIZLLL);
        sb.append(", header: ");
        sb.append(c1c6e.LJ);
        BdpLogger.i(str2, StringBuilderCache.release(sb));
        NetRequestService netRequestService = (NetRequestService) createCloudSocketTaskSyncApiHandler.LIZ.getService(NetRequestService.class);
        String appId = createCloudSocketTaskSyncApiHandler.LIZ.getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        String string = Uri.parse((String) ((AwemeCloudHelper) createCloudSocketTaskSyncApiHandler.LIZJ.getValue()).LIZLLL.getValue()).buildUpon().appendQueryParameter("envid", c1c6e.LIZJ).appendQueryParameter("serviceid", c1c6e.LIZLLL).appendQueryParameter(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, c1c6e.LIZIZ).appendQueryParameter("appid", appId).appendQueryParameter("device_id", BdpAppInfoUtil.getInstance().getDeviceId(appId)).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "builder.build().toString()");
        JSONObject jSONObject = c1c6e.LJ;
        if (Intrinsics.areEqual(((AwemeCloudHelper) createCloudSocketTaskSyncApiHandler.LIZJ.getValue()).LIZLLL.getValue(), "wss://cloud-ws.douyin.com/ws/connect/")) {
            str = "ttnet";
        } else {
            str = "tradition";
        }
        SocketRequest.RequestResult requestResultAddSocketRequest = netRequestService.addSocketRequest(new SocketRequest.RequestTask(string, jSONObject, null, str), new SocketRequest.Callback() { // from class: X.1C6B
            @Override // com.bytedance.bdp.appbase.service.protocol.request.entity.SocketRequest.Callback
            public final void onStateChanged(SocketRequest.RequestState requestState) {
                Intrinsics.checkNotNullParameter(requestState, "requestState");
                C1C6L c1c6l = new C1C6L();
                c1c6l.LIZ.put("socketTaskId", Integer.valueOf(requestState.socketTaskId));
                int i = C1C6I.LIZ[requestState.stateType.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3 && i != 4) {
                            if (i == 5) {
                                BdpLogger.i(createCloudSocketTaskSyncApiHandler.LIZIZ, "onStateChanged", requestState);
                                c1c6l.LIZ.put("state", "error");
                                c1c6l.LIZ.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, requestState.reason);
                            }
                        } else {
                            BdpLogger.i(createCloudSocketTaskSyncApiHandler.LIZIZ, "onStateChanged", requestState);
                            c1c6l.LIZ.put("state", "close");
                            c1c6l.LIZ.put("code", requestState.code);
                            c1c6l.LIZ.put(MiPushCommandMessage.KEY_REASON, requestState.reason);
                        }
                    } else {
                        if (DebugUtil.DEBUGLOG) {
                            BdpLogger.d(createCloudSocketTaskSyncApiHandler.LIZIZ, "onStateChanged", requestState);
                        }
                        c1c6l.LIZ.put("state", "message");
                        String str3 = requestState.text;
                        if (str3 != null) {
                            c1c6l.LIZ.put("data", str3);
                        }
                        byte[] bArr = requestState.bytes;
                        if (bArr != null) {
                            c1c6l.LIZ.put("__nativeBuffers__", ArrayBufferUtil.fillDataInArrayBuffer(bArr));
                        }
                    }
                } else {
                    BdpLogger.i(createCloudSocketTaskSyncApiHandler.LIZIZ, "onStateChanged", requestState);
                    c1c6l.LIZ.put("state", "open");
                    if (requestState.jsonHeaders.length() > 0) {
                        CreateCloudSocketTaskSyncApiHandler createCloudSocketTaskSyncApiHandler2 = createCloudSocketTaskSyncApiHandler;
                        JSONObject jSONObject2 = requestState.jsonHeaders;
                        createCloudSocketTaskSyncApiHandler2.getClass();
                        BdpNetHeaders.Builder builder = new BdpNetHeaders.Builder();
                        builder.setHeaders(jSONObject2);
                        builder.removeHeader("X-Status-Code");
                        builder.removeHeader("X-Status-Message");
                        builder.removeHeader("X-Now");
                        builder.removeHeader("X-Tt-Logid");
                        c1c6l.LIZ.put("header", builder.build().toJson(true));
                    }
                }
                apiInvokeInfo.getApiRuntime().handleApiInvoke(ApiInvokeInfo.Builder.Companion.create(createCloudSocketTaskSyncApiHandler.getCurrentApiRuntime(), "onCloudSocketStateChange", new BdpCpApiInvokeParam(c1c6l.LIZ)).build());
            }
        }, new IWebSocketInterceptor[]{new IWebSocketInterceptor() { // from class: X.1C5M
            @Override // com.bytedance.bdp.appbase.service.protocol.request.IWebSocketInterceptor
            public final JSONObject interceptHeader(BdpAppContext appContext, JSONObject jSONObject2, JSONObject requestExtra) throws JSONException {
                String openId;
                Intrinsics.checkNotNullParameter(appContext, "appContext");
                Intrinsics.checkNotNullParameter(requestExtra, "requestExtra");
                if (jSONObject2 == null) {
                    jSONObject2 = new JSONObject();
                }
                if (!Intrinsics.areEqual(new AwemeCloudHelper(appContext).LIZLLL.getValue(), "wss://cloud-ws.douyin.com/ws/connect/") && (openId = ((SandboxAppService) appContext.getService(SandboxAppService.class)).getOpenId()) != null) {
                    jSONObject2.put("X-TT-OPENID", openId);
                }
                return jSONObject2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.bdp.appbase.service.protocol.request.IWebSocketInterceptor
            public final String interceptUrl(BdpAppContext appContext, final String url, final JSONObject requestExtra) throws InterruptedException {
                Intrinsics.checkNotNullParameter(appContext, "appContext");
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(requestExtra, "requestExtra");
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = url;
                final CountDownLatch countDownLatch = new CountDownLatch(1);
                new AwemeCloudRequester(appContext).LJI(AwemeCloudConstant$RefreshFromSource.ConnectContainer, new C1C5L() { // from class: X.0zPD
                    /* JADX WARN: Type inference failed for: r1v6, types: [T, java.lang.Object, java.lang.String] */
                    @Override // X.C1C5L
                    public final void LIZ(AwemeCloudConstant$ResultType resultType, String str3, Integer num, JSONObject extra) {
                        Intrinsics.checkNotNullParameter(resultType, "resultType");
                        Intrinsics.checkNotNullParameter(extra, "extra");
                        C1898930zPE.LIZ(resultType, extra);
                        int i = C1898940zPF.LIZ[resultType.ordinal()];
                        if (i != 1 && i != 2) {
                            if (i != 3) {
                                countDownLatch.countDown();
                                throw new RuntimeException(str3);
                            }
                            countDownLatch.countDown();
                            throw new RuntimeException("network unavailable");
                        }
                        Ref.ObjectRef<String> objectRef2 = objectRef;
                        Uri.Builder builderBuildUpon = Uri.parse(url).buildUpon();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(JSONObjectProtectorUtils.getLong(requestExtra, "timestamp"));
                        sb2.append('_');
                        sb2.append(JSONObjectProtectorUtils.getInt(requestExtra, "taskId"));
                        ?? string2 = builderBuildUpon.appendQueryParameter("client_sessionid", StringBuilderCache.release(sb2)).appendQueryParameter("sid", extra.optString("sid")).build().toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "parse(url).buildUpon()\n …      .build().toString()");
                        objectRef2.element = string2;
                        countDownLatch.countDown();
                    }
                });
                countDownLatch.await();
                return (String) objectRef.element;
            }
        }});
        if (requestResultAddSocketRequest.socketTaskId != -1) {
            C1C6H c1c6h = new C1C6H();
            c1c6h.LIZ.put("socketTaskId", Integer.valueOf(requestResultAddSocketRequest.socketTaskId));
            return createCloudSocketTaskSyncApiHandler.buildOkResult(c1c6h.LIZ);
        }
        return createCloudSocketTaskSyncApiHandler.buildInternalError("create socket task fail");
    }

    public C1C69(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }
}
